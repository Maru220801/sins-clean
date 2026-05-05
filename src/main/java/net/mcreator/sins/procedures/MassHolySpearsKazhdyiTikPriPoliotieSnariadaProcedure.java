package net.mcreator.sins.procedures;

import net.mcreator.sins.SinsMod;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.network.PacketDistributor;

public class MassHolySpearsKazhdyiTikPriPoliotieSnariadaProcedure {
	public static void execute(LevelAccessor world, Entity entity, Entity immediatesourceentity) {
		if (entity == null || immediatesourceentity == null)
			return;

		if (world instanceof ServerLevel _level) {
			// SCALE: 0.3 + level / 10
			// level=1 -> 0.4, level=15 -> 1.8
			double scaleValue = 0.3 + entity.getPersistentData().getDouble("masslightspears") / 10.0;

			// Передаем визуальный масштаб в систему виртуальных коллизий.
			immediatesourceentity.getPersistentData().putDouble("CollisionBaseRadius", 0.30);
			immediatesourceentity.getPersistentData().putDouble("CollisionVisualScale", scaleValue);
			immediatesourceentity.getPersistentData().putDouble("CollisionPowerCoef", 1.0 + Math.max(0.0, scaleValue - 1.0) * 0.20);

			int holdTicks = 0;
			if (entity.getPersistentData().contains("MassHolySpearsHoldTicks")) {
				holdTicks = entity.getPersistentData().getInt("MassHolySpearsHoldTicks");
			} else if (entity.getPersistentData().contains("SkillHoldTicks")) {
				holdTicks = entity.getPersistentData().getInt("SkillHoldTicks");
			}
			if (holdTicks > 0) {
				immediatesourceentity.getPersistentData().putInt("HoldTicks", holdTicks);
			}

			com.lowdragmc.photon.command.EntityEffectCommand command = new com.lowdragmc.photon.command.EntityEffectCommand();
			command.setLocation(ResourceLocation.parse("photon:mass_holy_spear"));
			command.setEntities(java.util.List.of(immediatesourceentity));
			command.setOffset(new Vec3(0, 0, 0));
			command.setRotation(new Vec3(0, 0, 0));
			command.setScale(new Vec3(scaleValue, scaleValue, scaleValue));
			command.setDelay(0);
			command.setForcedDeath(false);
			command.setAllowMulti(false);
			command.setAutoRotate(com.lowdragmc.photon.client.fx.EntityEffectExecutor.AutoRotate.NONE);
			PacketDistributor.sendToAllPlayers(command);
		}

		// Удаляем снаряд через 10 тиков (0.5 секунды)
		SinsMod.queueServerWork(10, () -> {
			if (!immediatesourceentity.level().isClientSide())
				immediatesourceentity.discard();
		});
	}
}
