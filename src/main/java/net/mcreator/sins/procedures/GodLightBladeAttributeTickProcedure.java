package net.mcreator.sins.procedures;

import net.mcreator.sins.SinsMod;
import net.mcreator.sins.init.SinsModMobEffects;
import net.mcreator.sins.network.SinsModVariables;
import net.mcreator.sins.skills.MagicScaling;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.tick.PlayerTickEvent;

@EventBusSubscriber
public class GodLightBladeAttributeTickProcedure {
	private static final ResourceLocation GOD_LIGHT_BLADE_DAMAGE_ID =
			ResourceLocation.fromNamespaceAndPath(SinsMod.MODID, "god_light_blade_damage_bonus");

	@SubscribeEvent
	public static void onPlayerTick(PlayerTickEvent.Post event) {
		execute(event.getEntity());
	}

	public static void execute(Entity entity) {
		if (!(entity instanceof LivingEntity living)) return;

		AttributeInstance attackDamage = living.getAttribute(Attributes.ATTACK_DAMAGE);
		if (attackDamage == null) return;

		boolean hasEffect = living.hasEffect(SinsModMobEffects.GODLIGHTBLADE);
		boolean emptyMain = living.getMainHandItem().isEmpty();
		boolean emptyOff = living.getOffhandItem().isEmpty();

		boolean shouldApply = hasEffect && emptyMain && emptyOff;

		AttributeModifier existing = attackDamage.getModifier(GOD_LIGHT_BLADE_DAMAGE_ID);

		if (!shouldApply) {
			if (existing != null) {
				attackDamage.removeModifier(GOD_LIGHT_BLADE_DAMAGE_ID);
			}
			return;
		}

		int amplifier = living.getEffect(SinsModMobEffects.GODLIGHTBLADE).getAmplifier();
		var vars = living.getData(SinsModVariables.PLAYER_VARIABLES);

		// Формула: baseBonus + MagicPower / 20
		// Base bonus зависит от amplifier: 2, 4, 6, 8, 10
		double baseBonus = switch (amplifier) {
			case 0 -> 2.0;
			case 1 -> 4.0;
			case 2 -> 6.0;
			case 3 -> 8.0;
			default -> 10.0;
		};

		// MagicPower scaling: /20 даёт значительный но не чрезмерный бонус
		// MP=100 -> +5, MP=200 -> +10, MP=500 -> +25
		double magicBonus = vars.MagicPower / 20.0;
		double totalBonus = baseBonus + magicBonus;

		if (existing != null) {
			attackDamage.removeModifier(GOD_LIGHT_BLADE_DAMAGE_ID);
		}

		attackDamage.addTransientModifier(
				new AttributeModifier(
						GOD_LIGHT_BLADE_DAMAGE_ID,
						totalBonus,
						AttributeModifier.Operation.ADD_VALUE
				)
		);
	}
}
