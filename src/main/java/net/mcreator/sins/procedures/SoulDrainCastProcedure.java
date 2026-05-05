package net.mcreator.sins.procedures;

import net.mcreator.sins.duel.SoulDrainManager;
import net.mcreator.sins.skills.Skill;
import net.mcreator.sins.skills.SkillRegistry;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;

import java.util.List;
import java.util.Optional;

public class SoulDrainCastProcedure {

    public static void execute(LevelAccessor world, Entity entity) {
        if (world == null || entity == null) return;
        if (!(entity instanceof ServerPlayer demon)) return;
        if (!(world instanceof Level level)) return;

        Skill skill = SkillRegistry.getByStringId("soul_drain");
        if (skill == null) return;

        int skillLevel = skill.getLevel(demon);
        if (skillLevel <= 0) return;

        // Проверяем, не в дуэли ли уже
        if (SoulDrainManager.get().isInDuel(demon.getUUID())) {
            return;
        }

        // Ищем цель
        LivingEntity target = findTarget(demon, 8.0);
        if (target == null) {
            return;
        }

        // Проверяем, что цель не в другой дуэли
        if (SoulDrainManager.get().isVictimInDuel(target.getId())) {
            return;
        }

        // Проверяем команды (нельзя дренить союзников)
        if (isSameTeam(demon, target)) {
            return;
        }

        // Запускаем дуэль
        SoulDrainManager.get().tryStartDuel(demon, target, skillLevel);
    }

    private static LivingEntity findTarget(ServerPlayer player, double maxRange) {
        Vec3 eyePos = player.getEyePosition();
        Vec3 look = player.getLookAngle().normalize();
        Vec3 endPos = eyePos.add(look.scale(maxRange));

        Level level = player.level();
        HitResult blockHit = level.clip(new ClipContext(
            eyePos, endPos, ClipContext.Block.COLLIDER, ClipContext.Fluid.NONE, player
        ));

        double maxDist = maxRange;
        if (blockHit.getType() != HitResult.Type.MISS) {
            maxDist = eyePos.distanceTo(blockHit.getLocation());
        }

        Vec3 searchEnd = eyePos.add(look.scale(maxDist));
        AABB searchBox = new AABB(eyePos, searchEnd).inflate(1.5);

        List<LivingEntity> candidates = level.getEntitiesOfClass(
            LivingEntity.class,
            searchBox,
            e -> e != player && e.isAlive() && e.isPickable()
        );

        LivingEntity best = null;
        double bestDist = maxDist;

        for (LivingEntity candidate : candidates) {
            AABB box = candidate.getBoundingBox().inflate(0.3);
            Optional<Vec3> hit = box.clip(eyePos, searchEnd);

            if (hit.isPresent()) {
                double dist = eyePos.distanceTo(hit.get());
                if (dist < bestDist) {
                    bestDist = dist;
                    best = candidate;
                }
            }
        }

        return best;
    }

    private static boolean isSameTeam(Entity a, Entity b) {
        var teamA = a.getTeam();
        var teamB = b.getTeam();
        if (teamA == null || teamB == null) return false;
        return teamA.getName().equals(teamB.getName());
    }
}