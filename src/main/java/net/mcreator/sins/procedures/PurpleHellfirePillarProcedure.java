package net.mcreator.sins.procedures;

import com.lowdragmc.photon.client.fx.EntityEffectExecutor;
import com.lowdragmc.photon.command.BlockEffectCommand;
import com.lowdragmc.photon.command.EntityEffectCommand;
import net.mcreator.sins.skills.MagicScaling;
import net.mcreator.sins.skills.Skill;
import net.mcreator.sins.skills.SkillRegistry;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.network.PacketDistributor;

import java.util.List;

public class PurpleHellfirePillarProcedure {

	private static final ResourceLocation FX_PILLAR = ResourceLocation.parse("photon:purplehellfirepillar");
	private static final ResourceLocation FX_PILLAR_HIT = ResourceLocation.parse("photon:hellfire_pillar_hit");

	private static final float FX_BASE_RADIUS = 2.0f;
	private static final float FX_BASE_HEIGHT = 7.0f;

	public static void execute(LevelAccessor world, Entity entity) {
		if (world == null || entity == null) return;
		if (!(entity instanceof Player player)) return;
		if (!(world instanceof Level level)) return;
		if (level.isClientSide) return;

		// Скейлимся от уровня обычного hellfire_pillar
		Skill base = SkillRegistry.getByStringId("hellfire_pillar");
		int skillLevel = base != null ? Math.max(1, base.getLevel(player)) : 1;

		Vec3 eyePos = player.getEyePosition();
		Vec3 lookVec = player.getLookAngle();
		Vec3 endPos = eyePos.add(lookVec.scale(256));

		BlockHitResult hitResult = level.clip(new ClipContext(
			eyePos, endPos,
			ClipContext.Block.COLLIDER,
			ClipContext.Fluid.NONE,
			player
		));

		if (hitResult.getType() != HitResult.Type.BLOCK) return;

		BlockPos targetBlockPos = hitResult.getBlockPos().above();
		Vec3 targetPos = Vec3.atCenterOf(targetBlockPos);

		double mpDamage = MagicScaling.damageMultiplier(player);
		double mpRadius = MagicScaling.radiusMultiplier(player);
		double mpDot = MagicScaling.dotMultiplier(player);

		double radius = (2.2 + skillLevel * 0.45) * mpRadius;
		double height = (8.5 + skillLevel * 1.35) * mpRadius;
		float damage = (float) ((14.0f + skillLevel * 4.5f) * mpDamage);
		double launchPower = 1.20 + skillLevel * 0.08;
		int hellfireBurnTicks = (int) Math.round((90 + skillLevel * 25) * mpDot);
		int hellfireBurnDamage = 2 + skillLevel;
		int purpleBurnTicks = (int) Math.round((100 + skillLevel * 15) * mpDot);
		int purpleBurnDamage = 2 + Math.max(1, skillLevel / 2);

		float scaleXZ = (float) (radius / FX_BASE_RADIUS);
		float scaleY = (float) (height / FX_BASE_HEIGHT);

		sendBlockEffect(level, FX_PILLAR, targetBlockPos, Vec3.ZERO, new Vec3(scaleXZ, scaleY, scaleXZ));

		AABB hitbox = new AABB(
			targetPos.x - radius, targetPos.y, targetPos.z - radius,
			targetPos.x + radius, targetPos.y + height, targetPos.z + radius
		);

		List<LivingEntity> targets = level.getEntitiesOfClass(LivingEntity.class, hitbox,
			e -> e != player && e.isAlive());

		for (LivingEntity target : targets) {
			target.hurt(level.damageSources().indirectMagic(player, player), damage);

			HellfireEffectsManager.applyHellfireBurn(target, hellfireBurnTicks, hellfireBurnDamage);
			PurpleFlameEffectsManager.applyPurpleBurn(target, purpleBurnTicks, purpleBurnDamage);

			target.setDeltaMovement(
				target.getDeltaMovement().x * 0.25,
				launchPower,
				target.getDeltaMovement().z * 0.25
			);
			target.hurtMarked = true;

			sendEntityEffect(FX_PILLAR_HIT, target, Vec3.ZERO);
		}
	}

	private static void sendBlockEffect(Level level, ResourceLocation fx, BlockPos pos, Vec3 offset, Vec3 scale) {
		if (!(level instanceof ServerLevel serverLevel)) return;

		BlockEffectCommand cmd = new BlockEffectCommand();
		cmd.setLocation(fx);
		cmd.setPos(pos);
		cmd.setOffset(offset);
		cmd.setRotation(Vec3.ZERO);
		cmd.setScale(scale);
		cmd.setDelay(0);
		cmd.setForcedDeath(false);
		cmd.setAllowMulti(true);
		cmd.setCheckState(false);

		PacketDistributor.sendToPlayersTrackingChunk(serverLevel, new ChunkPos(pos), cmd);
	}

	private static void sendEntityEffect(ResourceLocation fx, Entity target, Vec3 offset) {
		EntityEffectCommand cmd = new EntityEffectCommand();
		cmd.setLocation(fx);
		cmd.setEntities(List.of(target));
		cmd.setOffset(offset);
		cmd.setRotation(Vec3.ZERO);
		cmd.setScale(new Vec3(1, 1, 1));
		cmd.setDelay(0);
		cmd.setForcedDeath(false);
		cmd.setAllowMulti(true);
		cmd.setAutoRotate(EntityEffectExecutor.AutoRotate.NONE);

		PacketDistributor.sendToAllPlayers(cmd);
	}
}