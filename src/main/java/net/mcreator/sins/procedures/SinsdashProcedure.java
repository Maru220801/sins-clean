package net.mcreator.sins.procedures;

import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.context.CommandContext;
import net.mcreator.sins.network.PlayPlayerAnimationMessage;
import net.mcreator.sins.network.SetAnimSpeedPayload;
import net.mcreator.sins.network.SinsModVariables;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.network.protocol.game.ClientboundSetEntityMotionPacket;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.network.PacketDistributor;

public class SinsdashProcedure {
    public static void execute(CommandContext<CommandSourceStack> arguments) {
        Entity ent = arguments.getSource().getEntity();
        if (!(ent instanceof ServerPlayer _p))
            return;

        // anti-double in same tick
        var pdata = _p.getPersistentData();
        long nowTick = _p.level().getGameTime();
        if (pdata.getLong("DashLastCmdTick") == nowTick)
            return;
        pdata.putLong("DashLastCmdTick", nowTick);

        // direction arg
        String direction = StringArgumentType.getString(arguments, "direction");
        if (direction == null)
            direction = "forward";
        if (!(direction.equals("forward") || direction.equals("backward") || direction.equals("left") || direction.equals("right")))
            direction = "forward";

        // player vars
        SinsModVariables.PlayerVariables v = _p.getData(SinsModVariables.PLAYER_VARIABLES);

        // ====== MAX DASHES = уровень навыка INDDash ======
        int maxDashes = (int) v.INDDash;

        // Навык не прокачан — даш недоступен
        if (maxDashes <= 0) {
            _p.displayClientMessage(Component.literal("§cDash not unlocked! Upgrade in skill tree."), true);
            return;
        }

        // ====== ДИСТАНЦИЯ по-прежнему зависит от скорости ======
        var inst = _p.getAttribute(Attributes.MOVEMENT_SPEED);
        double baseSpeed = inst != null ? inst.getBaseValue() : 0.1;

        boolean onGround = _p.onGround();

        // reset air counter on ground
        if (onGround && v.AirDashesUsed > 0) v.AirDashesUsed = 0;

        // clamp запас к текущему максимуму
        if (v.AvailableDashes > maxDashes) v.AvailableDashes = maxDashes;
        if (v.AvailableDashes < 0) v.AvailableDashes = 0;

        // air cap = 2
        boolean canDash = v.AvailableDashes >= 1 && (onGround || v.AirDashesUsed < 2);
        if (!canDash) {
            _p.displayClientMessage(Component.literal("§cNo dashes! " + (int)v.AvailableDashes + "/" + maxDashes), true);
            v.markSyncDirty();
            return;
        }

        // spend exactly 1
        v.AvailableDashes = v.AvailableDashes - 1;
        v.DashRegenTimer = 0;
        if (!onGround) v.AirDashesUsed = v.AirDashesUsed + 1;
        v.markSyncDirty();

        // vectors from look
        Vec3 look = _p.getLookAngle();
        Vec3 fwd = new Vec3(look.x, 0, look.z);
        if (fwd.lengthSqr() < 1e-6) fwd = new Vec3(0, 0, 1);
        fwd = fwd.normalize();
        Vec3 right = fwd.cross(new Vec3(0, 1, 0)).normalize();

        Vec3 dashDir;
        switch (direction) {
            case "left" -> dashDir = right.scale(-1);
            case "right" -> dashDir = right;
            case "backward" -> dashDir = fwd.scale(-1);
            default -> dashDir = fwd;
        }

        // ====== ДИСТАНЦИЯ ДАША зависит от скорости (как было) ======
        double speedNorm = baseSpeed / 0.1;
        double dashPower = 1.35 * (speedNorm * speedNorm);
        dashPower = Math.min(dashPower, 5.0);

        double yBoost = 0.05;

        _p.setDeltaMovement(
                dashDir.x * dashPower,
                _p.getDeltaMovement().y + yBoost,
                dashDir.z * dashPower
        );
        OnDashPerformedProcedure.execute(_p);
        _p.hurtMarked = true;
        _p.connection.send(new ClientboundSetEntityMotionPacket(_p));

        // ====== МАРКЕР СЛЕДА ======
        ResourceLocation id = ResourceLocation.fromNamespaceAndPath("sins", "dashtrail");
        ResourceKey<MobEffect> key = ResourceKey.create(Registries.MOB_EFFECT, id);

        BuiltInRegistries.MOB_EFFECT.getHolder(key).ifPresent(holder -> {
            _p.addEffect(new MobEffectInstance(holder, 10, 0, false, false, false));
        });

        PacketDistributor.sendToPlayersTrackingEntityAndSelf(
                _p,
                new net.mcreator.sins.network.DashTrailSyncPayload(_p.getId(), true)
        );

        // animation ONLY on success
        String animId = "sins:dash_" + direction;

        double animMult = 1.0 + 0.15 * Math.min(4.0, Math.max(0.0, speedNorm - 1.0));

        PacketDistributor.sendToPlayersTrackingEntityAndSelf(
                _p, new SetAnimSpeedPayload(_p.getId(), true, animMult, animId)
        );

        if (_p.level() instanceof ServerLevel _sl) {
            PacketDistributor.sendToPlayersInDimension(
                    _sl, new PlayPlayerAnimationMessage(_p.getId(), animId, true, true)
            );
        }

        // ====== СООБЩЕНИЕ с правильным maxDashes ======
        _p.displayClientMessage(
                Component.literal("-1 Dash | " + (int) v.AvailableDashes + "/" + maxDashes),
                true
        );
    }
}