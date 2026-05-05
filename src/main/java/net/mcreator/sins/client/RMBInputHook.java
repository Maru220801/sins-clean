package net.mcreator.sins.client;

import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.network.protocol.common.ServerboundCustomPayloadPacket;
import net.minecraft.tags.ItemTags;

import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.InputEvent;

@EventBusSubscriber(modid = "sins", value = Dist.CLIENT)
public final class RMBInputHook {

    @SubscribeEvent
    public static void onMouseButton(InputEvent.MouseButton.Pre event) {
        if (event.getButton() != 1) return; // только ПКМ (кнопка 1)

        Minecraft mc = Minecraft.getInstance();
        LocalPlayer p = mc.player;
        if (p == null || mc.screen != null) return;

        boolean isSword = p.getMainHandItem().is(ItemTags.SWORDS);
        if (!isSword) return; // не меч — ничего не перехватываем

        var conn = mc.getConnection();
        if (conn == null) return;

        if (event.getAction() == 1) { // PRESS
            conn.send(new ServerboundCustomPayloadPacket(new net.mcreator.sins.network.RMBClickC2SPayload(true)));
        } else if (event.getAction() == 0) { // RELEASE
            conn.send(new ServerboundCustomPayloadPacket(new net.mcreator.sins.network.RMBClickC2SPayload(false)));
        }

        // Отменяем стандартное действие ПКМ (блок щитом и т.д.)
        event.setCanceled(true);
    }

    @SubscribeEvent
    public static void onUseMapping(InputEvent.InteractionKeyMappingTriggered event) {
        if (!event.isUseItem()) return; // только Use (ПКМ)

        Minecraft mc = Minecraft.getInstance();
        LocalPlayer p = mc.player;
        if (p == null || mc.screen != null) return;

        boolean isSword = p.getMainHandItem().is(ItemTags.SWORDS);
        if (!isSword) return; // не меч — не отменяем ваниллу

        event.setCanceled(true);
        try { event.setSwingHand(false); } catch (Throwable ignored) {}
    }
}