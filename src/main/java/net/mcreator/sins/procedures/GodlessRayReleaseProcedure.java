package net.mcreator.sins.procedures;

import com.lowdragmc.photon.command.RemoveEntityEffectCommand;
import net.mcreator.sins.skills.Skill;
import net.mcreator.sins.skills.SkillHoldManager;
import net.mcreator.sins.skills.SkillRegistry;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.neoforged.neoforge.network.PacketDistributor;

import java.util.List;

public class GodlessRayReleaseProcedure {
	public static void execute(Entity entity) {
		if (entity == null)
			return;

		entity.getPersistentData().putBoolean("GodlessRayActive", false);
		entity.getPersistentData().putBoolean("GodlessRayJustReleased", true);
		entity.getPersistentData().putDouble("GodlessRayHeldTicks", 0);
		entity.getPersistentData().putDouble("GodlessRayDamageTick", 0);
		entity.getPersistentData().putDouble("GodlessRayManaTick", 0);
		entity.getPersistentData().putDouble("GodlessRayLevel", 0);

		SkillHoldManager.stopHold(entity);

		RemoveEntityEffectCommand command = new RemoveEntityEffectCommand();
		command.setEntities(List.of(entity));
		command.setForce(true);
		command.setLocation(ResourceLocation.parse("photon:godless_ray"));
		PacketDistributor.sendToAllPlayers(command);

		if (entity instanceof Player player) {
			Skill skill = SkillRegistry.getByStringId("godless_ray");
			if (skill != null) {
				skill.setCooldown(player, 200);
			}
		}
	}
}