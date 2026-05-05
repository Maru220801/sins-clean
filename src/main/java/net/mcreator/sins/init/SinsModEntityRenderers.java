/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.sins.init;

import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.api.distmarker.Dist;

import net.minecraft.client.renderer.entity.ThrownItemRenderer;

import net.mcreator.sins.client.renderer.SunStrikeRenderer;
import net.mcreator.sins.client.renderer.SmallKovchegRenderer;
import net.mcreator.sins.client.renderer.SacredBarrierDomeRenderer;
import net.mcreator.sins.client.renderer.ChastiefolRenderer;
import net.mcreator.sins.client.renderer.BlueDemonFirstRenderer;

@EventBusSubscriber(Dist.CLIENT)
public class SinsModEntityRenderers {
	@SubscribeEvent
	public static void registerEntityRenderers(EntityRenderersEvent.RegisterRenderers event) {
		event.registerEntityRenderer(SinsModEntities.HARRIT_ARROW.get(), ThrownItemRenderer::new);
		event.registerEntityRenderer(SinsModEntities.SUN_STRIKE.get(), SunStrikeRenderer::new);
		event.registerEntityRenderer(SinsModEntities.CRUEL_SUN.get(), ThrownItemRenderer::new);
		event.registerEntityRenderer(SinsModEntities.SRUEL_SUN_DOWN.get(), ThrownItemRenderer::new);
		event.registerEntityRenderer(SinsModEntities.DARK_SPHERE.get(), ThrownItemRenderer::new);
		event.registerEntityRenderer(SinsModEntities.GRAYDEMONSK_2.get(), ThrownItemRenderer::new);
		event.registerEntityRenderer(SinsModEntities.CHASTIEFOL.get(), ChastiefolRenderer::new);
		event.registerEntityRenderer(SinsModEntities.BLUE_DEMON_FIRST.get(), BlueDemonFirstRenderer::new);
		event.registerEntityRenderer(SinsModEntities.LIGHT_SPEAR_PROJECTILE.get(), ThrownItemRenderer::new);
		event.registerEntityRenderer(SinsModEntities.HEAVENLY_JUDGMENT_PROJECTILE.get(), ThrownItemRenderer::new);
		event.registerEntityRenderer(SinsModEntities.SMALL_KOVCHEG.get(), SmallKovchegRenderer::new);
		event.registerEntityRenderer(SinsModEntities.SACRED_BARRIER_DOME.get(), SacredBarrierDomeRenderer::new);
		event.registerEntityRenderer(SinsModEntities.MASS_HOLY_SPEAR_PROJECTILE.get(), ThrownItemRenderer::new);
		event.registerEntityRenderer(SinsModEntities.STARFALL_PROJECTILE.get(), ThrownItemRenderer::new);
		event.registerEntityRenderer(SinsModEntities.MASS_HOLY_SPEARS.get(), ThrownItemRenderer::new);
	}
}