package net.mcreator.sins.procedures;

/* imports omitted */

import net.mcreator.sins.skills.Skill;
import net.mcreator.sins.skills.SkillRegistry;
import net.minecraft.world.entity.player.Player;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.player.PlayerEvent;
import org.jetbrains.annotations.Nullable;

@EventBusSubscriber
public class JoinCoreOneProcedure {
	@SubscribeEvent
	public static void onPlayerLoggedIn(PlayerEvent.PlayerLoggedInEvent event) {
		execute(event.getEntity());
	}

	public static void execute(Player player) {
		if (player == null) return;

		Skill core = SkillRegistry.getByStringId("god_core");
		if (core != null && core.getLevel(player) <= 0) {
			core.setLevel(player, 1);
		}
	}
}