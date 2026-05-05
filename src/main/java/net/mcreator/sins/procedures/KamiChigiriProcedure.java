package net.mcreator.sins.procedures;

import com.lowdragmc.photon.client.fx.EntityEffectExecutor;
import com.lowdragmc.photon.command.EntityEffectCommand;
import net.mcreator.sins.skills.Skill;
import net.mcreator.sins.skills.SkillRegistry;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.network.PacketDistributor;

import java.util.List;

public class KamiChigiriProcedure {

    private static final ResourceLocation FX_SLASH = ResourceLocation.parse("photon:kami_arc_trail");
    private static final ResourceLocation FX_HIT = ResourceLocation.parse("photon:kami_arc_explode");

    public static void execute(LevelAccessor world, Entity entity, double holdTicks) {
        if (!(entity instanceof Player player)) return;
        if (!(world instanceof Level level)) return;
        if (level.isClientSide) return;

        Skill skill = SkillRegistry.getByStringId("kami_chigiri");
        if (skill == null) return;

        int lvl = skill.getLevel(player);
        if (lvl <= 0) return;
        if (skill.getCooldown(player) > 0) return;

        if (holdTicks < 1) holdTicks = 1;
        float charge = Math.min(1.0f, (float) (holdTicks / Math.max(1, skill.maxHoldTicks())));

        float damage = 10.0f + lvl * 3.0f + charge * 10.0f;
        int burnTicks = 80 + lvl * 10;
        int burnDamage = 2 + lvl;

        // Узкая вертикальная атака перед игроком
        Vec3 look = player.getLookAngle().normalize();
        Vec3 center = player.position().add(look.scale(2.2));

        double halfW = 0.8 + charge * 0.35;   // узкая ширина
        double height = 3.0 + lvl * 0.06;     // вертикальная

        AABB hitbox = new AABB(
            center.x - halfW, player.getY() + 0.1, center.z - halfW,
            center.x + halfW, player.getY() + height, center.z + halfW
        );

        // Визуал взмаха: -0.6 по Y и XROT
        sendEntityEffect(level, FX_SLASH, player, new Vec3(0, 1.0, 0), new Vec3(1.0 + charge, 1.25 + charge, 1.0 + charge));

        List<LivingEntity> targets = level.getEntitiesOfClass(LivingEntity.class, hitbox, e -> e.isAlive() && e != player);
        for (LivingEntity target : targets) {
            var src = level.damageSources().indirectMagic(player, player);
            target.hurt(src, damage);

            PurpleFlameEffectsManager.applyPurpleBurn(target, burnTicks, burnDamage);

            // Подкидывание
            Vec3 kb = target.position().subtract(player.position()).normalize().scale(0.30 + charge * 0.30);
            target.setDeltaMovement(target.getDeltaMovement().add(kb.x, 0.45 + charge * 0.20, kb.z));
            target.hurtMarked = true;

            sendEntityEffect(level, FX_HIT, target, new Vec3(0, 1.0, 0), new Vec3(1.1, 1.3, 1.1));
        }
    }

    private static void sendEntityEffect(Level level, ResourceLocation fx, Entity target, Vec3 offset, Vec3 scale) {
        if (!(level instanceof ServerLevel)) return;

        EntityEffectCommand cmd = new EntityEffectCommand();
        cmd.setLocation(fx);
        cmd.setEntities(List.of(target));
        cmd.setScale(scale);

        if (FX_SLASH.equals(fx)) {
            cmd.setOffset(new Vec3(offset.x, offset.y - 0.6, offset.z));
            cmd.setAutoRotate(EntityEffectExecutor.AutoRotate.XROT);
        } else {
            cmd.setOffset(offset);
            cmd.setAutoRotate(EntityEffectExecutor.AutoRotate.NONE);
        }

        PacketDistributor.sendToAllPlayers(cmd);
    }
}