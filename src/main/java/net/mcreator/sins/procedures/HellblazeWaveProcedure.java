package net.mcreator.sins.procedures;

import com.lowdragmc.photon.command.BlockEffectCommand;
import net.mcreator.sins.skills.Skill;
import net.mcreator.sins.skills.SkillRegistry;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.network.PacketDistributor;

import java.util.List;

public class HellblazeWaveProcedure {

    private static final ResourceLocation FX_CRACK = ResourceLocation.parse("photon:hellblaze_crack");
    private static final ResourceLocation FX_PILLAR = ResourceLocation.parse("photon:hellblaze_pillar");

    public static void execute(LevelAccessor world, Entity entity, double holdTicks) {
        if (!(entity instanceof Player player)) return;
        if (!(world instanceof Level level)) return;
        if (level.isClientSide) return;

        Skill skill = SkillRegistry.getByStringId("hellblaze_wave");
        if (skill == null) return;
        int lvl = skill.getLevel(player);
        if (lvl <= 0) return;
        if (skill.getCooldown(player) > 0) return;

        if (holdTicks < 1) holdTicks = 1;
        float charge = Math.min(1.0f, (float) (holdTicks / skill.maxHoldTicks()));

        double range = 7.0 + (lvl * 1.4) + (charge * 4.0);
        float damage = 6.0f + (lvl * 2.0f) + (charge * 5.0f);
        int burnTicks = 60 + (lvl * 10);

        Vec3 pos = player.position();
        Vec3 look = player.getLookAngle().normalize();
        DamageSource source = level.damageSources().indirectMagic(player, player);

        AABB search = player.getBoundingBox().inflate(range, 2.5, range);
        List<LivingEntity> enemies = level.getEntitiesOfClass(LivingEntity.class, search, e -> e != player && e.isAlive());

        LivingEntity target = null;
        double bestDist = range + 1.0;
        for (LivingEntity e : enemies) {
            Vec3 to = e.position().subtract(pos);
            double dist = to.length();
            if (dist > range || dist < 0.001) continue;
            double dot = to.normalize().dot(look);
            if (dot < 0.55) continue;
            if (dist < bestDist) {
                bestDist = dist;
                target = e;
            }
        }

        Vec3 strikePos = target != null ? target.position() : pos.add(look.scale(Math.min(range, 6.0)));
        BlockPos groundPos = findGround(level, strikePos, pos.y);
        if (groundPos == null) return;

        sendBlockEffect(level, FX_CRACK, groundPos.above(), Vec3.ZERO, new Vec3(1.1 + charge, 1, 1.1 + charge));
        sendBlockEffect(level, FX_PILLAR, groundPos.above(), Vec3.ZERO, new Vec3(1.0 + charge, 2.2 + lvl * 0.35, 1.0 + charge));

        double hitY = groundPos.getY() + 1;
        AABB hitbox = new AABB(
            strikePos.x - 1.35, hitY, strikePos.z - 1.35,
            strikePos.x + 1.35, hitY + (4.0 + lvl), strikePos.z + 1.35
        );

        List<LivingEntity> targets = level.getEntitiesOfClass(LivingEntity.class, hitbox, e -> e != player && e.isAlive());
        for (LivingEntity t : targets) {
            t.hurt(source, damage);
            PurpleFlameEffectsManager.applyPurpleBurn(t, burnTicks, 2);
            t.setDeltaMovement(t.getDeltaMovement().add(0, 0.3 + charge * 0.3, 0));
            t.hurtMarked = true;
        }
    }

    private static BlockPos findGround(Level level, Vec3 targetPos, double playerY) {
        for (int y = (int) playerY + 4; y >= (int) playerY - 8; y--) {
            BlockPos check = BlockPos.containing(targetPos.x, y, targetPos.z);
            if (!level.getBlockState(check).isAir() && level.getBlockState(check.above()).isAir()) {
                return check;
            }
        }
        return null;
    }

    private static void sendBlockEffect(Level level, ResourceLocation fx, BlockPos pos, Vec3 offset, Vec3 scale) {
        if (!(level instanceof ServerLevel serverLevel)) return;
        BlockEffectCommand cmd = new BlockEffectCommand();
        cmd.setLocation(fx);
        cmd.setPos(pos);
        cmd.setOffset(offset);
        cmd.setScale(scale);
        PacketDistributor.sendToPlayersTrackingChunk(serverLevel, new ChunkPos(pos), cmd);
    }
}