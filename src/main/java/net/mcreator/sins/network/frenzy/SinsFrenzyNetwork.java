package net.mcreator.sins.network.frenzy;

import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;

import net.mcreator.sins.SinsMod;
import net.mcreator.sins.network.lockon.S2CLockOnTargetPayload;
import net.mcreator.sins.network.prefrenzy.S2CPreFrenzyPromptPayload;

@EventBusSubscriber(modid = SinsMod.MODID, bus = EventBusSubscriber.Bus.MOD)
public class SinsFrenzyNetwork {

	@SubscribeEvent
	public static void init(FMLCommonSetupEvent event) {
		SinsMod.addNetworkMessage(C2SMarkScrollPayload.TYPE, C2SMarkScrollPayload.STREAM_CODEC, C2SMarkScrollPayload::handleData);
		SinsMod.addNetworkMessage(C2SQteKeyPayload.TYPE, C2SQteKeyPayload.STREAM_CODEC, C2SQteKeyPayload::handleData);

		SinsMod.addNetworkMessage(S2CQtePromptPayload.TYPE, S2CQtePromptPayload.STREAM_CODEC, S2CQtePromptPayload::handleData);
		SinsMod.addNetworkMessage(S2CFrenzyEndPayload.TYPE, S2CFrenzyEndPayload.STREAM_CODEC, S2CFrenzyEndPayload::handleData);

		SinsMod.addNetworkMessage(S2COverloadWarningPayload.TYPE, S2COverloadWarningPayload.STREAM_CODEC, S2COverloadWarningPayload::handleData);

		// NEW
		SinsMod.addNetworkMessage(S2CPreFrenzyPromptPayload.TYPE, S2CPreFrenzyPromptPayload.STREAM_CODEC, S2CPreFrenzyPromptPayload::handleData);
		SinsMod.addNetworkMessage(S2CLockOnTargetPayload.TYPE, S2CLockOnTargetPayload.STREAM_CODEC, S2CLockOnTargetPayload::handleData);
	}
}