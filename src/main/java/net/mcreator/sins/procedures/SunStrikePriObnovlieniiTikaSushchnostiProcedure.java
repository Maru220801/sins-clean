package net.mcreator.sins.procedures;

import virtuoel.pehkui.api.ScaleTypes;
import virtuoel.pehkui.api.ScaleOperations;

import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.CommandSource;

import net.mcreator.sins.network.SinsModVariables;
import net.mcreator.sins.init.SinsModMobEffects;
import net.mcreator.sins.SinsMod;

import java.util.Comparator;

public class SunStrikePriObnovlieniiTikaSushchnostiProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z, Entity entity, Entity immediatesourceentity) {
		if (entity == null || immediatesourceentity == null)
			return;
		double FairyTick = 0;
		if (FairyTick == 0) {
			{
				Entity _ent = immediatesourceentity;
				if (!_ent.level().isClientSide() && _ent.getServer() != null) {
					_ent.getServer().getCommands().performPrefixedCommand(new CommandSourceStack(CommandSource.NULL, _ent.position(), _ent.getRotationVector(), _ent.level() instanceof ServerLevel ? (ServerLevel) _ent.level() : null, 4,
							_ent.getName().getString(), _ent.getDisplayName(), _ent.level().getServer(), _ent), "/photon fx photon:sunstrike1 entity @s 0 0 0 0 0 0 0 false false");
				}
			}
			FairyTick = 1;
		}
		immediatesourceentity.setNoGravity(true);
		if (entity.getData(SinsModVariables.PLAYER_VARIABLES).pressed_sunstrike == true) {
			if (ScaleTypes.BASE.getScaleData(immediatesourceentity).getTargetScale() >= 5) {
				ScaleTypes.BASE.getScaleData(immediatesourceentity).setTargetScale((float) ScaleOperations.ADD.applyAsDouble(ScaleTypes.BASE.getScaleData(immediatesourceentity).getTargetScale(), 0.05));
			}
			if (ScaleTypes.BASE.getScaleData(immediatesourceentity).getTargetScale() < 5) {
				ScaleTypes.BASE.getScaleData(immediatesourceentity).setTargetScale((float) ScaleOperations.ADD.applyAsDouble(ScaleTypes.BASE.getScaleData(immediatesourceentity).getTargetScale(), 0.2));
			}
		}
		immediatesourceentity.setDeltaMovement(new Vec3((entity.getLookAngle().x), (entity.getLookAngle().y), (entity.getLookAngle().z)));
		{
			final Vec3 _center = new Vec3(x, y, z);
			for (Entity entityiterator : world.getEntitiesOfClass(Entity.class, new AABB(_center, _center).inflate(4 / 2d), e -> true).stream().sorted(Comparator.comparingDouble(_entcnd -> _entcnd.distanceToSqr(_center))).toList()) {
				if (!(entityiterator == entity)) {
					if (entityiterator instanceof LivingEntity _livEnt11 && _livEnt11.hasEffect(SinsModMobEffects.CHECK_SUN_HIT)) {
						if (entityiterator instanceof LivingEntity) {
							{
								Entity _ent = entityiterator;
								_ent.teleportTo((immediatesourceentity.getX()), (immediatesourceentity.getY()), (immediatesourceentity.getZ()));
								if (_ent instanceof ServerPlayer _serverPlayer)
									_serverPlayer.connection.teleport((immediatesourceentity.getX()), (immediatesourceentity.getY()), (immediatesourceentity.getZ()), _ent.getYRot(), _ent.getXRot());
							}
						}
					}
				}
			}
		}
		SinsMod.queueServerWork(70, () -> {
			{
				Entity _ent = immediatesourceentity;
				if (!_ent.level().isClientSide() && _ent.getServer() != null) {
					_ent.getServer().getCommands().performPrefixedCommand(new CommandSourceStack(CommandSource.NULL, _ent.position(), _ent.getRotationVector(), _ent.level() instanceof ServerLevel ? (ServerLevel) _ent.level() : null, 4,
							_ent.getName().getString(), _ent.getDisplayName(), _ent.level().getServer(), _ent), "/photon fx photon:sunstrikebeam entity @s 0 0 0 0 0 0 0 false false");
				}
			}
		});
		SinsMod.queueServerWork(80, () -> {
			if (!immediatesourceentity.level().isClientSide())
				immediatesourceentity.discard();
		});
	}
}