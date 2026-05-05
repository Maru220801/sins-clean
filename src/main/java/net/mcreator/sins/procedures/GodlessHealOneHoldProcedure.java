package net.mcreator.sins.procedures;

import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.CommandSource;

import net.mcreator.sins.skills.SkillRegistry;
import net.mcreator.sins.skills.Skill;
import net.mcreator.sins.network.SinsModVariables;

import java.util.Comparator;

public class GodlessHealOneHoldProcedure {
	public static void execute(LevelAccessor world, Entity entity) {
		if (entity == null)
			return;
		double raytrace_distance = 0;
		int level = 0;
		if (entity instanceof Player player) {
			Skill skill = SkillRegistry.getByStringId("godless_heal_1");
			if (skill != null) {
				level = skill.getLevel(player);
			}
		}
		entity.getPersistentData().putBoolean("Heal", true);
		entity.getPersistentData().putDouble("GodlessHealLevel", level);
		if (entity.isShiftKeyDown()) {
			raytrace_distance = 1;
			for (int index0 = 0; index0 < 1; index0++) {
				raytrace_distance = raytrace_distance + 2;
				{
					final Vec3 _center = new Vec3(
							(entity.level().clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(raytrace_distance)), ClipContext.Block.COLLIDER, ClipContext.Fluid.NONE, entity)).getBlockPos()
									.getX()),
							(entity.level().clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(raytrace_distance)), ClipContext.Block.COLLIDER, ClipContext.Fluid.NONE, entity)).getBlockPos()
									.getY()),
							(entity.level().clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(raytrace_distance)), ClipContext.Block.COLLIDER, ClipContext.Fluid.NONE, entity)).getBlockPos()
									.getZ()));
					for (Entity entityiterator : world.getEntitiesOfClass(Entity.class, new AABB(_center, _center).inflate(1 / 2d), e -> true).stream().sorted(Comparator.comparingDouble(_entcnd -> _entcnd.distanceToSqr(_center))).toList()) {
						if (!(entityiterator == entity) && entityiterator instanceof LivingEntity && !((entity.getVehicle()) == entityiterator) && !((entityiterator.getVehicle()) == entity)) {
							if (entity.getPersistentData().getDouble("GodlessHealLevel") == 1) {
								if (entityiterator instanceof LivingEntity _entity)
									_entity.setHealth((float) ((entityiterator instanceof LivingEntity _livEnt ? _livEnt.getHealth() : -1) + 0.075 + entity.getData(SinsModVariables.PLAYER_VARIABLES).MagicPower / 600));
							}
							if (entity.getPersistentData().getDouble("GodlessHealLevel") == 2) {
								if (entityiterator instanceof LivingEntity _entity)
									_entity.setHealth((float) ((entityiterator instanceof LivingEntity _livEnt ? _livEnt.getHealth() : -1) + 0.1 + entity.getData(SinsModVariables.PLAYER_VARIABLES).MagicPower / 600));
							}
							if (entity.getPersistentData().getDouble("GodlessHealLevel") == 3) {
								if (entityiterator instanceof LivingEntity _entity)
									_entity.setHealth((float) ((entityiterator instanceof LivingEntity _livEnt ? _livEnt.getHealth() : -1) + 0.2 + entity.getData(SinsModVariables.PLAYER_VARIABLES).MagicPower / 600));
							}
							if (entity.getPersistentData().getDouble("GodlessHealLevel") == 4) {
								if (entityiterator instanceof LivingEntity _entity)
									_entity.setHealth((float) ((entityiterator instanceof LivingEntity _livEnt ? _livEnt.getHealth() : -1) + 0.25 + entity.getData(SinsModVariables.PLAYER_VARIABLES).MagicPower / 600));
							}
							if (entity.getPersistentData().getDouble("GodlessHealLevel") == 5) {
								if (entityiterator instanceof LivingEntity _entity)
									_entity.setHealth((float) ((entityiterator instanceof LivingEntity _livEnt ? _livEnt.getHealth() : -1) + 0.3 + entity.getData(SinsModVariables.PLAYER_VARIABLES).MagicPower / 600));
							}
							{
								Entity _ent = entityiterator;
								if (!_ent.level().isClientSide() && _ent.getServer() != null) {
									_ent.getServer().getCommands().performPrefixedCommand(new CommandSourceStack(CommandSource.NULL, _ent.position(), _ent.getRotationVector(), _ent.level() instanceof ServerLevel ? (ServerLevel) _ent.level() : null,
											4, _ent.getName().getString(), _ent.getDisplayName(), _ent.level().getServer(), _ent), "/photon fx photon:godlessheal entity @s 0 0 0 0 0 0 0 false true");
								}
							}
							if (entity.getData(SinsModVariables.PLAYER_VARIABLES).Minmana - 2.5 >= 0) {
								{
									SinsModVariables.PlayerVariables _vars = entity.getData(SinsModVariables.PLAYER_VARIABLES);
									_vars.Minmana = entity.getData(SinsModVariables.PLAYER_VARIABLES).Minmana - 2.5;
									_vars.markSyncDirty();
								}
							} else {
								GodlessHealOneReleaseProcedure.execute(entity);
							}
						}
					}
				}
			}
		} else {
			if (entity.getPersistentData().getDouble("GodlessHealLevel") == 1) {
				if (entity instanceof LivingEntity _entity)
					_entity.setHealth((float) ((entity instanceof LivingEntity _livEnt ? _livEnt.getHealth() : -1) + 0.075 + entity.getData(SinsModVariables.PLAYER_VARIABLES).MagicPower / 600));
			}
			if (entity.getPersistentData().getDouble("GodlessHealLevel") == 2) {
				if (entity instanceof LivingEntity _entity)
					_entity.setHealth((float) ((entity instanceof LivingEntity _livEnt ? _livEnt.getHealth() : -1) + 0.1 + entity.getData(SinsModVariables.PLAYER_VARIABLES).MagicPower / 600));
			}
			if (entity.getPersistentData().getDouble("GodlessHealLevel") == 3) {
				if (entity instanceof LivingEntity _entity)
					_entity.setHealth((float) ((entity instanceof LivingEntity _livEnt ? _livEnt.getHealth() : -1) + 0.2 + entity.getData(SinsModVariables.PLAYER_VARIABLES).MagicPower / 600));
			}
			if (entity.getPersistentData().getDouble("GodlessHealLevel") == 4) {
				if (entity instanceof LivingEntity _entity)
					_entity.setHealth((float) ((entity instanceof LivingEntity _livEnt ? _livEnt.getHealth() : -1) + 0.25 + entity.getData(SinsModVariables.PLAYER_VARIABLES).MagicPower / 600));
			}
			if (entity.getPersistentData().getDouble("GodlessHealLevel") == 5) {
				if (entity instanceof LivingEntity _entity)
					_entity.setHealth((float) ((entity instanceof LivingEntity _livEnt ? _livEnt.getHealth() : -1) + 0.3 + entity.getData(SinsModVariables.PLAYER_VARIABLES).MagicPower / 600));
			}
			{
				Entity _ent = entity;
				if (!_ent.level().isClientSide() && _ent.getServer() != null) {
					_ent.getServer().getCommands().performPrefixedCommand(new CommandSourceStack(CommandSource.NULL, _ent.position(), _ent.getRotationVector(), _ent.level() instanceof ServerLevel ? (ServerLevel) _ent.level() : null, 4,
							_ent.getName().getString(), _ent.getDisplayName(), _ent.level().getServer(), _ent), "/photon fx photon:godlessheal entity @s 0 0 0 0 0 0 0 false true");
				}
			}
			if (entity.getData(SinsModVariables.PLAYER_VARIABLES).Minmana - 2.5 >= 0) {
				{
					SinsModVariables.PlayerVariables _vars = entity.getData(SinsModVariables.PLAYER_VARIABLES);
					_vars.Minmana = entity.getData(SinsModVariables.PLAYER_VARIABLES).Minmana - 2.5;
					_vars.markSyncDirty();
				}
			} else {
				GodlessHealOneReleaseProcedure.execute(entity);
			}
		}
	}
}