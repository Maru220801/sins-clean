package net.mcreator.sins.procedures;

import net.mcreator.sins.party.PartyUtils;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;

public class PartyLeaveProcedure {
	public static void execute(Entity entity) {
		if (!(entity instanceof ServerPlayer player))
			return;
		PartyUtils.leaveParty(player);
	}
}