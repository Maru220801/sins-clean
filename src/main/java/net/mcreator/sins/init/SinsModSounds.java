/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.sins.init;

import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredHolder;

import net.minecraft.sounds.SoundEvent;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.core.registries.Registries;

import net.mcreator.sins.SinsMod;

public class SinsModSounds {
	public static final DeferredRegister<SoundEvent> REGISTRY = DeferredRegister.create(Registries.SOUND_EVENT, SinsMod.MODID);
	public static final DeferredHolder<SoundEvent, SoundEvent> STAGEUP = REGISTRY.register("stageup", () -> SoundEvent.createVariableRangeEvent(ResourceLocation.fromNamespaceAndPath("sins", "stageup")));
	public static final DeferredHolder<SoundEvent, SoundEvent> SUNFORFINALFORM = REGISTRY.register("sunforfinalform", () -> SoundEvent.createVariableRangeEvent(ResourceLocation.fromNamespaceAndPath("sins", "sunforfinalform")));
	public static final DeferredHolder<SoundEvent, SoundEvent> DS5FLAME = REGISTRY.register("ds5flame", () -> SoundEvent.createVariableRangeEvent(ResourceLocation.fromNamespaceAndPath("sins", "ds5flame")));
	public static final DeferredHolder<SoundEvent, SoundEvent> DS5THROW1 = REGISTRY.register("ds5throw1", () -> SoundEvent.createVariableRangeEvent(ResourceLocation.fromNamespaceAndPath("sins", "ds5throw1")));
	public static final DeferredHolder<SoundEvent, SoundEvent> SERPSHIFT1 = REGISTRY.register("serpshift1", () -> SoundEvent.createVariableRangeEvent(ResourceLocation.fromNamespaceAndPath("sins", "serpshift1")));
	public static final DeferredHolder<SoundEvent, SoundEvent> DS1START = REGISTRY.register("ds1start", () -> SoundEvent.createVariableRangeEvent(ResourceLocation.fromNamespaceAndPath("sins", "ds1start")));
	public static final DeferredHolder<SoundEvent, SoundEvent> DS1FLY = REGISTRY.register("ds1fly", () -> SoundEvent.createVariableRangeEvent(ResourceLocation.fromNamespaceAndPath("sins", "ds1fly")));
	public static final DeferredHolder<SoundEvent, SoundEvent> DASH = REGISTRY.register("dash", () -> SoundEvent.createVariableRangeEvent(ResourceLocation.fromNamespaceAndPath("sins", "dash")));
	public static final DeferredHolder<SoundEvent, SoundEvent> DS2 = REGISTRY.register("ds2", () -> SoundEvent.createVariableRangeEvent(ResourceLocation.fromNamespaceAndPath("sins", "ds2")));
	public static final DeferredHolder<SoundEvent, SoundEvent> DS = REGISTRY.register("ds", () -> SoundEvent.createVariableRangeEvent(ResourceLocation.fromNamespaceAndPath("sins", "ds")));
}