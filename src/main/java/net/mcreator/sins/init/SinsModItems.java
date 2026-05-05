/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.sins.init;

import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.common.DeferredSpawnEggItem;

import net.minecraft.world.item.Item;

import net.mcreator.sins.item.*;
import net.mcreator.sins.SinsMod;

public class SinsModItems {
	public static final DeferredRegister.Items REGISTRY = DeferredRegister.createItems(SinsMod.MODID);
	public static final DeferredItem<Item> BANRELIC = REGISTRY.register("banrelic", BanrelicItem::new);
	public static final DeferredItem<Item> HARRIT = REGISTRY.register("harrit", HarritItem::new);
	public static final DeferredItem<Item> HARRIT_ARROW_ITEM = REGISTRY.register("harrit_arrow_item", HarritArrowItemItem::new);
	public static final DeferredItem<Item> EXP_1 = REGISTRY.register("exp_1", Exp1Item::new);
	public static final DeferredItem<Item> EXP_50 = REGISTRY.register("exp_50", Exp50Item::new);
	public static final DeferredItem<Item> EXP_25 = REGISTRY.register("exp_25", Exp25Item::new);
	public static final DeferredItem<Item> EXP_100 = REGISTRY.register("exp_100", Exp100Item::new);
	public static final DeferredItem<Item> EXP_10 = REGISTRY.register("exp_10", Exp10Item::new);
	public static final DeferredItem<Item> UNLOCK_RACE_MAGIC = REGISTRY.register("unlock_race_magic", UnlockRaceMagicItem::new);
	public static final DeferredItem<Item> GIANT_METAL_HELMET = REGISTRY.register("giant_metal_helmet", GiantMetalItem.Helmet::new);
	public static final DeferredItem<Item> GIANT_METAL_CHESTPLATE = REGISTRY.register("giant_metal_chestplate", GiantMetalItem.Chestplate::new);
	public static final DeferredItem<Item> GIANT_METAL_LEGGINGS = REGISTRY.register("giant_metal_leggings", GiantMetalItem.Leggings::new);
	public static final DeferredItem<Item> LOST_VAYNE_SWORD = REGISTRY.register("lost_vayne_sword", LostVayneSwordItem::new);
	public static final DeferredItem<Item> GIDEON_HAMMER = REGISTRY.register("gideon_hammer", GideonHammerItem::new);
	public static final DeferredItem<Item> RITTACORALBLADE = REGISTRY.register("rittacoralblade", RittacoralbladeItem::new);
	public static final DeferredItem<Item> HAUZER_LANCE = REGISTRY.register("hauzer_lance", HauzerLanceItem::new);
	public static final DeferredItem<Item> GALANSICKLE = REGISTRY.register("galansickle", GalansickleItem::new);
	public static final DeferredItem<Item> GILLA_RAPIER = REGISTRY.register("gilla_rapier", GillaRapierItem::new);
	public static final DeferredItem<Item> DMS_1_V_1_HELMET = REGISTRY.register("dms_1_v_1_helmet", DMS1V1Item.Helmet::new);
	public static final DeferredItem<Item> DMS_1_V_2_HELMET = REGISTRY.register("dms_1_v_2_helmet", DMS1V2Item.Helmet::new);
	public static final DeferredItem<Item> DMS_1_V_3_HELMET = REGISTRY.register("dms_1_v_3_helmet", DMS1V3Item.Helmet::new);
	public static final DeferredItem<Item> DMS_1_V_4_HELMET = REGISTRY.register("dms_1_v_4_helmet", DMS1V4Item.Helmet::new);
	public static final DeferredItem<Item> DMS_1_V_5_HELMET = REGISTRY.register("dms_1_v_5_helmet", DMS1V5Item.Helmet::new);
	public static final DeferredItem<Item> DMS_2_V_1_HELMET = REGISTRY.register("dms_2_v_1_helmet", DMS2V1Item.Helmet::new);
	public static final DeferredItem<Item> DMS_3_V_1_HELMET = REGISTRY.register("dms_3_v_1_helmet", DMS3V1Item.Helmet::new);
	public static final DeferredItem<Item> DMS_4_V_1_HELMET = REGISTRY.register("dms_4_v_1_helmet", DMS4V1Item.Helmet::new);
	public static final DeferredItem<Item> DEMON_ASSAULT_ARMOR_HELMET = REGISTRY.register("demon_assault_armor_helmet", DemonAssaultArmorItem.Helmet::new);
	public static final DeferredItem<Item> DEMON_ASSAULT_ARMOR_CHESTPLATE = REGISTRY.register("demon_assault_armor_chestplate", DemonAssaultArmorItem.Chestplate::new);
	public static final DeferredItem<Item> DEMON_ASSAULT_ARMOR_LEGGINGS = REGISTRY.register("demon_assault_armor_leggings", DemonAssaultArmorItem.Leggings::new);
	public static final DeferredItem<Item> ZELDRIS_SWORD = REGISTRY.register("zeldris_sword", ZeldrisSwordItem::new);
	public static final DeferredItem<Item> SMALL_KOVCHEG_SPAWN_EGG = REGISTRY.register("small_kovcheg_spawn_egg", () -> new DeferredSpawnEggItem(SinsModEntities.SMALL_KOVCHEG, -1, -1, new Item.Properties()));
	public static final DeferredItem<Item> SACRED_BARRIER_DOME_SPAWN_EGG = REGISTRY.register("sacred_barrier_dome_spawn_egg", () -> new DeferredSpawnEggItem(SinsModEntities.SACRED_BARRIER_DOME, -1, -1, new Item.Properties()));
	// Start of user code block custom items
	// End of user code block custom items
}