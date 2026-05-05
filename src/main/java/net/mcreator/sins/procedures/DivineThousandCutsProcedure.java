// src/main/java/net/mcreator/sins/procedures/DivineThousandCutsProcedure.java
package net.mcreator.sins.procedures;

import com.lowdragmc.photon.command.EntityEffectCommand;
import net.mcreator.sins.skills.MagicScaling;
import net.mcreator.sins.skills.Skill;
import net.mcreator.sins.skills.SkillRegistry;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.network.PacketDistributor;

import java.util.List;

public class DivineThousandCutsProcedure {

	private static final ResourceLocation FX_DASH = ResourceLocation.parse("photon:divine_cuts_dash");
	private static final ResourceLocation FX_EXPLODE = ResourceLocation.parse("photon:divine_cuts_explode");

	public static void execute(LevelAccessor world, Entity entity) {
		if (!(entity instanceof Player player)) return;
		if (!(world instanceof Level level)) return;
		if (level.isClientSide) return;

		Skill skill = SkillRegistry.getByStringId("divine_thousand_cuts");
		if (skill == null) return;
		int lvl = skill.getLevel(player);
		if (lvl <= 0) return;
		if (skill.getCooldown(player) > 0) return;

		double mpDmg = MagicScaling.damageMultiplier(player);
		double mpRadius = MagicScaling.radiusMultiplier(player);
		double mpDot = MagicScaling.dotMultiplier(player);

		double dashRange = (5.0 + lvl * 0.5) * mpRadius;
		float damage = (float) ((8.0f + lvl * 2.0f) * mpDmg);
		int burnTicks = (int) Math.round((60 + lvl * 10) * mpDot);
		double explosionRadius = (1.6 + lvl * 0.06) * mpRadius;

		Vec3 look = player.getLookAngle().normalize();
		Vec3 start = player.position();
		Vec3 end = start.add(look.scale(dashRange));

		AABB pathBox = new AABB(
			Math.min(start.x, end.x) - 1.0,
			Math.min(start.y, end.y) - 0.5,
			Math.min(start.z, end.z) - 1.0,
			Math.max(start.x, end.x) + 1.0,
			Math.max(start.y, end.y) + 2.0,
			Math.max(start.z, end.z) + 1.0
		);

		List<LivingEntity> alongPath = level.getEntitiesOfClass(LivingEntity.class, pathBox, e -> e != player && e.isAlive());
		LivingEntity hitTarget = findClosestToLine(start, end, alongPath);

		player.setDeltaMovement(look.scale(dashRange / 5.0));
		player.hurtMarked = true;
		sendEntityEffect(FX_DASH, player, Vec3.ZERO, new Vec3(1, 1, 1));

		if (hitTarget != null) {
			// основной контакт
			hitTarget.hurt(level.damageSources().indirectMagic(player, player), damage);
			PurpleFlameEffectsManager.applyPurpleBurn(hitTarget, burnTicks, 2);
			sendEntityEffect(FX_EXPLODE, hitTarget, Vec3.ZERO, new Vec3(1.2, 1.2, 1.2));

			// локальный сплэш вокруг цели
			AABB splash = new AABB(hitTarget.position(), hitTarget.position()).inflate(explosionRadius);
			List<LivingEntity> splashTargets = level.getEntitiesOfClass(LivingEntity.class, splash, e -> e != player && e != hitTarget && e.isAlive());
			for (LivingEntity t : splashTargets) {
				t.hurt(level.damageSources().indirectMagic(player, player), damage * 0.6f);
				PurpleFlameEffectsManager.applyPurpleBurn(t, (int) (burnTicks * 0.7), 1);
				sendEntityEffect(FX_EXPLODE, t, Vec3.ZERO, new Vec3(0.9, 0.9, 0.9));
			}
		}

		Vec3 bounceBack = player.position().subtract(end).normalize().scale(1.5);
		player.setDeltaMovement(bounceBack.x, 0.3, bounceBack.z);
		player.hurtMarked = true;
	}

	private static LivingEntity findClosestToLine(Vec3 a, Vec3 b, List<LivingEntity> targets) {
		LivingEntity best = null;
		double bestD = Double.MAX_VALUE;
		Vec3 ab = b.subtract(a);
		double abLen2 = Math.max(0.0001, ab.lengthSqr());

		for (LivingEntity t : targets) {
			Vec3 p = t.position().add(0, t.getBbHeight() * 0.5, 0);
			double tParam = p.subtract(a).dot(ab) / abLen2;
			tParam = Math.max(0.0, Math.min(1.0, tParam));
			Vec3 proj = a.add(ab.scale(tParam));
			double d = p.distanceToSqr(proj);
			if (d < bestD) {
				bestD = d;
				best = t;
			}
		}
		return best;
	}

	private static void sendEntityEffect(ResourceLocation fx, Entity target, Vec3 offset, Vec3 scale) {
		if (!(target.level() instanceof ServerLevel)) return;
		EntityEffectCommand cmd = new EntityEffectCommand();
		cmd.setLocation(fx);
		cmd.setEntities(List.of(target));
		cmd.setOffset(offset);
		cmd.setScale(scale);
		PacketDistributor.sendToAllPlayers(cmd);
	}
}