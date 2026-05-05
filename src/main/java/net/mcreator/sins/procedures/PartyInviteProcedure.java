package net.mcreator.sins.procedures;

import net.mcreator.sins.party.PartyUtils;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;

public class PartyInviteProcedure {
	public static void execute(Entity entity, Entity target) {
		if (!(entity instanceof ServerPlayer leader))
			return;
		if (!(target instanceof ServerPlayer invited))
			return;
		PartyUtils.invite(leader, invited);
	}
}