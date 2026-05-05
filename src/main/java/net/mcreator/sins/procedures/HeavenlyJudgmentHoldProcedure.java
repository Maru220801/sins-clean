package net.mcreator.sins.procedures;

import net.mcreator.sins.skills.MagicScaling;
import net.mcreator.sins.skills.SkillHoldManager;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.network.PacketDistributor;

public class HeavenlyJudgmentHoldProcedure {
	public static void execute(LevelAccessor world, Entity entity) {
		if (entity == null || entity.level().isClientSide()) return;

		if (!entity.getPersistentData().getBoolean("HJ_Charging")) {
			entity.getPersistentData().putBoolean("HJ_Charging", true);
			entity.getPersistentData().putDouble("HJ_X", entity.getX());
			entity.getPersistentData().putDouble("HJ_Y", entity.getY());
			entity.getPersistentData().putDouble("HJ_Z", entity.getZ());
		}

		int holdTicks = SkillHoldManager.getHoldingTicks(entity);
		if (holdTicks <= 0) holdTicks = entity.getPersistentData().getInt("HJ_HoldTicks") + 1;
		entity.getPersistentData().putInt("HJ_HoldTicks", holdTicks);

		double x = entity.getPersistentData().getDouble("HJ_X");
		double y = entity.getPersistentData().getDouble("HJ_Y");
		double z = entity.getPersistentData().getDouble("HJ_Z");

		double chargePower = Math.min(holdTicks, 100) / 100.0;
		double scale = (0.2 + chargePower * 2.8) * MagicScaling.radiusMultiplier(entity);

		if (holdTicks == 1 || holdTicks % 4 == 0) {
			sendBlockPhoton(world, x, y, z, "photon:heavenly_judgment_circle", 0, 40.0, 0, scale);
		}
	}

	private static void sendBlockPhoton(LevelAccessor world, double x, double y, double z, String effectId, double addX, double addY, double addZ, double scale) {
		try {
			if (!(world instanceof ServerLevel serverLevel)) return;

			BlockPos pos = BlockPos.containing(x, y, z);
			double offX = x - pos.getX();
			double offY = y - pos.getY();
			double offZ = z - pos.getZ();

			com.lowdragmc.photon.command.BlockEffectCommand command = new com.lowdragmc.photon.command.BlockEffectCommand();
			command.setLocation(ResourceLocation.parse(effectId));
			command.setPos(pos);
			command.setOffset(new Vec3(offX + addX, offY + addY, offZ + addZ));
			command.setRotation(Vec3.ZERO);
			command.setScale(new Vec3(scale, scale, scale));
			command.setDelay(0);
			command.setForcedDeath(false);
			command.setAllowMulti(true);
			command.setCheckState(false);

			PacketDistributor.sendToPlayersTrackingChunk(serverLevel, new ChunkPos(pos), command);
		} catch (Exception ignored) {}
	}
}