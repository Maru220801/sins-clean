/*
 *	MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.sins.init;

import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.event.entity.living.MobEffectEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.core.registries.Registries;

import net.mcreator.sins.procedures.VisEfMedPriIstiechieniiEffiektaProcedure;
import net.mcreator.sins.procedures.GiantMetalEfPriIstiechieniiEffiektaProcedure;
import net.mcreator.sins.procedures.DvijeniePriIstiechieniiEffiektaProcedure;
import net.mcreator.sins.procedures.DemonMark1PriIstiechieniiEffiektaProcedure;
import net.mcreator.sins.potion.*;
import net.mcreator.sins.SinsMod;

@EventBusSubscriber
public class SinsModMobEffects {
	public static final DeferredRegister<MobEffect> REGISTRY = DeferredRegister.create(Registries.MOB_EFFECT, SinsMod.MODID);
	public static final DeferredHolder<MobEffect, MobEffect> SUN_EFFECT = REGISTRY.register("sun_effect", () -> new SunEffectMobEffect());
	public static final DeferredHolder<MobEffect, MobEffect> EFFECT_FORM_DOWN = REGISTRY.register("effect_form_down", () -> new EffectFormDownMobEffect());
	public static final DeferredHolder<MobEffect, MobEffect> SUN_RITTA = REGISTRY.register("sun_ritta", () -> new SunRittaMobEffect());
	public static final DeferredHolder<MobEffect, MobEffect> SIZE_BLESSING = REGISTRY.register("size_blessing", () -> new SizeBlessingMobEffect());
	public static final DeferredHolder<MobEffect, MobEffect> SIZE_BLESSING_1 = REGISTRY.register("size_blessing_1", () -> new SizeBlessing1MobEffect());
	public static final DeferredHolder<MobEffect, MobEffect> SIZE_BLESSING_2 = REGISTRY.register("size_blessing_2", () -> new SizeBlessing2MobEffect());
	public static final DeferredHolder<MobEffect, MobEffect> SIZE_BLESSING_3 = REGISTRY.register("size_blessing_3", () -> new SizeBlessing3MobEffect());
	public static final DeferredHolder<MobEffect, MobEffect> SIZE_BLESSING_4 = REGISTRY.register("size_blessing_4", () -> new SizeBlessing4MobEffect());
	public static final DeferredHolder<MobEffect, MobEffect> SIZE_BLESSING_5 = REGISTRY.register("size_blessing_5", () -> new SizeBlessing5MobEffect());
	public static final DeferredHolder<MobEffect, MobEffect> SIZE_BLESSING_6 = REGISTRY.register("size_blessing_6", () -> new SizeBlessing6MobEffect());
	public static final DeferredHolder<MobEffect, MobEffect> SIZE_BLESSING_7 = REGISTRY.register("size_blessing_7", () -> new SizeBlessing7MobEffect());
	public static final DeferredHolder<MobEffect, MobEffect> SUNDEACT = REGISTRY.register("sundeact", () -> new SundeactMobEffect());
	public static final DeferredHolder<MobEffect, MobEffect> COMBAT_EF = REGISTRY.register("combat_ef", () -> new CombatEFMobEffect());
	public static final DeferredHolder<MobEffect, MobEffect> EFMANA = REGISTRY.register("efmana", () -> new EfmanaMobEffect());
	public static final DeferredHolder<MobEffect, MobEffect> SUN_POWER_5 = REGISTRY.register("sun_power_5", () -> new SunPower5MobEffect());
	public static final DeferredHolder<MobEffect, MobEffect> GIANT_EF = REGISTRY.register("giant_ef", () -> new GiantEfMobEffect());
	public static final DeferredHolder<MobEffect, MobEffect> CHECK_SUN_HIT = REGISTRY.register("check_sun_hit", () -> new CheckSunHitMobEffect());
	public static final DeferredHolder<MobEffect, MobEffect> EF_SUN_CHECK_HIT = REGISTRY.register("ef_sun_check_hit", () -> new EfSunCheckHitMobEffect());
	public static final DeferredHolder<MobEffect, MobEffect> SUN_STRIKE_HIT_PER_TICK = REGISTRY.register("sun_strike_hit_per_tick", () -> new SunStrikeHitPerTickMobEffect());
	public static final DeferredHolder<MobEffect, MobEffect> SUNSPLASH = REGISTRY.register("sunsplash", () -> new SunsplashMobEffect());
	public static final DeferredHolder<MobEffect, MobEffect> RITTA_BARRAGE = REGISTRY.register("ritta_barrage", () -> new RittaBarrageMobEffect());
	public static final DeferredHolder<MobEffect, MobEffect> DVIJENIE = REGISTRY.register("dvijenie", () -> new DvijenieMobEffect());
	public static final DeferredHolder<MobEffect, MobEffect> SUN_DOWN_SHOOT = REGISTRY.register("sun_down_shoot", () -> new SunDownShootMobEffect());
	public static final DeferredHolder<MobEffect, MobEffect> VISUAL_DAMAGE = REGISTRY.register("visual_damage", () -> new VisualDamageMobEffect());
	public static final DeferredHolder<MobEffect, MobEffect> ED_MEDITATION = REGISTRY.register("ed_meditation", () -> new EdMeditationMobEffect());
	public static final DeferredHolder<MobEffect, MobEffect> VIS_EF_MED = REGISTRY.register("vis_ef_med", () -> new VisEfMedMobEffect());
	public static final DeferredHolder<MobEffect, MobEffect> DEMON_MARK_1 = REGISTRY.register("demon_mark_1", () -> new DemonMark1MobEffect());
	public static final DeferredHolder<MobEffect, MobEffect> DASHTRAIL = REGISTRY.register("dashtrail", () -> new DashtrailMobEffect());
	public static final DeferredHolder<MobEffect, MobEffect> SWORDBLACKFLAME = REGISTRY.register("swordblackflame", () -> new SwordblackflameMobEffect());
	public static final DeferredHolder<MobEffect, MobEffect> FLIGHT_TRAIL = REGISTRY.register("flight_trail", () -> new FLIGHTTRAILMobEffect());
	public static final DeferredHolder<MobEffect, MobEffect> GODLIGHTBLADE = REGISTRY.register("godlightblade", () -> new GodlightbladeMobEffect());

	@SubscribeEvent
	public static void onEffectRemoved(MobEffectEvent.Remove event) {
		MobEffectInstance effectInstance = event.getEffectInstance();
		if (effectInstance != null) {
			expireEffects(event.getEntity(), effectInstance);
		}
	}

	@SubscribeEvent
	public static void onEffectExpired(MobEffectEvent.Expired event) {
		MobEffectInstance effectInstance = event.getEffectInstance();
		if (effectInstance != null) {
			expireEffects(event.getEntity(), effectInstance);
		}
	}

	private static void expireEffects(Entity entity, MobEffectInstance effectInstance) {
		if (effectInstance.getEffect().is(GIANT_EF)) {
			GiantMetalEfPriIstiechieniiEffiektaProcedure.execute();
		} else if (effectInstance.getEffect().is(DVIJENIE)) {
			DvijeniePriIstiechieniiEffiektaProcedure.execute(entity);
		} else if (effectInstance.getEffect().is(VIS_EF_MED)) {
			VisEfMedPriIstiechieniiEffiektaProcedure.execute(entity);
		} else if (effectInstance.getEffect().is(DEMON_MARK_1)) {
			DemonMark1PriIstiechieniiEffiektaProcedure.execute(entity);
		}
	}
}