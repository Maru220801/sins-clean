package net.mcreator.sins.procedures;

import com.lowdragmc.photon.client.fx.EntityEffectExecutor;
import com.lowdragmc.photon.command.BlockEffectCommand;
import com.lowdragmc.photon.command.EntityEffectCommand;
import net.mcreator.sins.skills.Skill;
import net.mcreator.sins.skills.SkillRegistry;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.network.PacketDistributor;

import java.util.ArrayList;
import java.util.List;

public class InfernoDashProcedure {

    private static final ResourceLocation FX_DASH = ResourceLocation.parse("photon:inferno_dash");
    private static final ResourceLocation FX_DASH_TRAIL = ResourceLocation.parse("photon:inferno_dash_trail");
    private static final ResourceLocation FX_DASH_IMPACT = ResourceLocation.parse("photon:inferno_dash_impact");

    private static final float FX_DASH_BASE = 2.0f;
    private static final float FX_TRAIL_BASE_LENGTH = 15.0f;
    private static final float FX_IMPACT_BASE = 1.5f;

    public static void execute(LevelAccessor world, Entity entity) {
        if (world == null || entity == null)
            return;
        if (!(entity instanceof Player player))
            return;
        if (!(world instanceof Level level))
            return;
        if (level.isClientSide)
            return;

        Skill skill = SkillRegistry.getByStringId("inferno_dash");
        if (skill == null)
            return;

        int skillLevel = skill.getLevel(player);
        if (skillLevel <= 0)
            return;

        Vec3 look = player.getLookAngle().multiply(1, 0, 1).normalize();
        Vec3 start = player.position();

        double dashDistance = 15.0 + (skillLevel * 3.0);
        double grabRadius = 1.5 + (skillLevel * 0.3);
        float damage = 10.0f + (skillLevel * 3.0f);
        int burnTicks = 80 + (skillLevel * 20);
        int burnDamage = 1 + skillLevel;

        float dashScale = 0.8f + (skillLevel * 0.2f);
        float trailScaleX = (float) (dashDistance / FX_TRAIL_BASE_LENGTH);
        float impactScale = 0.8f + (skillLevel * 0.2f);

        List<LivingEntity> grabbedEntities = new ArrayList<>();

        sendEntityEffect(FX_DASH, player, new Vec3(0, 1, 0), new Vec3(dashScale, dashScale, dashScale));

        int steps = (int) (dashDistance * 2);
        for (int i = 0; i < steps; i++) {
            double progress = (double) i / steps;
            Vec3 pos = start.add(look.scale(dashDistance * progress));

            AABB hitbox = new AABB(
                pos.x - grabRadius, pos.y, pos.z - grabRadius,
                pos.x + grabRadius, pos.y + 2, pos.z + grabRadius
            );

            List<LivingEntity> targets = level.getEntitiesOfClass(LivingEntity.class, hitbox,
                e -> e != player && e.isAlive() && !grabbedEntities.contains(e));

            grabbedEntities.addAll(targets);
        }

        Vec3 endPos = start.add(look.scale(dashDistance));

        player.teleportTo(endPos.x, endPos.y, endPos.z);
        player.setDeltaMovement(Vec3.ZERO);

        sendBlockEffect(level, FX_DASH_TRAIL, player.blockPosition(), Vec3.ZERO, new Vec3(trailScaleX, 1, dashScale));

        for (LivingEntity target : grabbedEntities) {
            Vec3 dropPos = endPos.add(look.scale(2));
            target.teleportTo(dropPos.x, dropPos.y, dropPos.z);

            target.hurt(level.damageSources().magic(), damage);
            HellfireEffectsManager.applyHellfireBurn(target, burnTicks, burnDamage);

            target.setDeltaMovement(look.scale(0.5).add(0, 0.3, 0));
            target.hurtMarked = true;

            sendEntityEffect(FX_DASH_IMPACT, target, new Vec3(0, 1, 0), new Vec3(impactScale, impactScale, impactScale));
        }
    }

    private static void sendEntityEffect(ResourceLocation fx, Entity target, Vec3 offset, Vec3 scale) {
        EntityEffectCommand cmd = new EntityEffectCommand();
        cmd.setLocation(fx);
        cmd.setEntities(List.of(target));
        cmd.setOffset(offset);
        cmd.setRotation(Vec3.ZERO);
        cmd.setScale(scale);
        cmd.setDelay(0);
        cmd.setForcedDeath(false);
        cmd.setAllowMulti(true);
        cmd.setAutoRotate(EntityEffectExecutor.AutoRotate.NONE);
        PacketDistributor.sendToAllPlayers(cmd);
    }

    private static void sendBlockEffect(Level level, ResourceLocation fx, BlockPos pos, Vec3 offset, Vec3 scale) {
        if (!(level instanceof ServerLevel serverLevel))
            return;

        BlockEffectCommand cmd = new BlockEffectCommand();
        cmd.setLocation(fx);
        cmd.setPos(pos);
        cmd.setOffset(offset);
        cmd.setRotation(Vec3.ZERO);
        cmd.setScale(scale);
        cmd.setDelay(0);
        cmd.setForcedDeath(false);
        cmd.setAllowMulti(true);
        cmd.setCheckState(false);
        PacketDistributor.sendToPlayersTrackingChunk(serverLevel, new ChunkPos(pos), cmd);
    }
}