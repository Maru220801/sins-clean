/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.sins.init;

import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;

import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.network.chat.Component;
import net.minecraft.core.registries.Registries;

import net.mcreator.sins.SinsMod;

@EventBusSubscriber
public class SinsModTabs {
	public static final DeferredRegister<CreativeModeTab> REGISTRY = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, SinsMod.MODID);
	public static final DeferredHolder<CreativeModeTab, CreativeModeTab> RELICS = REGISTRY.register("relics",
			() -> CreativeModeTab.builder().title(Component.translatable("item_group.sins.relics")).icon(() -> new ItemStack(SinsModItems.LOST_VAYNE_SWORD.get())).displayItems((parameters, tabData) -> {
				tabData.accept(SinsModItems.BANRELIC.get());
				tabData.accept(SinsModItems.HARRIT.get());
				tabData.accept(SinsModItems.LOST_VAYNE_SWORD.get());
				tabData.accept(SinsModItems.GIDEON_HAMMER.get());
				tabData.accept(SinsModItems.RITTACORALBLADE.get());
			}).build());
	public static final DeferredHolder<CreativeModeTab, CreativeModeTab> SEVEN_DEADLY_SINS = REGISTRY.register("seven_deadly_sins",
			() -> CreativeModeTab.builder().title(Component.translatable("item_group.sins.seven_deadly_sins")).icon(() -> new ItemStack(SinsModItems.EXP_10.get())).displayItems((parameters, tabData) -> {
				tabData.accept(SinsModItems.EXP_1.get());
				tabData.accept(SinsModItems.EXP_50.get());
				tabData.accept(SinsModItems.EXP_25.get());
				tabData.accept(SinsModItems.EXP_100.get());
				tabData.accept(SinsModItems.EXP_10.get());
				tabData.accept(SinsModItems.UNLOCK_RACE_MAGIC.get());
				tabData.accept(SinsModItems.DMS_1_V_1_HELMET.get());
				tabData.accept(SinsModItems.DMS_1_V_2_HELMET.get());
				tabData.accept(SinsModItems.DMS_1_V_3_HELMET.get());
				tabData.accept(SinsModItems.DMS_1_V_4_HELMET.get());
				tabData.accept(SinsModItems.DMS_1_V_5_HELMET.get());
				tabData.accept(SinsModItems.DMS_2_V_1_HELMET.get());
				tabData.accept(SinsModItems.DMS_3_V_1_HELMET.get());
				tabData.accept(SinsModItems.DMS_4_V_1_HELMET.get());
			}).withTabsBefore(RELICS.getId()).build());
	public static final DeferredHolder<CreativeModeTab, CreativeModeTab> WEAPONS = REGISTRY.register("weapons",
			() -> CreativeModeTab.builder().title(Component.translatable("item_group.sins.weapons")).icon(() -> new ItemStack(SinsModItems.HAUZER_LANCE.get())).displayItems((parameters, tabData) -> {
				tabData.accept(SinsModItems.HAUZER_LANCE.get());
				tabData.accept(SinsModItems.GALANSICKLE.get());
				tabData.accept(SinsModItems.GILLA_RAPIER.get());
				tabData.accept(SinsModItems.ZELDRIS_SWORD.get());
			}).withTabsBefore(SEVEN_DEADLY_SINS.getId()).build());
	public static final DeferredHolder<CreativeModeTab, CreativeModeTab> MISC = REGISTRY.register("misc",
			() -> CreativeModeTab.builder().title(Component.translatable("item_group.sins.misc")).icon(() -> new ItemStack(SinsModItems.EXP_25.get())).displayItems((parameters, tabData) -> {
				tabData.accept(SinsModItems.DEMON_ASSAULT_ARMOR_HELMET.get());
				tabData.accept(SinsModItems.DEMON_ASSAULT_ARMOR_CHESTPLATE.get());
				tabData.accept(SinsModItems.DEMON_ASSAULT_ARMOR_LEGGINGS.get());
			}).withTabsBefore(WEAPONS.getId()).build());

	@SubscribeEvent
	public static void buildTabContentsVanilla(BuildCreativeModeTabContentsEvent tabData) {
		if (tabData.getTabKey() == CreativeModeTabs.COMBAT) {
			tabData.accept(SinsModItems.HARRIT_ARROW_ITEM.get());
		} else if (tabData.getTabKey() == CreativeModeTabs.SPAWN_EGGS) {
			tabData.accept(SinsModItems.SMALL_KOVCHEG_SPAWN_EGG.get());
			tabData.accept(SinsModItems.SACRED_BARRIER_DOME_SPAWN_EGG.get());
		}
	}
}