package net.mcreator.sins.procedures;

import com.lowdragmc.photon.client.fx.EntityEffectExecutor;
import com.lowdragmc.photon.command.EntityEffectCommand;
import net.mcreator.sins.skills.MagicScaling;
import net.mcreator.sins.skills.Skill;
import net.mcreator.sins.skills.SkillRegistry;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.network.PacketDistributor;

import java.util.Comparator;
import java.util.List;

public class GodSplashAttackSpeedProcedure {
	private static final ResourceLocation DIVINE_ATTACK_SPEED_ID = ResourceLocation.parse("sins:godless_divine_attack_speed");

	public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
		if (world == null || entity == null) return;
		if (!(entity instanceof Player player)) return;

		Skill skill = SkillRegistry.getByStringId("god_splash_buff_attack_speed");
		if (skill == null) return;

		int level = skill.getLevel(player);
		if (level <= 0) return;

		double mp = MagicScaling.getMagicPower(player);
		double radius = 8.0 * MagicScaling.radiusMultiplier(player);
		double durationMul = MagicScaling.dotMultiplier(player);
		double supportMul = 1.0 + 0.003 * mp;

		int durationSeconds = 15 + Math.round((level - 1) * (30f / 14f));
		int durationTicks = (int) Math.round(durationSeconds * 20 * durationMul);
		double baseAttackSpeedBonus = 0.10 + (0.30 - 0.10) * ((level - 1.0) / 14.0);
		double attackSpeedBonus = baseAttackSpeedBonus * supportMul;

		ResourceLocation targetFx = ResourceLocation.parse("photon:godless_buff_attack_speed");
		ResourceLocation castFx = ResourceLocation.parse("photon:godless_buff_attack_speed_cast");

		final Vec3 center = new Vec3(x, y, z);

		List<Entity> targets = world.getEntitiesOfClass(Entity.class, new AABB(center, center).inflate(radius / 2d), e -> true).stream()
			.sorted(Comparator.comparingDouble(e -> e.distanceToSqr(center)))
			.toList();

		for (Entity target : targets) {
			if (!(target instanceof LivingEntity livingTarget)) continue;
			if (target != entity && !isSameParty(entity, target)) continue;

			applyAttackSpeedBuff(livingTarget, attackSpeedBonus, durationTicks);

			EntityEffectCommand fxCommand = new EntityEffectCommand();
			fxCommand.setLocation(targetFx);
			fxCommand.setEntities(List.of(target));
			fxCommand.setOffset(new Vec3(0, -0.6, 0));
			fxCommand.setRotation(Vec3.ZERO);
			fxCommand.setScale(new Vec3(1, 1, 1));
			fxCommand.setDelay(0);
			fxCommand.setForcedDeath(false);
			fxCommand.setAllowMulti(true);
			fxCommand.setAutoRotate(EntityEffectExecutor.AutoRotate.NONE);
			PacketDistributor.sendToAllPlayers(fxCommand);
		}

		EntityEffectCommand castFxCommand = new EntityEffectCommand();
		castFxCommand.setLocation(castFx);
		castFxCommand.setEntities(List.of(entity));
		castFxCommand.setOffset(new Vec3(0, -0.6, 0));
		castFxCommand.setRotation(Vec3.ZERO);
		castFxCommand.setScale(new Vec3(1, 1, 1));
		castFxCommand.setDelay(0);
		castFxCommand.setForcedDeath(false);
		castFxCommand.setAllowMulti(true);
		castFxCommand.setAutoRotate(EntityEffectExecutor.AutoRotate.NONE);
		PacketDistributor.sendToAllPlayers(castFxCommand);
	}

	public static void applyAttackSpeedBuff(LivingEntity living, double percent, int durationTicks) {
		AttributeInstance attribute = living.getAttribute(Attributes.ATTACK_SPEED);
		if (attribute == null) return;

		AttributeModifier oldModifier = attribute.getModifier(DIVINE_ATTACK_SPEED_ID);
		if (oldModifier != null) attribute.removeModifier(DIVINE_ATTACK_SPEED_ID);

		AttributeModifier newModifier = new AttributeModifier(
			DIVINE_ATTACK_SPEED_ID,
			percent,
			AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL
		);
		attribute.addTransientModifier(newModifier);

		living.getPersistentData().putDouble("GodBuffAttackSpeedTime", durationTicks);
	}

	private static boolean isSameParty(Entity a, Entity b) {
		String teamA = a.level().getScoreboard().getPlayersTeam(a instanceof Player p ? p.getGameProfile().getName() : a.getStringUUID()) != null
			? a.level().getScoreboard().getPlayersTeam(a instanceof Player p ? p.getGameProfile().getName() : a.getStringUUID()).getName()
			: "";
		String teamB = b.level().getScoreboard().getPlayersTeam(b instanceof Player p ? p.getGameProfile().getName() : b.getStringUUID()) != null
			? b.level().getScoreboard().getPlayersTeam(b instanceof Player p ? p.getGameProfile().getName() : b.getStringUUID()).getName()
			: "";
		return !teamA.isEmpty() && teamA.equals(teamB);
	}
}