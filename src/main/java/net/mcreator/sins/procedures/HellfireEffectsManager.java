package net.mcreator.sins.procedures;

import com.lowdragmc.photon.client.fx.EntityEffectExecutor;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

import java.util.List;

public class HellfireEffectsManager {

    private static final ResourceLocation FX_CLOAK_RETALIATE = ResourceLocation.parse("photon:hellfire_cloak_retaliate");
    private static final ResourceLocation FX_CLOAK_AURA = ResourceLocation.parse("photon:hellfire_cloak_aura");
    private static final ResourceLocation FX_ASH_GROUND = ResourceLocation.parse("photon:ash_ground");
    private static final ResourceLocation FX_ASH_BURN = ResourceLocation.parse("photon:ash_ground_burn");
    private static final ResourceLocation FX_HELLFIRE_BURN = ResourceLocation.parse("photon:hellfire_burn");
    private static final ResourceLocation FX_GEHENNA_RING = ResourceLocation.parse("photon:gehenna_ring");

    private static final float FX_ASH_BASE = 5.0f;
    private static final float FX_RING_BASE = 4.0f;

    public static void tickPlayer(Level level, Player player) {
        if (level.isClientSide)
            return;

        tickHellfireCloak(level, player);
        tickGehennaRing(level, player);
        tickAshGround(level, player);
    }

    // ==================== HELLFIRE CLOAK ====================

    private static void tickHellfireCloak(Level level, Player player) {
        if (!player.getPersistentData().getBoolean("HellfireCloakActive"))
            return;

        int ticksLeft = player.getPersistentData().getInt("HellfireCloakTicks");
        
        if (ticksLeft <= 0) {
            player.getPersistentData().putBoolean("HellfireCloakActive", false);
            PhotonEffectHelper.removeEntityEffect(FX_CLOAK_AURA, player, false);
            return;
        }

        player.getPersistentData().putInt("HellfireCloakTicks", ticksLeft - 1);
    }

    public static void onPlayerDamaged(Level level, LivingEntity defender, Entity attacker) {
        if (level.isClientSide)
            return;
        if (!(defender instanceof Player player))
            return;
        if (!(attacker instanceof LivingEntity attackerLiving))
            return;

        if (!player.getPersistentData().getBoolean("HellfireCloakActive"))
            return;

        int skillLevel = player.getPersistentData().getInt("HellfireCloakLevel");
        float damage = 3.0f + (skillLevel * 1.5f);
        int burnTicks = 60 + (skillLevel * 20);
        int burnDamage = 1 + skillLevel;

        Vec3 knockback = attacker.position().subtract(defender.position()).normalize().scale(1.2);
        attacker.setDeltaMovement(knockback.x, 0.4, knockback.z);
        attacker.hurtMarked = true;

        attackerLiving.hurt(level.damageSources().magic(), damage);
        applyHellfireBurn(attackerLiving, burnTicks, burnDamage);

        PhotonEffectHelper.sendEntityEffect(FX_CLOAK_RETALIATE, attacker, new Vec3(0, 1, 0), new Vec3(1, 1, 1), true);
    }

    // ==================== GEHENNA RING ====================

    private static void tickGehennaRing(Level level, Player player) {
        if (!player.getPersistentData().getBoolean("GehennaRingActive"))
            return;

        int ticksLeft = player.getPersistentData().getInt("GehennaRingTicks");
        
        if (ticksLeft <= 0) {
            player.getPersistentData().putBoolean("GehennaRingActive", false);
            
            int blockX = player.getPersistentData().getInt("GehennaRingCenterX");
            int blockY = player.getPersistentData().getInt("GehennaRingCenterY");
            int blockZ = player.getPersistentData().getInt("GehennaRingCenterZ");
            BlockPos centerBlock = new BlockPos(blockX, blockY, blockZ);
            
            PhotonEffectHelper.removeBlockEffect(level, FX_GEHENNA_RING, centerBlock, false);
            return;
        }

        player.getPersistentData().putInt("GehennaRingTicks", ticksLeft - 1);

        if (ticksLeft % 10 != 0)
            return;

        double radius = player.getPersistentData().getDouble("GehennaRingRadius");
        double centerX = player.getPersistentData().getDouble("GehennaRingX");
        double centerY = player.getPersistentData().getDouble("GehennaRingY");
        double centerZ = player.getPersistentData().getDouble("GehennaRingZ");
        int skillLevel = player.getPersistentData().getInt("GehennaRingLevel");

        Vec3 center = new Vec3(centerX, centerY, centerZ);

        int burnTicks = 60 + (skillLevel * 20);
        int burnDamage = 1 + skillLevel;

        List<LivingEntity> nearby = level.getEntitiesOfClass(LivingEntity.class,
            new AABB(center, center).inflate(radius + 1),
            e -> e != player && e.isAlive());

        for (LivingEntity target : nearby) {
            double dist = target.position().distanceTo(center);
            double innerRadius = radius - 0.5;
            double outerRadius = radius + 0.5;

            if (dist >= innerRadius && dist <= outerRadius) {
                int curseDuration = 100 + (skillLevel * 40);
                target.getPersistentData().putBoolean("HellfireWoundsCurse", true);
                target.getPersistentData().putInt("HellfireWoundsCurseTicks", curseDuration);
                applyHellfireBurn(target, burnTicks, burnDamage);
            }
        }
    }

    // ==================== ASH GROUND ====================

    private static void tickAshGround(Level level, Player player) {
        if (!player.getPersistentData().getBoolean("AshGroundActive"))
            return;

        int ticksLeft = player.getPersistentData().getInt("AshGroundTicks");
        
        if (ticksLeft <= 0) {
            player.getPersistentData().putBoolean("AshGroundActive", false);
            
            int blockX = player.getPersistentData().getInt("AshGroundCenterX");
            int blockY = player.getPersistentData().getInt("AshGroundCenterY");
            int blockZ = player.getPersistentData().getInt("AshGroundCenterZ");
            BlockPos centerBlock = new BlockPos(blockX, blockY, blockZ);
            
            PhotonEffectHelper.removeBlockEffect(level, FX_ASH_GROUND, centerBlock, false);
            return;
        }

        player.getPersistentData().putInt("AshGroundTicks", ticksLeft - 1);

        if (ticksLeft % 20 != 0)
            return;

        double radius = player.getPersistentData().getDouble("AshGroundRadius");
        double centerX = player.getPersistentData().getDouble("AshGroundX");
        double centerY = player.getPersistentData().getDouble("AshGroundY");
        double centerZ = player.getPersistentData().getDouble("AshGroundZ");
        float damage = player.getPersistentData().getFloat("AshGroundDamage");
        int burnDamage = player.getPersistentData().getInt("AshGroundBurnDamage");

        Vec3 center = new Vec3(centerX, centerY, centerZ);

        List<LivingEntity> targets = level.getEntitiesOfClass(LivingEntity.class,
            new AABB(center, center).inflate(radius, 2, radius),
            e -> e != player && e.isAlive());

        for (LivingEntity target : targets) {
            double dist = Math.sqrt(
                Math.pow(target.getX() - centerX, 2) +
                Math.pow(target.getZ() - centerZ, 2)
            );

            if (dist <= radius) {
                target.hurt(level.damageSources().magic(), damage);
                applyHellfireBurn(target, 40, burnDamage);
                PhotonEffectHelper.sendEntityEffect(FX_ASH_BURN, target, Vec3.ZERO, new Vec3(1, 1, 1), true);
            }
        }
    }

    // ==================== HELLFIRE BURN ====================

    public static void applyHellfireBurn(LivingEntity target, int ticks, int damage) {
        int currentTicks = target.getPersistentData().getInt("HellfireBurnTicks");
        int currentDamage = target.getPersistentData().getInt("HellfireBurnDamage");
        
        boolean wasNotBurning = !target.getPersistentData().getBoolean("HellfireBurning");
        
        target.getPersistentData().putBoolean("HellfireBurning", true);
        target.getPersistentData().putInt("HellfireBurnTicks", Math.max(currentTicks, ticks));
        target.getPersistentData().putInt("HellfireBurnDamage", Math.max(currentDamage, damage));
        
        if (wasNotBurning) {
            PhotonEffectHelper.sendEntityEffect(FX_HELLFIRE_BURN, target, Vec3.ZERO, new Vec3(1, 1, 1), false);
        }
    }

    public static void tickHellfireBurn(LivingEntity entity) {
        if (entity.level().isClientSide)
            return;

        if (!entity.getPersistentData().getBoolean("HellfireBurning"))
            return;

        int ticksLeft = entity.getPersistentData().getInt("HellfireBurnTicks");
        
        if (ticksLeft <= 0) {
            entity.getPersistentData().putBoolean("HellfireBurning", false);
            entity.getPersistentData().putInt("HellfireBurnDamage", 0);
            PhotonEffectHelper.removeEntityEffect(FX_HELLFIRE_BURN, entity, false);
            return;
        }

        entity.getPersistentData().putInt("HellfireBurnTicks", ticksLeft - 1);

        if (ticksLeft % 20 == 0) {
            int damage = entity.getPersistentData().getInt("HellfireBurnDamage");
            entity.hurt(entity.level().damageSources().magic(), damage);
        }
    }

    // ==================== WOUNDS CURSE ====================

    public static boolean shouldBlockHeal(LivingEntity entity) {
        if (!entity.getPersistentData().getBoolean("HellfireWoundsCurse"))
            return false;

        int ticksLeft = entity.getPersistentData().getInt("HellfireWoundsCurseTicks");
        return ticksLeft > 0;
    }

    public static void tickWoundsCurse(LivingEntity entity) {
        if (!entity.getPersistentData().getBoolean("HellfireWoundsCurse"))
            return;

        int ticksLeft = entity.getPersistentData().getInt("HellfireWoundsCurseTicks");
        if (ticksLeft <= 0) {
            entity.getPersistentData().putBoolean("HellfireWoundsCurse", false);
            return;
        }

        entity.getPersistentData().putInt("HellfireWoundsCurseTicks", ticksLeft - 1);
    }
}