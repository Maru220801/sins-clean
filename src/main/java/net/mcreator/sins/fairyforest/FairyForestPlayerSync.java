package net.mcreator.sins.fairyforest;

import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.player.PlayerEvent;

import net.mcreator.sins.SinsMod;
import net.mcreator.sins.network.SinsModVariables;

@EventBusSubscriber(modid = SinsMod.MODID)
public class FairyForestPlayerSync {

	@SubscribeEvent
	public static void onClone(PlayerEvent.Clone event) {
		if (event.getOriginal() == null || event.getEntity() == null) return;

		SinsModVariables.PlayerVariables oldData = event.getOriginal().getData(SinsModVariables.PLAYER_VARIABLES);
		SinsModVariables.PlayerVariables newData = event.getEntity().getData(SinsModVariables.PLAYER_VARIABLES);

		newData.BP = oldData.BP;
	}
}