package net.mcreator.sins.procedures;

import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.util.RandomSource;
import net.minecraft.util.Mth;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.CommandSource;

import net.mcreator.sins.entity.BlueDemonFirstEntity;
import net.mcreator.sins.SinsMod;

import java.util.Comparator;

public class BlueDemonFirstPriObnovlieniiTikaSushchnostiProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
		if (entity == null)
			return;
		if (!((entity instanceof Mob _mobEnt ? (Entity) _mobEnt.getTarget() : null) == null)) {
			entity.getPersistentData().putDouble("tick", (entity.getPersistentData().getDouble("tick") + 1));
			entity.getPersistentData().putDouble("tick2", (entity.getPersistentData().getDouble("tick2") + 1));
			if (entity.getPersistentData().getDouble("tick") >= 15) {
				{
					final Vec3 _center = new Vec3(x, y, z);
					for (Entity entityiterator : world.getEntitiesOfClass(Entity.class, new AABB(_center, _center).inflate(10 / 2d), e -> true).stream().sorted(Comparator.comparingDouble(_entcnd -> _entcnd.distanceToSqr(_center))).toList()) {
						if (!(entityiterator instanceof BlueDemonFirstEntity)) {
							if (!(entity == entityiterator)) {
								if ((findEntityInWorldRange(world, Player.class, x, y, z, 10)) == (entity instanceof Mob _mobEnt ? (Entity) _mobEnt.getTarget() : null)) {
									entity.getPersistentData().putDouble("tick", 0);
									entity.getPersistentData().putBoolean("Cast", true);
									entity.getPersistentData().putBoolean("Unparry", false);
									if (Mth.nextInt(RandomSource.create(), 0, 1) == 0) {
										if (entity instanceof BlueDemonFirstEntity) {
											((BlueDemonFirstEntity) entity).setAnimation("attack");
										}
										{
											Entity _ent = entity;
											if (!_ent.level().isClientSide() && _ent.getServer() != null) {
												_ent.getServer().getCommands().performPrefixedCommand(new CommandSourceStack(CommandSource.NULL, _ent.position(), _ent.getRotationVector(),
														_ent.level() instanceof ServerLevel ? (ServerLevel) _ent.level() : null, 4, _ent.getName().getString(), _ent.getDisplayName(), _ent.level().getServer(), _ent),
														"photon fx photon:bluedemonredslash entity @s 0 0 0 0 0 0 1 1 1 0 false false xrot");
											}
										}
									} else {
										if (entity instanceof BlueDemonFirstEntity) {
											((BlueDemonFirstEntity) entity).setAnimation("attack2");
										}
										{
											Entity _ent = entity;
											if (!_ent.level().isClientSide() && _ent.getServer() != null) {
												_ent.getServer().getCommands().performPrefixedCommand(new CommandSourceStack(CommandSource.NULL, _ent.position(), _ent.getRotationVector(),
														_ent.level() instanceof ServerLevel ? (ServerLevel) _ent.level() : null, 4, _ent.getName().getString(), _ent.getDisplayName(), _ent.level().getServer(), _ent),
														"photon fx photon:bluedemonredslashsecond entity @s 0 0 0 0 0 0 1 1 1 0 false false xrot");
											}
										}
									}
									if (entity.getPersistentData().getBoolean("Cast") == true) {
										entityiterator.hurt(new DamageSource(world.holderOrThrow(DamageTypes.MOB_ATTACK), entity), 12);
									}
								}
							}
						}
					}
				}
			} else {
				if (entity.getPersistentData().getBoolean("Cast") == false) {
					entity.getPersistentData().putBoolean("Cast", true);
				}
			}
			if (entity.getPersistentData().getDouble("tick2") >= 250 && entity.getPersistentData().getDouble("tick2") <= 350) {
				entity.getPersistentData().putDouble("tick", 0);
				{
					final Vec3 _center = new Vec3(x, y, z);
					for (Entity entityiterator : world.getEntitiesOfClass(Entity.class, new AABB(_center, _center).inflate(18 / 2d), e -> true).stream().sorted(Comparator.comparingDouble(_entcnd -> _entcnd.distanceToSqr(_center))).toList()) {
						if (!(entityiterator instanceof BlueDemonFirstEntity)) {
							if (!(entity == entityiterator)) {
								if ((findEntityInWorldRange(world, Player.class, x, y, z, 18)) == (entity instanceof Mob _mobEnt ? (Entity) _mobEnt.getTarget() : null)) {
									if (entity instanceof BlueDemonFirstEntity) {
										((BlueDemonFirstEntity) entity).setAnimation("roar");
									}
									{
										Entity _ent = entity;
										if (!_ent.level().isClientSide() && _ent.getServer() != null) {
											_ent.getServer().getCommands().performPrefixedCommand(new CommandSourceStack(CommandSource.NULL, _ent.position(), _ent.getRotationVector(),
													_ent.level() instanceof ServerLevel ? (ServerLevel) _ent.level() : null, 4, _ent.getName().getString(), _ent.getDisplayName(), _ent.level().getServer(), _ent),
													"photon fx photon:bluedemonroar entity @s 0 -0.5 0 0 0 0 1.5 1.5 1.5 0 false false none");
										}
									}
									if (entity instanceof LivingEntity _livingEntity36 && _livingEntity36.getAttributes().hasAttribute(Attributes.MOVEMENT_SPEED))
										_livingEntity36.getAttribute(Attributes.MOVEMENT_SPEED).setBaseValue(0);
									entity.getPersistentData().putBoolean("Unparry", true);
									entity.getPersistentData().putDouble("tick", 0);
									SinsMod.queueServerWork(10, () -> {
										entity.getPersistentData().putBoolean("Cast2", true);
									});
								}
								if (entity.getPersistentData().getBoolean("Cast2") == true) {
									entityiterator.hurt(new DamageSource(world.holderOrThrow(DamageTypes.MOB_ATTACK), entity), 5);
									if (entityiterator instanceof LivingEntity _entity && !_entity.level().isClientSide())
										_entity.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 10, 3));
								}
							}
						}
					}
				}
			} else if (entity.getPersistentData().getDouble("tick2") > 350) {
				entity.getPersistentData().putDouble("tick2", 0);
				entity.getPersistentData().putBoolean("Cast2", false);
			} else {
				if (entity instanceof LivingEntity _livingEntity49 && _livingEntity49.getAttributes().hasAttribute(Attributes.MOVEMENT_SPEED))
					_livingEntity49.getAttribute(Attributes.MOVEMENT_SPEED).setBaseValue(0.6);
			}
		} else {
			entity.getPersistentData().putDouble("tick", 0);
			entity.getPersistentData().putDouble("tick2", 0);
			if (entity instanceof LivingEntity _livingEntity52 && _livingEntity52.getAttributes().hasAttribute(Attributes.MOVEMENT_SPEED))
				_livingEntity52.getAttribute(Attributes.MOVEMENT_SPEED).setBaseValue(0.2);
		}
	}

	private static Entity findEntityInWorldRange(LevelAccessor world, Class<? extends Entity> clazz, double x, double y, double z, double range) {
		return (Entity) world.getEntitiesOfClass(clazz, AABB.ofSize(new Vec3(x, y, z), range, range, range), e -> true).stream().sorted(Comparator.comparingDouble(e -> e.distanceToSqr(x, y, z))).findFirst().orElse(null);
	}
}