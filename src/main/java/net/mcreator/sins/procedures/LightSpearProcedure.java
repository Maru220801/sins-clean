package net.mcreator.sins.procedures;

import com.lowdragmc.photon.client.fx.EntityEffectExecutor;
import com.lowdragmc.photon.command.BlockEffectCommand;
import com.lowdragmc.photon.command.EntityEffectCommand;
import net.mcreator.sins.SinsMod;
import net.mcreator.sins.entity.LightSpearProjectileEntity;
import net.mcreator.sins.init.SinsModEntities;
import net.mcreator.sins.skills.MagicScaling;
import net.mcreator.sins.skills.Skill;
import net.mcreator.sins.skills.SkillRegistry;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.network.PacketDistributor;

import java.util.List;

public class LightSpearProcedure {
	public static void execute(LevelAccessor world, Entity entity) {
		if (entity == null || entity.level().isClientSide())
			return;

		int level = getSkillLevel(entity, "light_spear");

		Vec3 eye = entity.getEyePosition(1.0F);
		Vec3 end = eye.add(entity.getLookAngle().scale(60));

		HitResult hit = entity.level().clip(new ClipContext(eye, end, ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entity));
		if (!(hit instanceof BlockHitResult blockHit) || hit.getType() != HitResult.Type.BLOCK)
			return;

		BlockPos pos = blockHit.getBlockPos();
		double tx = pos.getX() + 0.5;
		double ty = pos.getY() + 1.0;
		double tz = pos.getZ() + 0.5;

		// MARKER SCALE: 1.6 + level * 0.08
		sendBlockPhoton(world, tx, ty, tz, "photon:light_spear_marker", 0, 0, 0, 1.6 + level * 0.08);

		SinsMod.queueServerWork(16, () -> {
			if (!(world instanceof ServerLevel serverLevel))
				return;

			LightSpearProjectileEntity projectile = new LightSpearProjectileEntity(SinsModEntities.LIGHT_SPEAR_PROJECTILE.get(), serverLevel);
			projectile.setPos(tx, ty + 35, tz);
			projectile.setOwner(entity);
			projectile.getPersistentData().putInt("SkillLevel", level);
			projectile.shoot(0, -2.5, 0, 1.0f, 0f);
			serverLevel.addFreshEntity(projectile);

			// FALL FX SCALE: 2.2 + level * 0.12
			sendEntityPhoton(projectile, "photon:light_spear_fall", 0, 0, 0, 2.2 + level * 0.12);
		});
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

	private static void sendBlockPhoton(LevelAccessor world, double x, double y, double z, String effectId, double offX, double offY, double offZ, double scale) {
		try {
			if (!(world instanceof ServerLevel serverLevel))
				return;

			BlockPos pos = BlockPos.containing(x, y, z);

			com.lowdragmc.photon.command.BlockEffectCommand command = new com.lowdragmc.photon.command.BlockEffectCommand();
			command.setLocation(ResourceLocation.parse(effectId));
			command.setPos(pos);
			command.setOffset(new Vec3(offX, offY, offZ));
			command.setRotation(Vec3.ZERO);
			command.setScale(new Vec3(scale, scale, scale));
			command.setDelay(0);
			command.setForcedDeath(false);
			command.setAllowMulti(true);
			command.setCheckState(false);

			PacketDistributor.sendToPlayersTrackingChunk(serverLevel, new ChunkPos(pos), command);
		} catch (Exception ignored) {
		}
	}
}
