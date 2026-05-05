package net.mcreator.sins.client;

import net.mcreator.sins.SinsMod;
import com.mojang.blaze3d.platform.InputConstants;
import net.minecraft.client.KeyMapping;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.RegisterKeyMappingsEvent;

@EventBusSubscriber(modid = SinsMod.MODID,
                     bus = EventBusSubscriber.Bus.MOD,
                     value = Dist.CLIENT)
public class KeyBindings {

    public static final KeyMapping FLY_KEY = new KeyMapping(
        "key.sins.toggle_fly",
        InputConstants.KEY_R,
        "key.categories.sins"
    );

    @SubscribeEvent
    public static void onRegisterKeyMappings(RegisterKeyMappingsEvent event) {
        event.register(FLY_KEY);
    }
}