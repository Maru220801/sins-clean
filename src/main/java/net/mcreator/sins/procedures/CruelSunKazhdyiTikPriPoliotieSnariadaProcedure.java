package net.mcreator.sins.procedures;

import virtuoel.pehkui.api.ScaleTypes;
import virtuoel.pehkui.api.ScaleOperations;

import net.minecraft.world.phys.Vec3;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.entity.Entity;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.CommandSource;

import net.mcreator.sins.entity.SruelSunDownEntity;
import net.mcreator.sins.entity.CruelSunEntity;
import net.mcreator.sins.SinsMod;

public class CruelSunKazhdyiTikPriPoliotieSnariadaProcedure {
	public static void execute(LevelAccessor world, Entity entity, Entity immediatesourceentity) {
		if (entity == null || immediatesourceentity == null)
			return;
		if (immediatesourceentity instanceof CruelSunEntity) {
			immediatesourceentity.setNoGravity(true);
			{
				Entity _ent = immediatesourceentity;
				if (!_ent.level().isClientSide() && _ent.getServer() != null) {
					_ent.getServer().getCommands().performPrefixedCommand(new CommandSourceStack(CommandSource.NULL, _ent.position(), _ent.getRotationVector(), _ent.level() instanceof ServerLevel ? (ServerLevel) _ent.level() : null, 4,
							_ent.getName().getString(), _ent.getDisplayName(), _ent.level().getServer(), _ent), "/photon fx photon:bigsun entity @s 0 0 0 0 0 0 0 true false");
				}
			}
			SinsMod.queueServerWork(250, () -> {
				if (!immediatesourceentity.level().isClientSide())
					immediatesourceentity.discard();
			});
			ScaleTypes.HITBOX_HEIGHT.getScaleData(immediatesourceentity).setTargetScale((float) ScaleOperations.SET.applyAsDouble(ScaleTypes.HITBOX_HEIGHT.getScaleData(immediatesourceentity).getTargetScale(), 20));
			ScaleTypes.HITBOX_WIDTH.getScaleData(immediatesourceentity).setTargetScale((float) ScaleOperations.SET.applyAsDouble(ScaleTypes.HITBOX_WIDTH.getScaleData(immediatesourceentity).getTargetScale(), 30));
			SinsMod.queueServerWork(60, () -> {
				immediatesourceentity.setDeltaMovement(new Vec3((entity.getLookAngle().x * 2), (entity.getLookAngle().y * 2), (entity.getLookAngle().z * 2)));
			});
		}
		if (immediatesourceentity instanceof SruelSunDownEntity) {
			immediatesourceentity.setNoGravity(true);
			{
				Entity _ent = immediatesourceentity;
				if (!_ent.level().isClientSide() && _ent.getServer() != null) {
					_ent.getServer().getCommands().performPrefixedCommand(new CommandSourceStack(CommandSource.NULL, _ent.position(), _ent.getRotationVector(), _ent.level() instanceof ServerLevel ? (ServerLevel) _ent.level() : null, 4,
							_ent.getName().getString(), _ent.getDisplayName(), _ent.level().getServer(), _ent), "/photon fx photon:bigsundown entity @s 0 0 0 0 0 0 0 true false");
				}
			}
			SinsMod.queueServerWork(250, () -> {
				if (!immediatesourceentity.level().isClientSide())
					immediatesourceentity.discard();
			});
			ScaleTypes.HITBOX_HEIGHT.getScaleData(immediatesourceentity).setTargetScale((float) ScaleOperations.SET.applyAsDouble(ScaleTypes.HITBOX_HEIGHT.getScaleData(immediatesourceentity).getTargetScale(), 20));
			ScaleTypes.HITBOX_WIDTH.getScaleData(immediatesourceentity).setTargetScale((float) ScaleOperations.SET.applyAsDouble(ScaleTypes.HITBOX_WIDTH.getScaleData(immediatesourceentity).getTargetScale(), 30));
			{
				Entity _ent = entity;
				_ent.teleportTo((immediatesourceentity.getX()), (immediatesourceentity.getY() + 10), (immediatesourceentity.getZ()));
				if (_ent instanceof ServerPlayer _serverPlayer)
					_serverPlayer.connection.teleport((immediatesourceentity.getX()), (immediatesourceentity.getY() + 10), (immediatesourceentity.getZ()), _ent.getYRot(), _ent.getXRot());
			}
		}
	}
}