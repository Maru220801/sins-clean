package net.mcreator.sins.procedures;

import net.mcreator.sins.SinsMod;
import net.mcreator.sins.entity.StarfallProjectileEntity;
import net.mcreator.sins.init.SinsModEntities;
import net.mcreator.sins.skills.Skill;
import net.mcreator.sins.skills.SkillRegistry;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.phys.Vec3;

import net.neoforged.neoforge.network.PacketDistributor;

import java.util.List;

public class StarfallProcedure {
	public static void execute(LevelAccessor world, Entity entity) {
		if (entity == null || entity.level().isClientSide())
			return;

		int level = getSkillLevel(entity, "starfall");
		Vec3 eye = entity.getEyePosition(1.0F);
		Vec3 look = entity.getLookAngle().normalize();
		Vec3 center = eye.add(look.scale(30));

		for (int i = 0; i < 30; i++) {
			final int delay = i * 2;
			final double angle = i * 0.6;
			final double sx = center.x + Math.cos(angle) * 2.5;
			final double sz = center.z + Math.sin(angle) * 2.5;
			final double sy = center.y + 18 + (i % 4) * 2;

			SinsMod.queueServerWork(delay, () -> {
				if (!(world instanceof ServerLevel serverLevel))
					return;
				if (entity == null || !entity.isAlive())
					return;

				StarfallProjectileEntity projectile = new StarfallProjectileEntity(SinsModEntities.STARFALL_PROJECTILE.get(), serverLevel);
				projectile.setPos(sx, sy, sz);
				projectile.setOwner(entity);
				projectile.getPersistentData().putInt("SkillLevel", level);
				projectile.setDeltaMovement(0, -1.1, 0);

				serverLevel.addFreshEntity(projectile);
				sendEntityPhoton(projectile, "photon:starfall_fall", 0, 0, 0, 0.45 + level * 0.02);
			});
		}
	}

	private static int getSkillLevel(Entity entity, String skillId) {
		if (entity instanceof Player player) {
			Skill skill = SkillRegistry.getByStringId(skillId);
			if (skill != null)
				return skill.getLevel(player);
		}
		return 1;
	}

	private static void sendEntityPhoton(Entity anchor, String effectId, double offX, double offY, double offZ, double scale) {
		try {
			com.lowdragmc.photon.command.EntityEffectCommand command = new com.lowdragmc.photon.command.EntityEffectCommand();
			command.setLocation(ResourceLocation.parse(effectId));
			command.setEntities(List.of(anchor));
			command.setOffset(new Vec3(offX, offY, offZ));
			command.setRotation(Vec3.ZERO);
			command.setScale(new Vec3(scale, scale, scale));
			command.setDelay(0);
			command.setForcedDeath(false);
			command.setAllowMulti(true);
			command.setAutoRotate(com.lowdragmc.photon.client.fx.EntityEffectExecutor.AutoRotate.NONE);
			PacketDistributor.sendToAllPlayers(command);
		} catch (Exception ignored) {
		}
	}
}