package net.mcreator.sins.procedures;

import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.commands.arguments.EntityAnchorArgument;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.CommandSource;

import net.mcreator.sins.network.SinsModVariables;
import net.mcreator.sins.entity.ChastiefolEntity;

import java.util.Comparator;

public class ChastiefolPriObnovlieniiTikaSushchnostiProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
		if (entity == null)
			return;
		double radius = 0;
		double yOffset = 0;
		double k = 0;
		double len = 0;
		double rightX = 0;
		double rightZ = 0;
		double tx = 0;
		double ty = 0;
		double tz = 0;
		entity.setNoGravity(true);
		entity.fallDistance = 0;
		if (!(entity.getPersistentData().getString("ChastiefolState")).equals("Heal")) {
			if ((entity.getPersistentData().getString("ChastiefolState")).equals("Idle")) {
				{
					final Vec3 _center = new Vec3(x, y, z);
					for (Entity entityiterator : world.getEntitiesOfClass(Entity.class, new AABB(_center, _center).inflate(1024 / 2d), e -> true).stream().sorted(Comparator.comparingDouble(_entcnd -> _entcnd.distanceToSqr(_center))).toList()) {
						if ((entity.getPersistentData().getString("ChastiefolUUID")).equals(entityiterator.getStringUUID())) {
							entity.getPersistentData().putDouble("AttackTime", 0);
							radius = 1;
							yOffset = 1.6;
							k = 0.35;
							len = Math.sqrt(entityiterator.getLookAngle().x * entityiterator.getLookAngle().x + entityiterator.getLookAngle().z * entityiterator.getLookAngle().z);
							if (len < 0.001) {
								rightX = 1;
								rightZ = 0;
							} else {
								rightX = entityiterator.getLookAngle().z / len;
								rightZ = (entityiterator.getLookAngle().x - entityiterator.getLookAngle().x * 2) / len;
							}
							tx = entityiterator.getX() + rightX * radius;
							ty = entityiterator.getY() + yOffset;
							tz = entityiterator.getZ() + rightZ * radius;
							entity.setDeltaMovement(new Vec3(((tx - entity.getX()) * k), ((ty - entity.getY()) * k), ((tz - entity.getZ()) * k)));
							entity.lookAt(EntityAnchorArgument.Anchor.EYES, new Vec3((x + entityiterator.getLookAngle().x), y, (z + entityiterator.getLookAngle().z)));
						}
					}
				}
			} else if ((entity.getPersistentData().getString("ChastiefolState")).equals("Attack")) {
				{
					final Vec3 _center = new Vec3(x, y, z);
					for (Entity entityiterator : world.getEntitiesOfClass(Entity.class, new AABB(_center, _center).inflate(5 / 2d), e -> true).stream().sorted(Comparator.comparingDouble(_entcnd -> _entcnd.distanceToSqr(_center))).toList()) {
						if (!(entity.getPersistentData().getString("ChastiefolUUID")).equals(entityiterator.getStringUUID())) {
							if (!(entity == entityiterator)) {
								entityiterator.hurt(new DamageSource(world.holderOrThrow(DamageTypes.GENERIC), entity), (float) (5 + entity.getData(SinsModVariables.PLAYER_VARIABLES).Minmana / 250));
								entityiterator.push((entity.getZ() - entityiterator.getZ()), (entity.getX() - entityiterator.getX()), (entity.getY() - entityiterator.getY()));
							}
						}
					}
				}
				entity.getPersistentData().putDouble("AttackTime", (entity.getPersistentData().getDouble("AttackTime") + 1));
				if (entity.getPersistentData().getDouble("AttackTime") >= 80) {
					if (entity.isAlive()) {
						entity.getPersistentData().putString("ChastiefolState", "Idle");
						if (entity instanceof ChastiefolEntity _ent44) {
							_ent44.getEntityData().set(ChastiefolEntity.ANIM, 1000);
							_ent44.getEntityData().set(ChastiefolEntity.ANIM, -1 - 4);
						}
						{
							Entity _ent = entity;
							if (!_ent.level().isClientSide() && _ent.getServer() != null) {
								_ent.getServer().getCommands().performPrefixedCommand(new CommandSourceStack(CommandSource.NULL, _ent.position(), _ent.getRotationVector(), _ent.level() instanceof ServerLevel ? (ServerLevel) _ent.level() : null, 4,
										_ent.getName().getString(), _ent.getDisplayName(), _ent.level().getServer(), _ent), "photon fx remove entity @s false photon:chastiefolver");
							}
						}
					}
				}
			}
		} else {
			if (entity instanceof LivingEntity _entity)
				_entity.setHealth((float) ((entity instanceof LivingEntity _livEnt ? _livEnt.getHealth() : -1) + 0.5));
			{
				Entity _ent = entity;
				if (!_ent.level().isClientSide() && _ent.getServer() != null) {
					_ent.getServer().getCommands().performPrefixedCommand(new CommandSourceStack(CommandSource.NULL, _ent.position(), _ent.getRotationVector(), _ent.level() instanceof ServerLevel ? (ServerLevel) _ent.level() : null, 4,
							_ent.getName().getString(), _ent.getDisplayName(), _ent.level().getServer(), _ent), "/photon fx photon:chastiefolheal entity @s 0 0 0 0 0 0 1 1 1 0 false false xrot");
				}
			}
			if ((entity instanceof LivingEntity _livEnt ? _livEnt.getHealth() : -1) >= (entity instanceof LivingEntity _livEnt ? _livEnt.getMaxHealth() : -1)) {
				entity.getPersistentData().putString("ChastiefolState", "Idle");
			}
		}
	}
}