package net.mcreator.sins.procedures;

import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.bus.api.Event;
import net.neoforged.api.distmarker.Dist;

import net.minecraft.client.Minecraft;

import net.mcreator.sins.network.SinsModVariables;
import net.mcreator.sins.client.model.ModelDemonMark;
import net.mcreator.sins.client.model.ModelDemonAssaault;

import javax.annotation.Nullable;

@EventBusSubscriber(Dist.CLIENT)
public class AfterRegisterModelProcedure {
	@SubscribeEvent
	public static void afterModelRegistration(EntityRenderersEvent.AddLayers event) {
		execute(event);
	}

	public static void execute() {
		execute(null);
	}

	private static void execute(@Nullable Event event) {
		SinsModVariables.DemonMarkModel = new ModelDemonMark(Minecraft.getInstance().getEntityModels().bakeLayer(ModelDemonMark.LAYER_LOCATION));
		SinsModVariables.DemonAssault = new ModelDemonAssaault(Minecraft.getInstance().getEntityModels().bakeLayer(ModelDemonAssaault.LAYER_LOCATION));
	}
}