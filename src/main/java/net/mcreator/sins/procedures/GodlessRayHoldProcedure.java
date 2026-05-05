package net.mcreator.sins.procedures;

import com.lowdragmc.photon.client.fx.EntityEffectExecutor;
import com.lowdragmc.photon.command.EntityEffectCommand;
import com.lowdragmc.photon.command.RemoveEntityEffectCommand;
import net.mcreator.sins.network.SinsModVariables;
import net.mcreator.sins.skills.Skill;
import net.mcreator.sins.skills.SkillHoldManager;
import net.mcreator.sins.skills.SkillRegistry;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.network.PacketDistributor;

import java.util.List;

public class GodlessRayHoldProcedure {
	public static void execute(LevelAccessor world, Entity entity) {
		if (world == null || entity == null)
			return;
		if (!(entity instanceof Player player))
			return;

		if (entity.getPersistentData().getBoolean("GodlessRayJustReleased")) {
			entity.getPersistentData().putBoolean("GodlessRayJustReleased", false);
			return;
		}

		Skill skill = SkillRegistry.getByStringId("godless_ray");
		if (skill == null)
			return;

		int level = skill.getLevel(player);
		entity.getPersistentData().putDouble("GodlessRayLevel", level);

		double maxHoldTicks = 30 + (level * 27);

		if (!entity.getPersistentData().getBoolean("GodlessRayActive")) {
			entity.getPersistentData().putBoolean("GodlessRayActive", true);
			SkillHoldManager.startHold(entity, skill, (int) maxHoldTicks);

			RemoveEntityEffectCommand removeCommand = new RemoveEntityEffectCommand();
			removeCommand.setEntities(List.of(entity));
			removeCommand.setForce(true);
			removeCommand.setLocation(ResourceLocation.parse("photon:godless_ray"));
			PacketDistributor.sendToAllPlayers(removeCommand);
		}

		SkillHoldManager.tickHold(entity);

		double heldTicks = entity.getPersistentData().getDouble("GodlessRayHeldTicks") + 1;
		entity.getPersistentData().putDouble("GodlessRayHeldTicks", heldTicks);

		if (heldTicks >= maxHoldTicks) {
			stopRay(entity);
			return;
		}

		var vars = entity.getData(SinsModVariables.PLAYER_VARIABLES);

		double manaTick = entity.getPersistentData().getDouble("GodlessRayManaTick") + 1;
		entity.getPersistentData().putDouble("GodlessRayManaTick", manaTick);

		if (manaTick >= 20) {
			entity.getPersistentData().putDouble("GodlessRayManaTick", 0);

			if (vars.Minmana < 20) {
				stopRay(entity);
				return;
			}

			vars.Minmana = Math.max(0, vars.Minmana - 20);
			vars.markSyncDirty();
		}

		double maxRange = 30.0;
		Vec3 eyePos = entity.getEyePosition();
		Vec3 look = entity.getLookAngle().normalize();
		Vec3 endPos = eyePos.add(look.scale(maxRange));

		double finalDistance = maxRange;

		if (world instanceof net.minecraft.world.level.Level levelWorld) {
			HitResult blockHit = levelWorld.clip(new ClipContext(eyePos, endPos, ClipContext.Block.COLLIDER, ClipContext.Fluid.NONE, entity));
			if (blockHit.getType() != HitResult.Type.MISS) {
				finalDistance = eyePos.distanceTo(blockHit.getLocation());
			}
		}

		{
			EntityEffectCommand command = new EntityEffectCommand();
			command.setLocation(ResourceLocation.parse("photon:godless_ray"));
			command.setEntities(List.of(entity));
			command.setOffset(new Vec3(0, 0, 0));
			command.setRotation(new Vec3(0, 0, 0));
			command.setScale(new Vec3(1, 1, 1));
			command.setDelay(0);
			command.setForcedDeath(false);
			command.setAllowMulti(false);
			command.setAutoRotate(EntityEffectExecutor.AutoRotate.LOOK);
			PacketDistributor.sendToAllPlayers(command);
		}

		double damageTick = entity.getPersistentData().getDouble("GodlessRayDamageTick") + 1;
		entity.getPersistentData().putDouble("GodlessRayDamageTick", damageTick);

		if (damageTick < 3)
			return;

		entity.getPersistentData().putDouble("GodlessRayDamageTick", 0);

		double hitRadius = 1.2D;
		Vec3 beamEnd = eyePos.add(look.scale(finalDistance));
		AABB beamBox = new AABB(eyePos, beamEnd).inflate(hitRadius);

		List<Entity> hitEntities = world.getEntitiesOfClass(Entity.class, beamBox, target ->
				target instanceof LivingEntity
						&& target.isPickable()
						&& target != entity
		).stream().filter(target -> {
			Vec3 targetCenter = target.getBoundingBox().getCenter();
			Vec3 closestPoint = closestPointOnSegment(eyePos, beamEnd, targetCenter);
			return target.getBoundingBox().inflate(0.35).contains(closestPoint);
		}).toList();

		float damage = (float) (0.8 + level * 0.5 + vars.MagicPower * 0.2);
		float healAmount = 0.02f * level;

		for (Entity target : hitEntities) {
			if (!(target instanceof LivingEntity livingTarget))
				continue;

			if (isSameParty(entity, target)) {
				livingTarget.setHealth(Math.min(livingTarget.getMaxHealth(), livingTarget.getHealth() + healAmount));
			} else {
				livingTarget.invulnerableTime = 0;
				livingTarget.hurtTime = 0;
				livingTarget.hurtDuration = 0;
				livingTarget.hurt(new DamageSource(
						player.level().registryAccess().lookupOrThrow(Registries.DAMAGE_TYPE).getOrThrow(DamageTypes.MAGIC),
						entity
				), damage);
			}

			EntityEffectCommand hitCommand = new EntityEffectCommand();
			hitCommand.setLocation(ResourceLocation.parse("photon:godless_ray_damage"));
			hitCommand.setEntities(List.of(target));
			hitCommand.setOffset(new Vec3(0, 0, 0));
			hitCommand.setRotation(new Vec3(0, 0, 0));
			hitCommand.setScale(new Vec3(1, 1, 1));
			hitCommand.setDelay(0);
			hitCommand.setForcedDeath(false);
			hitCommand.setAllowMulti(false);
			hitCommand.setAutoRotate(EntityEffectExecutor.AutoRotate.NONE);
			PacketDistributor.sendToAllPlayers(hitCommand);
		}
	}

	private static void stopRay(Entity entity) {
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

	private static Vec3 closestPointOnSegment(Vec3 start, Vec3 end, Vec3 point) {
		Vec3 segment = end.subtract(start);
		double lengthSqr = segment.lengthSqr();
		if (lengthSqr == 0) return start;

		double t = point.subtract(start).dot(segment) / lengthSqr;
		t = Math.max(0.0, Math.min(1.0, t));
		return start.add(segment.scale(t));
	}

	private static boolean isSameParty(Entity a, Entity b) {
		String teamA = a.level().getScoreboard().getPlayersTeam(a instanceof Player _pl ? _pl.getGameProfile().getName() : a.getStringUUID()) != null
				? a.level().getScoreboard().getPlayersTeam(a instanceof Player _pl ? _pl.getGameProfile().getName() : a.getStringUUID()).getName()
				: "";
		String teamB = b.level().getScoreboard().getPlayersTeam(b instanceof Player _pl ? _pl.getGameProfile().getName() : b.getStringUUID()) != null
				? b.level().getScoreboard().getPlayersTeam(b instanceof Player _pl ? _pl.getGameProfile().getName() : b.getStringUUID()).getName()
				: "";
		return !teamA.isEmpty() && teamA.equals(teamB);
	}
}