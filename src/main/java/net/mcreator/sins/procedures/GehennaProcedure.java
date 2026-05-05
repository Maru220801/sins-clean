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

import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class GehennaProcedure {

    private static final ResourceLocation FX_GEHENNA_STREAM = ResourceLocation.parse("photon:gehenna_stream");
    private static final ResourceLocation FX_GEHENNA_BURN = ResourceLocation.parse("photon:gehenna_burn");

    private static final float FX_STREAM_BASE_LENGTH = 12.0f;
    private static final float FX_STREAM_BASE_WIDTH = 1.5f;

    public static void execute(LevelAccessor world, Entity entity) {
        if (world == null || entity == null) return;
        if (!(entity instanceof Player player)) return;
        if (!(world instanceof Level level)) return;
        if (level.isClientSide) return;

        Skill skill = SkillRegistry.getByStringId("gehenna");
        if (skill == null) return;

        int skillLevel = skill.getLevel(player);
        if (skillLevel <= 0) return;

        Vec3 look = player.getLookAngle();
        Vec3 start = player.getEyePosition();

        // СТАРЫЕ ЗНАЧЕНИЯ (вернул как было)
        double length = 12.0 + (skillLevel * 2.0);
        double width = 1.0 + (skillLevel * 0.3);
        float damage = 5.0f + (skillLevel * 2.0f);
        int burnTicks = 80 + (skillLevel * 20);
        int burnDamage = 1 + skillLevel;

        float scaleX = (float) (length / FX_STREAM_BASE_LENGTH);
        float scaleYZ = (float) (width / FX_STREAM_BASE_WIDTH);

        Set<LivingEntity> hitEntities = new HashSet<>();

        sendStreamEffect(FX_GEHENNA_STREAM, player, new Vec3(0, 0, 0), new Vec3(scaleX, scaleYZ, scaleYZ));

        for (double d = 1; d <= length; d += 0.5) {
            Vec3 pos = start.add(look.scale(d));

            AABB hitbox = new AABB(
                pos.x - width, pos.y - width, pos.z - width,
                pos.x + width, pos.y + width, pos.z + width
            );

            List<LivingEntity> targets = level.getEntitiesOfClass(LivingEntity.class, hitbox,
                e -> e != player && e.isAlive() && !hitEntities.contains(e));

            for (LivingEntity target : targets) {
                target.hurt(level.damageSources().indirectMagic(player, player), damage);
                HellfireEffectsManager.applyHellfireBurn(target, burnTicks, burnDamage);
                hitEntities.add(target);
                sendEntityEffect(FX_GEHENNA_BURN, target, new Vec3(0, 1, 0), new Vec3(1, 1, 1));
            }
        }
    }

    private static void sendStreamEffect(ResourceLocation fx, Entity target, Vec3 offset, Vec3 scale) {
        EntityEffectCommand cmd = new EntityEffectCommand();
        cmd.setLocation(fx);
        cmd.setEntities(List.of(target));
        cmd.setOffset(offset);
        cmd.setRotation(Vec3.ZERO);
        cmd.setScale(scale);
        cmd.setDelay(0);
        cmd.setForcedDeath(false);
        cmd.setAllowMulti(true);
        cmd.setAutoRotate(EntityEffectExecutor.AutoRotate.LOOK);
        PacketDistributor.sendToAllPlayers(cmd);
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
}