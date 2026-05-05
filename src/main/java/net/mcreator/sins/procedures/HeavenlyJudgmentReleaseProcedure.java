package net.mcreator.sins.procedures;

import net.mcreator.sins.entity.HeavenlyJudgmentProjectileEntity;
import net.mcreator.sins.init.SinsModEntities;
import net.mcreator.sins.skills.MagicScaling;
import net.mcreator.sins.skills.SkillHoldManager;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.network.PacketDistributor;

import java.util.List;

public class HeavenlyJudgmentReleaseProcedure {
	public static void execute(LevelAccessor world, Entity entity) {
		if (entity == null || entity.level().isClientSide()) return;
		if (!entity.getPersistentData().getBoolean("HJ_Charging")) return;

		double x = entity.getPersistentData().getDouble("HJ_X");
		double y = entity.getPersistentData().getDouble("HJ_Y");
		double z = entity.getPersistentData().getDouble("HJ_Z");

		int holdTicks = SkillHoldManager.getHoldingTicks(entity);
		if (holdTicks <= 0) holdTicks = entity.getPersistentData().getInt("HJ_HoldTicks");

		int clampedCharge = Math.min(Math.max(holdTicks, 0), 100);
		double chargePower = clampedCharge / 100.0;
		double beamScale = (0.2 + chargePower * 2.8) * MagicScaling.radiusMultiplier(entity);

		if (world instanceof ServerLevel serverLevel) {
			HeavenlyJudgmentProjectileEntity projectile = new HeavenlyJudgmentProjectileEntity(SinsModEntities.HEAVENLY_JUDGMENT_PROJECTILE.get(), serverLevel);
			projectile.setPos(x, y + 120, z);
			projectile.setOwner(entity);
			projectile.getPersistentData().putInt("ChargeTicks", clampedCharge);
			projectile.shoot(0, -9.0, 0, 1.0f, 0f);
			serverLevel.addFreshEntity(projectile);

			sendEntityPhoton(projectile, "photon:heavenly_judgment_beam", 0, 0, 0, beamScale);
		}

		entity.getPersistentData().putBoolean("HJ_Charging", false);
		entity.getPersistentData().putDouble("HJ_X", 0);
		entity.getPersistentData().putDouble("HJ_Y", 0);
		entity.getPersistentData().putDouble("HJ_Z", 0);
		entity.getPersistentData().putInt("HJ_HoldTicks", 0);
	}

	private static void sendEntityPhoton(Entity anchor, String effectId, double offX, double offY, double offZ, double scale) {
		try {
			com.lowdragmc.photon.command.EntityEffectCommand command = new com.lowdragmc.photon.command.EntityEffectCommand();
			command.setLocation(ResourceLocation.parse(effectId));
			command.setEntities(List.of(anchor));
			command.setOffset(new Vec3(offX, offY, offZ));
			command.setRotation(Vec3.ZERO);
			command.setScale(new Vec3(scale, scale, scale));
			command.setDelay(0);
			command.setForcedDeath(false);
			command.setAllowMulti(true);
			command.setAutoRotate(com.lowdragmc.photon.client.fx.EntityEffectExecutor.AutoRotate.NONE);
			PacketDistributor.sendToAllPlayers(command);
		} catch (Exception ignored) {}
	}
}