package net.mcreator.sins.procedures;

import net.mcreator.sins.network.SinsModVariables;
import net.mcreator.sins.skills.Skill;
import net.minecraft.world.entity.player.Player;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.tick.PlayerTickEvent;

@EventBusSubscriber
public class SkillCooldownTickProcedure {

	@SubscribeEvent
	public static void onPlayerTick(PlayerTickEvent.Post event) {
		execute(event.getEntity());
	}

	public static void execute(Player player) {
		if (player == null) return;
		if (player.level().isClientSide()) return;

		var vars = player.getData(SinsModVariables.PLAYER_VARIABLES);
		Skill.SkillCooldownData.tickAllCooldowns(vars);
		vars.markSyncDirty();
	}
}