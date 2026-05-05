package net.mcreator.sins.procedures;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.Vec3;

public class PurpleFlameEffectsManager {

    private static final ResourceLocation FX_PURPLE_BURN = ResourceLocation.parse("photon:purple_flame_burn");
    private static final ResourceLocation FX_PURPLE_CURSE = ResourceLocation.parse("photon:purple_flame_curse");
    private static final ResourceLocation FX_INFECTION = ResourceLocation.parse("photon:purple_infection");

    public static void applyPurpleBurn(LivingEntity target, int ticks, int damage) {
        int currentTicks = target.getPersistentData().getInt("PurpleBurnTicks");
        int currentDamage = target.getPersistentData().getInt("PurpleBurnDamage");
        boolean wasNotBurning = !target.getPersistentData().getBoolean("PurpleBurning");

        target.getPersistentData().putBoolean("PurpleBurning", true);
        target.getPersistentData().putInt("PurpleBurnTicks", Math.max(currentTicks, ticks));
        target.getPersistentData().putInt("PurpleBurnDamage", Math.max(currentDamage, damage));

        if (wasNotBurning) {
            PhotonEffectHelper.sendEntityEffect(FX_PURPLE_BURN, target, Vec3.ZERO, new Vec3(1,1,1), false);
        }
    }

    public static void tickPurpleBurn(LivingEntity entity) {
        if (entity.level().isClientSide) return;
        if (!entity.getPersistentData().getBoolean("PurpleBurning")) return;

        int ticksLeft = entity.getPersistentData().getInt("PurpleBurnTicks");
        if (ticksLeft <= 0) {
            entity.getPersistentData().putBoolean("PurpleBurning", false);
            entity.getPersistentData().putInt("PurpleBurnDamage", 0);
            PhotonEffectHelper.removeEntityEffect(FX_PURPLE_BURN, entity, false);
            return;
        }

        entity.getPersistentData().putInt("PurpleBurnTicks", ticksLeft - 1);
        if (ticksLeft % 20 == 0) {
            int damage = entity.getPersistentData().getInt("PurpleBurnDamage");
            entity.hurt(entity.level().damageSources().magic(), damage);
        }
    }

    public static void applyPurpleCurse(LivingEntity target, int ticks) {
        target.getPersistentData().putBoolean("PurpleCurse", true);
        target.getPersistentData().putInt("PurpleCurseTicks", ticks);
        PhotonEffectHelper.sendEntityEffect(FX_PURPLE_CURSE, target, new Vec3(0,1,0), new Vec3(1,1,1), false);
    }

    public static void tickPurpleCurse(LivingEntity entity) {
        if (!entity.getPersistentData().getBoolean("PurpleCurse")) return;
        int ticksLeft = entity.getPersistentData().getInt("PurpleCurseTicks");
        if (ticksLeft <= 0) {
            entity.getPersistentData().putBoolean("PurpleCurse", false);
            PhotonEffectHelper.removeEntityEffect(FX_PURPLE_CURSE, entity, false);
            return;
        }
        entity.getPersistentData().putInt("PurpleCurseTicks", ticksLeft - 1);
    }

    public static boolean shouldBlockHeal(LivingEntity entity) {
        return (entity.getPersistentData().getBoolean("PurpleCurse") && entity.getPersistentData().getInt("PurpleCurseTicks") > 0)
            || (entity.getPersistentData().getBoolean("PurpleInfection") && entity.getPersistentData().getInt("PurpleInfectionTicks") > 0);
    }

    public static void applyPurpleInfection(LivingEntity target, int ticks, int damage) {
        target.getPersistentData().putBoolean("PurpleInfection", true);
        target.getPersistentData().putInt("PurpleInfectionTicks", ticks);
        target.getPersistentData().putInt("PurpleInfectionDamage", damage);
        target.getPersistentData().putInt("PurpleInfectionElapsed", 0);
        PhotonEffectHelper.sendEntityEffect(FX_INFECTION, target, new Vec3(0, 0.5, 0), new Vec3(0.5, 0.5, 0.5), false);
    }

    public static void tickPurpleInfection(LivingEntity entity) {
        if (entity.level().isClientSide) return;
        if (!entity.getPersistentData().getBoolean("PurpleInfection")) return;

        int ticksLeft = entity.getPersistentData().getInt("PurpleInfectionTicks");
        if (ticksLeft <= 0) {
            entity.getPersistentData().putBoolean("PurpleInfection", false);
            entity.getPersistentData().putInt("PurpleInfectionDamage", 0);
            entity.getPersistentData().putInt("PurpleInfectionElapsed", 0);
            PhotonEffectHelper.removeEntityEffect(FX_INFECTION, entity, false);
            return;
        }

        entity.getPersistentData().putInt("PurpleInfectionTicks", ticksLeft - 1);

        int baseDamage = entity.getPersistentData().getInt("PurpleInfectionDamage");
        int elapsed = entity.getPersistentData().getInt("PurpleInfectionElapsed") + 1;
        entity.getPersistentData().putInt("PurpleInfectionElapsed", elapsed);

        float spreadMultiplier = 1.0f + (elapsed / 100.0f);

        if (ticksLeft % 20 == 0) {
            entity.hurt(entity.level().damageSources().magic(), baseDamage * spreadMultiplier);
        }
    }
}