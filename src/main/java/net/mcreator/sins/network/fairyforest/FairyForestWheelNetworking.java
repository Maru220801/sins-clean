package net.mcreator.sins.network.fairyforest;

import net.mcreator.sins.fairyforest.FairyForestKingMenuNetworking;
import net.mcreator.sins.fairyforest.FairyForestSavedData;
import net.minecraft.server.level.ServerPlayer;

/**
 * Совместимый bridge для старого кода/MCreator.
 * Теперь это не пустая заглушка: вызов openWheelFor реально отправляет игроку payload меню.
 */
public class FairyForestWheelNetworking {
	public static void registerMessages() {
		// NeoForge payload registration вынесен в FairyForestKingMenuNetworking.
	}

	public static void openWheelFor(ServerPlayer player, FairyForestSavedData d) {
		if (player == null) return;
		if (!(player.level() instanceof net.minecraft.server.level.ServerLevel level)) return;
		FairyForestKingMenuNetworking.sendMenu(player, level);
	}
}
