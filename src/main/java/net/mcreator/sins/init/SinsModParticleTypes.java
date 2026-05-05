/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.sins.init;

import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredHolder;

import net.minecraft.core.registries.Registries;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.core.particles.ParticleType;

import net.mcreator.sins.SinsMod;

public class SinsModParticleTypes {
	public static final DeferredRegister<ParticleType<?>> REGISTRY = DeferredRegister.create(Registries.PARTICLE_TYPE, SinsMod.MODID);
	public static final DeferredHolder<ParticleType<?>, SimpleParticleType> PARTIC_HARRIT = REGISTRY.register("partic_harrit", () -> new SimpleParticleType(true));
	public static final DeferredHolder<ParticleType<?>, SimpleParticleType> DEMON_PAR = REGISTRY.register("demon_par", () -> new SimpleParticleType(false));
	public static final DeferredHolder<ParticleType<?>, SimpleParticleType> FIRE_SUN = REGISTRY.register("fire_sun", () -> new SimpleParticleType(false));
	public static final DeferredHolder<ParticleType<?>, SimpleParticleType> MANA = REGISTRY.register("mana", () -> new SimpleParticleType(false));
	public static final DeferredHolder<ParticleType<?>, SimpleParticleType> EARTH = REGISTRY.register("earth", () -> new SimpleParticleType(false));
	public static final DeferredHolder<ParticleType<?>, SimpleParticleType> LEVEL_PAR = REGISTRY.register("level_par", () -> new SimpleParticleType(false));
	public static final DeferredHolder<ParticleType<?>, SimpleParticleType> GODLESS_PAR = REGISTRY.register("godless_par", () -> new SimpleParticleType(true));
	public static final DeferredHolder<ParticleType<?>, SimpleParticleType> LEVEL_5_PAR = REGISTRY.register("level_5_par", () -> new SimpleParticleType(false));
	public static final DeferredHolder<ParticleType<?>, SimpleParticleType> DEMON_PAR_SKILL = REGISTRY.register("demon_par_skill", () -> new SimpleParticleType(false));
}