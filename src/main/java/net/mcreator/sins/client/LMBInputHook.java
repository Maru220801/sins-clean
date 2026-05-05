package net.mcreator.sins.client;

import net.mcreator.sins.init.SinsModMobEffects;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.network.protocol.common.ServerboundCustomPayloadPacket;
import net.minecraft.tags.ItemTags;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.InputEvent;

@EventBusSubscriber(modid = "sins", value = Dist.CLIENT)
public final class LMBInputHook {

	@SubscribeEvent
	public static void onMouseButton(InputEvent.MouseButton.Pre event) {
		if (event.getButton() != 0) return; // только ЛКМ

		Minecraft mc = Minecraft.getInstance();
		LocalPlayer p = mc.player;
		if (p == null || mc.screen != null) return;

		boolean isSword = p.getMainHandItem().is(ItemTags.SWORDS);
		boolean hasLightBlade = p.hasEffect(SinsModMobEffects.GODLIGHTBLADE);

		// Если ни меча, ни эффекта — выходим
		if (!isSword && !hasLightBlade) return;

		var conn = mc.getConnection();
		if (conn == null) return;

		if (event.getAction() == 1) { // PRESS
			conn.send(new ServerboundCustomPayloadPacket(
					new net.mcreator.sins.network.LMBClickC2SPayload(true)
			));
		} else if (event.getAction() == 0) { // RELEASE
			conn.send(new ServerboundCustomPayloadPacket(
					new net.mcreator.sins.network.LMBClickC2SPayload(false)
			));
		}
	}

	@SubscribeEvent
	public static void onAttackMapping(InputEvent.InteractionKeyMappingTriggered event) {
		if (!event.isAttack()) return;

		Minecraft mc = Minecraft.getInstance();
		LocalPlayer p = mc.player;
		if (p == null || mc.screen != null) return;

		boolean isSword = p.getMainHandItem().is(ItemTags.SWORDS);
		boolean hasLightBlade = p.hasEffect(SinsModMobEffects.GODLIGHTBLADE);

		// Если ни меча, ни эффекта — не трогаем ваниллу
		if (!isSword && !hasLightBlade) return;

		event.setCanceled(true);
		try {
			event.setSwingHand(false);
		} catch (Throwable ignored) {
		}
	}
}