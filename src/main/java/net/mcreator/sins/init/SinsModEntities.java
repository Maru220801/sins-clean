/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.sins.init;

import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.event.entity.RegisterSpawnPlacementsEvent;
import net.neoforged.neoforge.event.entity.EntityAttributeCreationEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;

import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Entity;
import net.minecraft.core.registries.Registries;

import net.mcreator.sins.entity.*;
import net.mcreator.sins.SinsMod;

@EventBusSubscriber(bus = EventBusSubscriber.Bus.MOD)
public class SinsModEntities {
	public static final DeferredRegister<EntityType<?>> REGISTRY = DeferredRegister.create(Registries.ENTITY_TYPE, SinsMod.MODID);
	public static final DeferredHolder<EntityType<?>, EntityType<HarritArrowEntity>> HARRIT_ARROW = register("harrit_arrow",
			EntityType.Builder.<HarritArrowEntity>of(HarritArrowEntity::new, MobCategory.MISC).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(1).sized(0.5f, 0.5f));
	public static final DeferredHolder<EntityType<?>, EntityType<SunStrikeEntity>> SUN_STRIKE = register("sun_strike",
			EntityType.Builder.<SunStrikeEntity>of(SunStrikeEntity::new, MobCategory.MISC).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(1).sized(0.5f, 0.5f));
	public static final DeferredHolder<EntityType<?>, EntityType<CruelSunEntity>> CRUEL_SUN = register("cruel_sun",
			EntityType.Builder.<CruelSunEntity>of(CruelSunEntity::new, MobCategory.MISC).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(1).sized(0.5f, 0.5f));
	public static final DeferredHolder<EntityType<?>, EntityType<SruelSunDownEntity>> SRUEL_SUN_DOWN = register("sruel_sun_down",
			EntityType.Builder.<SruelSunDownEntity>of(SruelSunDownEntity::new, MobCategory.MISC).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(1).sized(0.5f, 0.5f));
	public static final DeferredHolder<EntityType<?>, EntityType<DarkSphereEntity>> DARK_SPHERE = register("dark_sphere",
			EntityType.Builder.<DarkSphereEntity>of(DarkSphereEntity::new, MobCategory.MISC).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(1).sized(0.5f, 0.5f));
	public static final DeferredHolder<EntityType<?>, EntityType<Graydemonsk2Entity>> GRAYDEMONSK_2 = register("graydemonsk_2",
			EntityType.Builder.<Graydemonsk2Entity>of(Graydemonsk2Entity::new, MobCategory.MISC).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(1).sized(0.5f, 0.5f));
	public static final DeferredHolder<EntityType<?>, EntityType<ChastiefolEntity>> CHASTIEFOL = register("chastiefol",
			EntityType.Builder.<ChastiefolEntity>of(ChastiefolEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.sized(1f, 1f));
	public static final DeferredHolder<EntityType<?>, EntityType<BlueDemonFirstEntity>> BLUE_DEMON_FIRST = register("blue_demon_first",
			EntityType.Builder.<BlueDemonFirstEntity>of(BlueDemonFirstEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(8).setUpdateInterval(3).fireImmune().sized(1f, 3f));
	public static final DeferredHolder<EntityType<?>, EntityType<LightSpearProjectileEntity>> LIGHT_SPEAR_PROJECTILE = register("light_spear_projectile",
			EntityType.Builder.<LightSpearProjectileEntity>of(LightSpearProjectileEntity::new, MobCategory.MISC).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(1).sized(0.5f, 0.5f));
	public static final DeferredHolder<EntityType<?>, EntityType<HeavenlyJudgmentProjectileEntity>> HEAVENLY_JUDGMENT_PROJECTILE = register("heavenly_judgment_projectile",
			EntityType.Builder.<HeavenlyJudgmentProjectileEntity>of(HeavenlyJudgmentProjectileEntity::new, MobCategory.MISC).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(1).sized(0.5f, 0.5f));
	public static final DeferredHolder<EntityType<?>, EntityType<SmallKovchegEntity>> SMALL_KOVCHEG = register("small_kovcheg",
			EntityType.Builder.<SmallKovchegEntity>of(SmallKovchegEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<SacredBarrierDomeEntity>> SACRED_BARRIER_DOME = register("sacred_barrier_dome",
			EntityType.Builder.<SacredBarrierDomeEntity>of(SacredBarrierDomeEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<MassHolySpearProjectileEntity>> MASS_HOLY_SPEAR_PROJECTILE = register("mass_holy_spear_projectile",
			EntityType.Builder.<MassHolySpearProjectileEntity>of(MassHolySpearProjectileEntity::new, MobCategory.MISC).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(1).sized(0.5f, 0.5f));
	public static final DeferredHolder<EntityType<?>, EntityType<StarfallProjectileEntity>> STARFALL_PROJECTILE = register("starfall_projectile",
			EntityType.Builder.<StarfallProjectileEntity>of(StarfallProjectileEntity::new, MobCategory.MISC).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(1).sized(0.5f, 0.5f));
	public static final DeferredHolder<EntityType<?>, EntityType<MassHolySpearsEntity>> MASS_HOLY_SPEARS = register("mass_holy_spears",
			EntityType.Builder.<MassHolySpearsEntity>of(MassHolySpearsEntity::new, MobCategory.MISC).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(1).sized(0.5f, 0.5f));

	// Start of user code block custom entities
	// End of user code block custom entities
	private static <T extends Entity> DeferredHolder<EntityType<?>, EntityType<T>> register(String registryname, EntityType.Builder<T> entityTypeBuilder) {
		return REGISTRY.register(registryname, () -> (EntityType<T>) entityTypeBuilder.build(registryname));
	}

	@SubscribeEvent
	public static void init(RegisterSpawnPlacementsEvent event) {
		ChastiefolEntity.init(event);
		BlueDemonFirstEntity.init(event);
		SmallKovchegEntity.init(event);
		SacredBarrierDomeEntity.init(event);
	}

	@SubscribeEvent
	public static void registerAttributes(EntityAttributeCreationEvent event) {
		event.put(CHASTIEFOL.get(), ChastiefolEntity.createAttributes().build());
		event.put(BLUE_DEMON_FIRST.get(), BlueDemonFirstEntity.createAttributes().build());
		event.put(SMALL_KOVCHEG.get(), SmallKovchegEntity.createAttributes().build());
		event.put(SACRED_BARRIER_DOME.get(), SacredBarrierDomeEntity.createAttributes().build());
	}
}