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
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.network.PacketDistributor;

import java.util.List;

public class HellfirePillarProcedure {

    private static final ResourceLocation FX_PILLAR = ResourceLocation.parse("photon:hellfire_pillar");
    private static final ResourceLocation FX_PILLAR_HIT = ResourceLocation.parse("photon:hellfire_pillar_hit");

    private static final float FX_PILLAR_BASE_RADIUS = 2.0f;
    private static final float FX_PILLAR_BASE_HEIGHT = 7.0f;

    public static void execute(LevelAccessor world, Entity entity) {
        if (world == null || entity == null)
            return;
        if (!(entity instanceof Player player))
            return;
        if (!(world instanceof Level level))
            return;
        if (level.isClientSide)
            return;

        Skill skill = SkillRegistry.getByStringId("hellfire_pillar");
        if (skill == null)
            return;

        int skillLevel = skill.getLevel(player);
        if (skillLevel <= 0)
            return;

        Vec3 eyePos = player.getEyePosition();
        Vec3 lookVec = player.getLookAngle();
        Vec3 endPos = eyePos.add(lookVec.scale(256));

        BlockHitResult hitResult = level.clip(new ClipContext(
            eyePos, endPos,
            ClipContext.Block.COLLIDER,
            ClipContext.Fluid.NONE,
            player
        ));

        // Проверка: если не попали в блок — выходим
        if (hitResult.getType() != HitResult.Type.BLOCK) {
            return;
        }

        BlockPos targetBlockPos = hitResult.getBlockPos().above();
        Vec3 targetPos = Vec3.atCenterOf(targetBlockPos);

        double radius = 1.5 + (skillLevel * 0.3);
        double height = 6.0 + (skillLevel * 1.0);
        float damage = 8.0f + (skillLevel * 3.0f);
        double launchPower = 1.0 + (skillLevel * 0.05);
        int burnTicks = 60 + (skillLevel * 20);
        int burnDamage = 1 + skillLevel;

        float scaleXZ = (float) (radius / FX_PILLAR_BASE_RADIUS);
        float scaleY = (float) (height / FX_PILLAR_BASE_HEIGHT);

        sendBlockEffect(level, FX_PILLAR, targetBlockPos, Vec3.ZERO, new Vec3(scaleXZ, scaleY, scaleXZ));

        AABB hitbox = new AABB(
            targetPos.x - radius, targetPos.y, targetPos.z - radius,
            targetPos.x + radius, targetPos.y + height, targetPos.z + radius
        );

        List<LivingEntity> targets = level.getEntitiesOfClass(LivingEntity.class, hitbox,
            e -> e != player && e.isAlive());

for (LivingEntity target : targets) {
    target.hurt(level.damageSources().indirectMagic(player, player), damage);
    HellfireEffectsManager.applyHellfireBurn(target, burnTicks, burnDamage);

    target.setDeltaMovement(
        target.getDeltaMovement().x * 0.3,
        launchPower,
        target.getDeltaMovement().z * 0.3
    );
    target.hurtMarked = true;

    sendEntityEffect(FX_PILLAR_HIT, target, new Vec3(0, 0, 0));
}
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

    private static void sendEntityEffect(ResourceLocation fx, Entity target, Vec3 offset) {
        EntityEffectCommand cmd = new EntityEffectCommand();
        cmd.setLocation(fx);
        cmd.setEntities(List.of(target));
        cmd.setOffset(offset);
        cmd.setRotation(Vec3.ZERO);
        cmd.setScale(new Vec3(1, 1, 1));
        cmd.setDelay(0);
        cmd.setForcedDeath(false);
        cmd.setAllowMulti(true);
        cmd.setAutoRotate(EntityEffectExecutor.AutoRotate.NONE);
        PacketDistributor.sendToAllPlayers(cmd);
    }
}