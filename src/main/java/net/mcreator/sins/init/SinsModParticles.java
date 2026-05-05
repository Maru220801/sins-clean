/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.sins.init;

import net.neoforged.neoforge.client.event.RegisterParticleProvidersEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.api.distmarker.Dist;

import net.mcreator.sins.client.particle.*;

@EventBusSubscriber(Dist.CLIENT)
public class SinsModParticles {
	@SubscribeEvent
	public static void registerParticles(RegisterParticleProvidersEvent event) {
		event.registerSpriteSet(SinsModParticleTypes.PARTIC_HARRIT.get(), ParticHarritParticle::provider);
		event.registerSpriteSet(SinsModParticleTypes.DEMON_PAR.get(), DemonParParticle::provider);
		event.registerSpriteSet(SinsModParticleTypes.FIRE_SUN.get(), FireSunParticle::provider);
		event.registerSpriteSet(SinsModParticleTypes.MANA.get(), ManaParticle::provider);
		event.registerSpriteSet(SinsModParticleTypes.EARTH.get(), EarthParticle::provider);
		event.registerSpriteSet(SinsModParticleTypes.LEVEL_PAR.get(), LevelParParticle::provider);
		event.registerSpriteSet(SinsModParticleTypes.GODLESS_PAR.get(), GodlessParParticle::provider);
		event.registerSpriteSet(SinsModParticleTypes.LEVEL_5_PAR.get(), Level5ParParticle::provider);
		event.registerSpriteSet(SinsModParticleTypes.DEMON_PAR_SKILL.get(), DemonParSkillParticle::provider);
	}
}