package net.mcreator.sins.procedures;

import net.mcreator.sins.party.PartyUtils;
import net.minecraft.world.entity.Entity;

public class IsSamePartyProcedure {
	public static boolean execute(Entity entity, Entity target) {
		return PartyUtils.isSameParty(entity, target);
	}
}