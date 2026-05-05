package net.mcreator.sins.procedures;

import net.neoforged.neoforge.event.tick.PlayerTickEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.bus.api.Event;

import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.Entity;

import javax.annotation.Nullable;

@EventBusSubscriber
public class DashTickProcedure {
	@SubscribeEvent
	public static void onPlayerTick(PlayerTickEvent.Post event) {
		execute(event, event.getEntity());
	}

	public static void execute(Entity entity) {
		execute(null, entity);
	}

	private static void execute(@Nullable Event event, Entity entity) {
		if (entity == null)
			return;
		if (entity instanceof Player) {
			if (!(entity instanceof net.minecraft.server.level.ServerPlayer _p))
				return;
			var v = _p.getData(net.mcreator.sins.network.SinsModVariables.PLAYER_VARIABLES);
			int maxDashes = (int) v.INDDash;
			if (maxDashes <= 0) {
				v.AvailableDashes = 0;
				v.DashRegenTimer = 0;
				v.markSyncDirty();
				return;
			}
			if (!_p.onGround()) {
				v.DashRegenTimer = 0;
				v.markSyncDirty();
				return;
			}
			if (v.AirDashesUsed > 0)
				v.AirDashesUsed = 0;
			if (v.AvailableDashes > maxDashes)
				v.AvailableDashes = maxDashes;
			if (v.AvailableDashes < 0)
				v.AvailableDashes = 0;
			// ====== ВРЕМЯ РЕГЕНА С УЧЁТОМ INDDashRegen ======
			// Базово 40 тиков (2 сек), каждый уровень -10%, максимум -50%
			int regenReduction = (int) Math.min(v.INDDashRegen * 10, 50); // 0-50%
			int baseRegenTime = 40;
			int regenTime = baseRegenTime - (baseRegenTime * regenReduction / 100);
			// Минимум 20 тиков (1 сек) при максимальной прокачке
			regenTime = Math.max(regenTime, 20);
			if (v.AvailableDashes < maxDashes) {
				v.DashRegenTimer = v.DashRegenTimer + 1;
				if (v.DashRegenTimer >= regenTime) {
					v.AvailableDashes = v.AvailableDashes + 1;
					v.DashRegenTimer = 0;
					_p.displayClientMessage(net.minecraft.network.chat.Component.literal("+1 Dash | " + (int) v.AvailableDashes + "/" + maxDashes), true);
				}
			} else {
				v.DashRegenTimer = 0;
			}
			v.markSyncDirty();
		}
	}
}