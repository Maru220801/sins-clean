package net.mcreator.sins.fairyforest;

import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.EntityJoinLevelEvent;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.monster.Slime;

import net.mcreator.sins.SinsMod;

@EventBusSubscriber(modid = SinsMod.MODID)
public class FairyForestMobProtection {

	/**
	 * Блокируем спавн враждебных мобов внутри леса только если барьер реально активен.
	 * Если барьера нет — мобы могут войти/появиться.
	 * Уже находящихся внутри больше не удаляем.
	 */
	@SubscribeEvent
	public static void onEntityJoin(EntityJoinLevelEvent event) {
		if (event.getLevel().isClientSide()) return;
		if (!(event.getLevel() instanceof ServerLevel level)) return;
		if (level.dimension() != net.minecraft.world.level.Level.OVERWORLD) return;

		Entity entity = event.getEntity();
		if (!(entity instanceof Monster) && !(entity instanceof Slime)) return;

		FairyForestSavedData d = FairyForestSavedData.get(level);
		if (!FairyForestBarrierSystem.isFullBarrierActive(d)) return;

		if (FairyForestManager.isInsideForest(level, entity.blockPosition())) {
			event.setCanceled(true);
			entity.discard();
		}
	}
}