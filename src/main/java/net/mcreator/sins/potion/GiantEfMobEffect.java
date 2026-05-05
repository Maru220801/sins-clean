package net.mcreator.sins.potion;

import com.mojang.blaze3d.systems.RenderSystem;
import net.neoforged.neoforge.client.event.RenderPlayerEvent;
import net.neoforged.neoforge.client.extensions.common.RegisterClientExtensionsEvent;
import net.neoforged.neoforge.client.extensions.common.IClientMobEffectExtensions;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.api.distmarker.Dist;

import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.client.gui.screens.inventory.EffectRenderingInventoryScreen;
import net.minecraft.client.gui.GuiGraphics;

import net.mcreator.sins.procedures.GiantMetalEfPriNalozhieniiEffiektaProcedure;
import net.mcreator.sins.procedures.GiantEfPriNalozhieniiEffiektaProcedure;
import net.mcreator.sins.init.SinsModMobEffects;

public class GiantEfMobEffect extends MobEffect {
    public GiantEfMobEffect() {
        super(MobEffectCategory.NEUTRAL, -10066432);
    }

    @Override
    public void onEffectStarted(LivingEntity entity, int amplifier) {
        GiantEfPriNalozhieniiEffiektaProcedure.execute(entity);
    }

    @Override
    public boolean shouldApplyEffectTickThisTick(int duration, int amplifier) {
        return true;
    }

    @Override
    public boolean applyEffectTick(LivingEntity entity, int amplifier) {
        GiantMetalEfPriNalozhieniiEffiektaProcedure.execute(entity);
        return super.applyEffectTick(entity, amplifier);
    }

    // ==================== MOD BUS EVENTS ====================
    
    @EventBusSubscriber(modid = "sins", bus = EventBusSubscriber.Bus.MOD)
    public static class ModEvents {
        @SubscribeEvent
        public static void registerMobEffectExtensions(RegisterClientExtensionsEvent event) {
            event.registerMobEffect(new IClientMobEffectExtensions() {
                @Override
                public boolean isVisibleInInventory(MobEffectInstance effect) {
                    return false;
                }

                @Override
                public boolean renderInventoryText(MobEffectInstance instance, EffectRenderingInventoryScreen<?> screen, GuiGraphics guiGraphics, int x, int y, int blitOffset) {
                    return false;
                }

                @Override
                public boolean isVisibleInGui(MobEffectInstance effect) {
                    return false;
                }
            }, SinsModMobEffects.GIANT_EF.get());
        }
    }

    // ==================== CLIENT RENDER EVENTS ====================
    
    @EventBusSubscriber(modid = "sins", value = Dist.CLIENT)
    public static class ClientEvents {

        @SubscribeEvent
        public static void onRenderPlayerPre(RenderPlayerEvent.Pre event) {
            Player player = event.getEntity();
            if (player.hasEffect(SinsModMobEffects.GIANT_EF)) {
                // Тёмный металлический серый
                RenderSystem.setShaderColor(0.35f, 0.35f, 0.40f, 1.0f);
            }
        }

        @SubscribeEvent
        public static void onRenderPlayerPost(RenderPlayerEvent.Post event) {
            Player player = event.getEntity();
            if (player.hasEffect(SinsModMobEffects.GIANT_EF)) {
                // Сброс цвета
                RenderSystem.setShaderColor(1.0f, 1.0f, 1.0f, 1.0f);
            }
        }
    }
}