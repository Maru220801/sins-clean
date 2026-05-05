package net.mcreator.sins.party;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.living.LivingIncomingDamageEvent;

@EventBusSubscriber
public class PartyFriendlyFireHandler {
	@SubscribeEvent
	public static void onLivingIncomingDamage(LivingIncomingDamageEvent event) {
		LivingEntity target = event.getEntity();
		Entity attacker = event.getSource().getEntity();

		if (target == null || attacker == null)
			return;

		if (PartyUtils.isSameParty(attacker, target)) {
			event.setCanceled(true);
		}
	}
}