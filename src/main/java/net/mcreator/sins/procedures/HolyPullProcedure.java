package net.mcreator.sins.procedures;

import com.lowdragmc.photon.client.fx.EntityEffectExecutor;
import com.lowdragmc.photon.command.BlockEffectCommand;
import net.mcreator.sins.network.SinsModVariables;
import net.mcreator.sins.skills.MagicScaling;
import net.mcreator.sins.skills.Skill;
import net.mcreator.sins.skills.SkillRegistry;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.network.PacketDistributor;

public class HolyPullProcedure {
	public static void execute(LevelAccessor world, Entity entity) {
		if (entity == null || entity.level().isClientSide())
			return;

		int level = getSkillLevel(entity, "holy_pull");
		double magicPower = entity.getData(SinsModVariables.PLAYER_VARIABLES).MagicPower;

		Vec3 eye = entity.getEyePosition(1.0F);
		Vec3 end = eye.add(entity.getLookAngle().scale(100));

		HitResult hit = entity.level().clip(new ClipContext(eye, end, ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entity));
		if (!(hit instanceof BlockHitResult blockHit) || hit.getType() != HitResult.Type.BLOCK)
			return;

		BlockPos pos = blockHit.getBlockPos();
		double cx = pos.getX() + 0.5;
		double cy = pos.getY() + 0.5;
		double cz = pos.getZ() + 0.5;

		// RADIUS: 4 + (level-1) * (15-4)/14
		double radius = 4.0 + (level - 1) * (11.0 / 14.0);

		// DAMAGE: 4 + level * 1.1 + MagicPower / 5.0
		// Base: 4, Level bonus: 1.1 per level, MagicPower bonus: 0.2 per MP
		// MP=100 -> +20, MP=500 -> +100
		double damage = 4.0 + level * 1.1 + magicPower / 5.0;

		// PULL STRENGTH: 0.45 + level * 0.02
		double pullStrength = 0.45 + level * 0.02;

		// SLOW: 30 + level * 2 тиков (1.5s -> ~4.5s)
		int slowTicks = 30 + level * 2;

		sendBlockPhoton(world, cx, cy, cz, "photon:holy_pull", 0, 0, 0, radius / 4.0);

		for (LivingEntity target : world.getEntitiesOfClass(LivingEntity.class,
				new AABB(cx - radius, cy - radius, cz - radius, cx + radius, cy + radius, cz + radius))) {
			if (target == entity)
				continue;
			if (isSameParty(entity, target))
				continue;

			target.hurt(entity.damageSources().magic(), (float) damage);
			target.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, slowTicks, 0, false, true));

			Vec3 toCenter = new Vec3(cx - target.getX(), 0, cz - target.getZ());
			if (toCenter.lengthSqr() > 0.0001) {
				Vec3 motion = toCenter.normalize().scale(pullStrength);
				target.setDeltaMovement(target.getDeltaMovement().add(motion.x, 0.08, motion.z));
				target.hurtMarked = true;
			}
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

	private static boolean isSameParty(Entity source, Entity target) {
		if (!(source instanceof LivingEntity sourceLiving) || !(target instanceof LivingEntity targetLiving))
			return false;

		String teamA = getTeamName(sourceLiving);
		String teamB = getTeamName(targetLiving);
		return !teamA.isEmpty() && teamA.equals(teamB);
	}

	private static String getTeamName(LivingEntity entity) {
		return entity.level().getScoreboard().getPlayersTeam(entity instanceof Player player ? player.getGameProfile().getName() : entity.getStringUUID()) != null
				? entity.level().getScoreboard().getPlayersTeam(entity instanceof Player player ? player.getGameProfile().getName() : entity.getStringUUID()).getName()
				: "";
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
