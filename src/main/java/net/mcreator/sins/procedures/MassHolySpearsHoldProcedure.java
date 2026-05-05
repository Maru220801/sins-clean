package net.mcreator.sins.procedures;

import net.mcreator.sins.SinsMod;
import net.mcreator.sins.entity.MassHolySpearsEntity;
import net.mcreator.sins.init.SinsModEntities;
import net.mcreator.sins.network.SinsModVariables;
import net.mcreator.sins.skills.MagicScaling;
import net.mcreator.sins.skills.Skill;
import net.mcreator.sins.skills.SkillRegistry;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.projectile.AbstractArrow;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.server.level.ServerLevel;

public class MassHolySpearsHoldProcedure {
	public static void execute(LevelAccessor world, Entity entity) {
		if (entity == null)
			return;

		int level = 0;
		if (entity instanceof Player player) {
			Skill skill = SkillRegistry.getByStringId("mass_holy_spears");
			if (skill != null) {
				level = skill.getLevel(player);
			}
		}

		entity.getPersistentData().putDouble("masslightspears", level);

		// Мана за тик: 5 (масштабируется от MagicScaling)
		int manaCost = MagicScaling.scaleManaCost(5, entity);

		if (entity.getData(SinsModVariables.PLAYER_VARIABLES).Minmana - manaCost >= 0) {
			if (entity.getPersistentData().getDouble("tickgodlessspear") <= 0) {
				if (world instanceof ServerLevel projectileLevel) {
					// Урон снаряда: 7 + level + MagicPower / 120
					// Base: 7, Level bonus: 1 per level, MagicPower bonus: 0.0083 per MP
					// MP=100 -> +0.83, MP=500 -> +4.17
					float damage = (float) (7 + entity.getPersistentData().getDouble("masslightspears") + entity.getData(SinsModVariables.PLAYER_VARIABLES).MagicPower / 120.0);

					Projectile _entityToSpawn = initArrowProjectile(
							new MassHolySpearsEntity(SinsModEntities.MASS_HOLY_SPEARS.get(), projectileLevel),
							entity,
							damage,
							true, false, false,
							AbstractArrow.Pickup.DISALLOWED
					);

					_entityToSpawn.setPos(
							(entity.getX() + entity.getLookAngle().x + Mth.nextDouble(RandomSource.create(), -3, 3)),
							(entity.getY() + entity.getLookAngle().y + Mth.nextDouble(RandomSource.create(), 0.3, 3)),
							(entity.getZ() + entity.getLookAngle().z + Mth.nextDouble(RandomSource.create(), -3, 3))
					);

					_entityToSpawn.shoot(
							(entity.getLookAngle().x),
							(entity.getLookAngle().y),
							(entity.getLookAngle().z),
							2, 10
					);

					projectileLevel.addFreshEntity(_entityToSpawn);
				}

				{
					SinsModVariables.PlayerVariables _vars = entity.getData(SinsModVariables.PLAYER_VARIABLES);
					_vars.Minmana = entity.getData(SinsModVariables.PLAYER_VARIABLES).Minmana - manaCost;
					_vars.markSyncDirty();
				}

				// Интервал между копьями уменьшается от MagicPower
				// Формула: 1000 / (Minmana * (level / 2))
				double interval = 1000.0 / (entity.getData(SinsModVariables.PLAYER_VARIABLES).Minmana * (entity.getPersistentData().getDouble("masslightspears") / 2.0));
				entity.getPersistentData().putDouble("tickgodlessspear", interval);
			} else {
				entity.getPersistentData().putDouble("tickgodlessspear", (entity.getPersistentData().getDouble("tickgodlessspear") - 1));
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
}
