package net.mcreator.sins.skills.fairy;

import net.mcreator.sins.SinsMod;
import net.mcreator.sins.skills.SinsSkillInitFairy;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;

@EventBusSubscriber(modid = SinsMod.MODID, bus = EventBusSubscriber.Bus.MOD)
public final class FairySkillAutoInit {
    private FairySkillAutoInit() {}

    @SubscribeEvent
    public static void onCommonSetup(FMLCommonSetupEvent event) {
        event.enqueueWork(SinsSkillInitFairy::register);
    }
}