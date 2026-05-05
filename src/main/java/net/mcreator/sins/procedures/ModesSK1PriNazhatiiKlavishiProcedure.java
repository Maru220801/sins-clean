package net.mcreator.sins.procedures;

import net.minecraft.world.phys.Vec3;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.Level;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.entity.projectile.AbstractArrow;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.core.registries.Registries;

import net.mcreator.sins.network.SinsModVariables;
import net.mcreator.sins.init.SinsModMobEffects;
import net.mcreator.sins.init.SinsModEntities;
import net.mcreator.sins.entity.CruelSunEntity;
import net.mcreator.sins.SinsMod;

public class ModesSK1PriNazhatiiKlavishiProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
		if (entity == null)
			return;
		if (entity.getData(SinsModVariables.PLAYER_VARIABLES).CDModeSK1 <= 0) {
			if (entity instanceof LivingEntity _livEnt0 && _livEnt0.hasEffect(SinsModMobEffects.SUN_RITTA) || entity instanceof LivingEntity _livEnt1 && _livEnt1.hasEffect(SinsModMobEffects.SUN_EFFECT)) {
				if (entity.onGround()) {
					if (world instanceof ServerLevel projectileLevel) {
						Projectile _entityToSpawn = initArrowProjectile(new CruelSunEntity(SinsModEntities.CRUEL_SUN.get(), 0, 0, 0, projectileLevel, createArrowWeaponItemStack(projectileLevel, 1, (byte) 5)), entity, 25, true, false, false,
								AbstractArrow.Pickup.DISALLOWED);
						_entityToSpawn.setPos(x, (y + 15), z);
						_entityToSpawn.shoot((entity.getLookAngle().x), (entity.getLookAngle().y), (entity.getLookAngle().z), 0, 0);
						projectileLevel.addFreshEntity(_entityToSpawn);
					}
				} else {
					if (!entity.isShiftKeyDown()) {
						SinsMod.queueServerWork(20, () -> {
							if (entity.isAlive()) {
								if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
									_entity.addEffect(new MobEffectInstance(SinsModMobEffects.SUN_DOWN_SHOOT, 10, 1, false, false));
							}
						});
						entity.setDeltaMovement(new Vec3(0, (entity.getBbHeight() * 1.5), 0));
					}
					if (entity.isShiftKeyDown()) {
						if (world instanceof ServerLevel projectileLevel) {
							Projectile _entityToSpawn = initArrowProjectile(new CruelSunEntity(SinsModEntities.CRUEL_SUN.get(), 0, 0, 0, projectileLevel, createArrowWeaponItemStack(projectileLevel, 1, (byte) 5)), entity, 25, true, false, false,
									AbstractArrow.Pickup.DISALLOWED);
							_entityToSpawn.setPos(x, (y + 15), z);
							_entityToSpawn.shoot((entity.getLookAngle().x), (entity.getLookAngle().y), (entity.getLookAngle().z), 0, 0);
							projectileLevel.addFreshEntity(_entityToSpawn);
						}
					}
				}
			}
		}
	}

	private static AbstractArrow initArrowProjectile(AbstractArrow entityToSpawn, Entity shooter, float damage, boolean silent, boolean fire, boolean particles, AbstractArrow.Pickup pickup) {
		entityToSpawn.setOwner(shooter);
		entityToSpawn.setBaseDamage(damage);
		if (silent)
			entityToSpawn.setSilent(true);
		if (fire)
			entityToSpawn.igniteForSeconds(100);
		if (particles)
			entityToSpawn.setCritArrow(true);
		entityToSpawn.pickup = pickup;
		return entityToSpawn;
	}

	private static ItemStack createArrowWeaponItemStack(Level level, int knockback, byte piercing) {
		ItemStack weapon = new ItemStack(Items.ARROW);
		if (knockback > 0)
			weapon.enchant(level.registryAccess().lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(Enchantments.KNOCKBACK), knockback);
		if (piercing > 0)
			weapon.enchant(level.registryAccess().lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(Enchantments.PIERCING), piercing);
		return weapon;
	}
}