package net.mcreator.sins.init;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;

import net.mcreator.sins.SinsMod;
import net.mcreator.sins.block.FountainChaliceBlock;
import net.mcreator.sins.block.FountainPinkLiquidBlock;
import net.mcreator.sins.item.FairyForestSeedItem;
import net.mcreator.sins.item.FountainChaliceSourceItem;

public class SinsModFairyForestContent {
	public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(SinsMod.MODID);
	public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(SinsMod.MODID);

	public static final DeferredBlock<Block> FOUNTAIN_CHALICE = BLOCKS.register("fountain_chalice",
			() -> new FountainChaliceBlock(BlockBehaviour.Properties.of()
					.mapColor(MapColor.QUARTZ)
					.strength(3.0f, 6.0f)
					.sound(SoundType.GLASS)
					.noOcclusion()));

	public static final DeferredBlock<Block> FOUNTAIN_PINK_LIQUID = BLOCKS.register("fountain_pink_liquid",
			() -> new FountainPinkLiquidBlock(BlockBehaviour.Properties.of()
					.mapColor(MapColor.COLOR_PINK)
					.strength(100.0f, 1200.0f)
					.sound(SoundType.GLASS)
					.noCollission()
					.noOcclusion()));

	public static final DeferredItem<Item> FAIRY_FOREST_SEED = ITEMS.register("fairy_forest_seed",
			() -> new FairyForestSeedItem(new Item.Properties().stacksTo(16)));

	// Оставляю старый registry id, но логически это теперь БОКАЛ С ИСТОЧНИКОМ
	public static final DeferredItem<Item> FOUNTAIN_SOURCE_ITEM = ITEMS.register("fountain_source_item",
			() -> new FountainChaliceSourceItem(new Item.Properties().stacksTo(1)));

	public static void register(IEventBus bus) {
		BLOCKS.register(bus);
		ITEMS.register(bus);
	}
}