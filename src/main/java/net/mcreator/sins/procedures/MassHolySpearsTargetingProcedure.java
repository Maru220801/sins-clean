package net.mcreator.sins.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

import java.util.Comparator;

public class MassHolySpearsTargetingProcedure {
	public static LivingEntity getLookTarget(Entity caster, double range) {
		if (caster == null)
			return null;

		Vec3 eyePos = caster.getEyePosition(1.0F);
		Vec3 look = caster.getLookAngle().normalize();
		Vec3 endPos = eyePos.add(look.scale(range));

		return caster.level().getEntitiesOfClass(LivingEntity.class, new AABB(eyePos, endPos).inflate(2.0), e -> e != caster)
				.stream()
				.filter(e -> isInLookDirection(caster, e, range))
				.min(Comparator.comparingDouble(e -> e.distanceToSqr(caster)))
				.orElse(null);
	}

	private static boolean isInLookDirection(Entity caster, LivingEntity target, double maxRange) {
		Vec3 eyePos = caster.getEyePosition(1.0F);
		Vec3 look = caster.getLookAngle().normalize();
		Vec3 toTarget = target.getBoundingBox().getCenter().subtract(eyePos);

		if (toTarget.length() > maxRange)
			return false;

		Vec3 dirToTarget = toTarget.normalize();
		double dot = look.dot(dirToTarget);

		return dot >= 0.88;
	}
}