package net.mcreator.sins.procedures;

import net.neoforged.neoforge.network.PacketDistributor;

import net.minecraft.commands.CommandSource;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;

import net.mcreator.sins.network.PlayPlayerAnimationMessage;

public class FlyPriNazhatiiKlavishiProcedure {
	public static void execute(Entity entity) {
		if (entity == null) return;

		// Переключаем Fly
		CompoundTag data = entity.getPersistentData();
		boolean newState = !data.getBoolean("Fly");
		data.putBoolean("Fly", newState);

		// Если выключили — сразу чистим эффекты/анимацию, чтобы не ждать тика
		if (!newState) {
			entity.setNoGravity(false);

			if (!entity.level().isClientSide() && entity.level() instanceof ServerLevel sl) {
				// stop animation
				PacketDistributor.sendToPlayersInDimension(
					sl,
					new PlayPlayerAnimationMessage(entity.getId(), "", false, false)
				);

				// remove photon (твой старый эффект)
				if (entity.getServer() != null) {
					entity.getServer().getCommands().performPrefixedCommand(
						new CommandSourceStack(
							CommandSource.NULL,
							entity.position(),
							entity.getRotationVector(),
							sl,
							4,
							entity.getName().getString(),
							entity.getDisplayName(),
							entity.level().getServer(),
							entity
						),
						"/photon fx remove entity @s false photon:flywawe"
					);
				}
			}
		}
	}
}