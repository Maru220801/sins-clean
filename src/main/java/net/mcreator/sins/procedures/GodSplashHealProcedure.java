package net.mcreator.sins.procedures;

import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;

import net.mcreator.sins.skills.SkillRegistry;
import net.mcreator.sins.skills.Skill;
import net.mcreator.sins.network.SinsModVariables;

import java.util.Comparator;

public class GodSplashHealProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
		if (entity == null)
			return;
		double raytrace_distance = 0;
		int level = 0;
		if (entity instanceof Player player) {
			Skill skill = SkillRegistry.getByStringId("god_splash_heal");
			if (skill != null) {
				level = skill.getLevel(player);
			}
		}
		entity.getPersistentData().putDouble("GodlessSplashHeal", level);
		{
			final Vec3 _center = new Vec3(x, y, z);
			for (Entity entityiterator : world.getEntitiesOfClass(Entity.class, new AABB(_center, _center).inflate((6 + entity.getPersistentData().getDouble("GodlessSplashHeal") * 3.5) / 2d), e -> true).stream()
					.sorted(Comparator.comparingDouble(_entcnd -> _entcnd.distanceToSqr(_center))).toList()) {
				if ((entity instanceof LivingEntity _teamEnt && _teamEnt.level().getScoreboard().getPlayersTeam(_teamEnt instanceof Player _pl ? _pl.getGameProfile().getName() : _teamEnt.getStringUUID()) != null
						? _teamEnt.level().getScoreboard().getPlayersTeam(_teamEnt instanceof Player _pl ? _pl.getGameProfile().getName() : _teamEnt.getStringUUID()).getName()
						: "")
						.equals(entityiterator instanceof LivingEntity _teamEnt && _teamEnt.level().getScoreboard().getPlayersTeam(_teamEnt instanceof Player _pl ? _pl.getGameProfile().getName() : _teamEnt.getStringUUID()) != null
								? _teamEnt.level().getScoreboard().getPlayersTeam(_teamEnt instanceof Player _pl ? _pl.getGameProfile().getName() : _teamEnt.getStringUUID()).getName()
								: "")
						&& !((entity instanceof LivingEntity _teamEnt && _teamEnt.level().getScoreboard().getPlayersTeam(_teamEnt instanceof Player _pl ? _pl.getGameProfile().getName() : _teamEnt.getStringUUID()) != null
								? _teamEnt.level().getScoreboard().getPlayersTeam(_teamEnt instanceof Player _pl ? _pl.getGameProfile().getName() : _teamEnt.getStringUUID()).getName()
								: "").equals(""))) {
					if (entityiterator instanceof LivingEntity _entity)
						_entity.setHealth(
								(float) ((entityiterator instanceof LivingEntity _livEnt ? _livEnt.getHealth() : -1) + entity.getPersistentData().getDouble("GodlessSplashHeal") * 5 + entity.getData(SinsModVariables.PLAYER_VARIABLES).MagicPower));
				}
				{
					com.lowdragmc.photon.command.EntityEffectCommand command = new com.lowdragmc.photon.command.EntityEffectCommand();
					command.setLocation(net.minecraft.resources.ResourceLocation.parse("photon:godlesshightheal"));
					command.setEntities(java.util.List.of(entity));
					command.setOffset(new net.minecraft.world.phys.Vec3(0, 0, 0));
					command.setRotation(new net.minecraft.world.phys.Vec3(0, 0, 0));
					command.setScale(new net.minecraft.world.phys.Vec3(1 + entity.getPersistentData().getDouble("GodlessSplashHeal"), 1 + entity.getPersistentData().getDouble("GodlessSplashHeal"),
							1 + entity.getPersistentData().getDouble("GodlessSplashHeal")));
					command.setDelay(0);
					command.setForcedDeath(false);
					command.setAllowMulti(false);
					command.setAutoRotate(com.lowdragmc.photon.client.fx.EntityEffectExecutor.AutoRotate.NONE);
					net.neoforged.neoforge.network.PacketDistributor.sendToAllPlayers(command);
				}
			}
		}
	}
}