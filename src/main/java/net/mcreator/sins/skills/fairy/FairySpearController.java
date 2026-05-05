package net.mcreator.sins.skills.fairy;

import net.mcreator.sins.entity.FairyDreveswordEntity;
import net.mcreator.sins.entity.FairyDreveswordShardEntity;
import net.mcreator.sins.entity.SinsCustomEntities;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;

import java.util.ArrayList;
import java.util.List;

public class FairySpearController {
    private static final double COMMAND_ZONE = 64.0;

    private static FairyDreveswordEntity getOrCreateSpear(Player player) {
        if (player == null || player.level().isClientSide) return null;
        List<FairyDreveswordEntity> found = new ArrayList<>();
        for (var e : player.level().getEntitiesOfClass(FairyDreveswordEntity.class, player.getBoundingBox().inflate(COMMAND_ZONE))) {
            Player o = e.getOwnerPlayer();
            if (o != null && o.getUUID().equals(player.getUUID())) found.add(e);
        }
        FairyDreveswordEntity main = null;
        for (int i = 0; i < found.size(); i++) {
            if (i == 0) main = found.get(i);
            else found.get(i).discardWithShards();
        }
        if (main != null) return main;

        FairyDreveswordEntity spear = new FairyDreveswordEntity(SinsCustomEntities.FAIRY_SPEAR.get(), player.level());
        spear.setOwner(player);
        spear.setPos(player.getX(), player.getY() + 1.2, player.getZ());
        player.level().addFreshEntity(spear);
        return spear;
    }

    private static List<FairyDreveswordShardEntity> getShards(Player player) {
        List<FairyDreveswordShardEntity> list = new ArrayList<>();
        if (player == null || player.level().isClientSide) return list;
        for (var e : player.level().getEntitiesOfClass(FairyDreveswordShardEntity.class, player.getBoundingBox().inflate(COMMAND_ZONE))) {
            Player o = e.getOwnerPlayer();
            if (o != null && o.getUUID().equals(player.getUUID())) list.add(e);
        }
        return list;
    }

    private static LivingEntity findTarget(Player player) {
        double range = 32.0;
        var hit = player.pick(range, 0f, false);
        if (hit.getType() == HitResult.Type.ENTITY && hit instanceof EntityHitResult ehr)
            if (ehr.getEntity() instanceof LivingEntity le && le.isAlive() && !(le instanceof FairyDreveswordEntity) && !(le instanceof FairyDreveswordShardEntity)) return le;

        Vec3 eye = player.getEyePosition(); Vec3 look = player.getLookAngle();
        List<LivingEntity> candidates = player.level().getEntitiesOfClass(LivingEntity.class, player.getBoundingBox().inflate(range),
            e -> e != player && e.isAlive() && !e.isSpectator() && !(e instanceof FairyDreveswordEntity) && !(e instanceof FairyDreveswordShardEntity));
        LivingEntity best = null; double bestScore = -2.0;
        for (LivingEntity e : candidates) {
            Vec3 toE = e.getBoundingBox().getCenter().subtract(eye); double dist = toE.length();
            if (dist > range) continue;
            double dot = toE.scale(1.0 / dist).dot(look);
            if (dot < 0.35) continue;
            double score = dot - dist * 0.001;
            if (score > bestScore) { bestScore = score; best = e; }
        }
        return best;
    }

    private static void dispatchShardAttack(Player player, LivingEntity target) {
        List<FairyDreveswordShardEntity> shards = getShards(player);
        if (shards.isEmpty()) return;
        Vec3 look = player.getLookAngle().normalize();
        Vec3 right = new Vec3(look.z, 0, -look.x);
        if (right.lengthSqr() < 1e-12) right = new Vec3(1, 0, 0);
        right = right.normalize();
        int delay = 0;
        for (FairyDreveswordShardEntity sh : shards) {
            Vec3 dir;
            if (target != null && target.isAlive()) {
                sh.setTarget(target); dir = target.getEyePosition().subtract(sh.position());
            } else dir = look;
            double jx = (player.getRandom().nextDouble() - 0.5) * 0.15;
            double jy = (player.getRandom().nextDouble() - 0.5) * 0.12;
            dir = dir.add(right.scale(jx)).add(0, jy, 0);
            sh.setMoveDir(dir); sh.setAttackDelay(delay + player.getRandom().nextInt(2));
            sh.setForm(FairyDreveswordShardEntity.FORM_ATTACK_STAGGERED);
            delay += 1;
        }
    }

    private static void dispatchShardDefence(Player player) {
        for (FairyDreveswordShardEntity sh : getShards(player)) {
            sh.setForm(FairyDreveswordShardEntity.FORM_ORBIT_DEFENCE);
            sh.setOrbitAnchor(player.position().add(0, 1.35, 0));
        }
    }

    private static void dispatchShardOrbitOwner(Player player) {
        for (FairyDreveswordShardEntity sh : getShards(player)) {
            sh.setTarget(null); sh.setForm(FairyDreveswordShardEntity.FORM_ORBIT);
            sh.setOrbitAnchor(player.position().add(0, 1.3, 0));
        }
    }

    public static void commandThrow(Player player) {
        FairyDreveswordEntity spear = getOrCreateSpear(player);
        if (spear == null) return;
        if (spear.isShardForm()) dispatchShardAttack(player, spear.getLockedTarget());
        else spear.beginMode(FairyDreveswordEntity.MODE_THROW, player.getLookAngle());
    }

    public static void commandPierce(Player player) {
        FairyDreveswordEntity spear = getOrCreateSpear(player);
        if (spear == null) return;
        if (spear.isShardForm()) dispatchShardAttack(player, spear.getLockedTarget());
        else spear.beginMode(FairyDreveswordEntity.MODE_PIERCE, player.getLookAngle());
    }

    public static void commandFront(Player player) {
        FairyDreveswordEntity spear = getOrCreateSpear(player);
        if (spear == null) return;
        if (spear.isShardForm()) dispatchShardAttack(player, spear.getLockedTarget());
        else spear.beginMode(FairyDreveswordEntity.MODE_FRONT, player.getLookAngle());
    }

    public static void commandDefense(Player player) {
        FairyDreveswordEntity spear = getOrCreateSpear(player);
        if (spear == null) return;
        if (spear.isShardForm()) dispatchShardDefence(player);
        else spear.beginMode(FairyDreveswordEntity.MODE_DEFENSE, player.getLookAngle());
    }

    public static void commandDefence(Player player) { commandDefense(player); }

    public static void commandFollow(Player player) {
        FairyDreveswordEntity spear = getOrCreateSpear(player);
        if (spear == null) return;

        LivingEntity current = spear.getLockedTarget();
        if (current != null && current.isAlive()) {
            spear.clearLockedTarget();
            if (spear.isShardForm()) dispatchShardOrbitOwner(player);
            else spear.beginMode(FairyDreveswordEntity.MODE_IDLE, player.getLookAngle());
            return;
        }

        LivingEntity found = findTarget(player);
        if (found == null) return;

        spear.setLockedTarget(found);
        if (spear.isShardForm()) {
            for (FairyDreveswordShardEntity sh : getShards(player)) {
                sh.setTarget(found); sh.setForm(FairyDreveswordShardEntity.FORM_ORBIT);
                sh.setOrbitAnchor(found.position().add(0, found.getBbHeight() * 0.55, 0));
            }
        } else {
            spear.beginMode(FairyDreveswordEntity.MODE_FOLLOW, player.getLookAngle());
        }
    }

    public static void commandReturn(Player player) {
        FairyDreveswordEntity spear = getOrCreateSpear(player);
        if (spear == null) return;
        if (spear.isShardForm()) dispatchShardOrbitOwner(player);
        else spear.beginMode(FairyDreveswordEntity.MODE_RETURN, player.getLookAngle());
    }

    public static void commandShiftForm(Player player) {
        FairyDreveswordEntity spear = getOrCreateSpear(player);
        if (spear == null) return;
        if (spear.getMode() == FairyDreveswordEntity.MODE_SPIN_FORM) return;
        spear.beginMode(FairyDreveswordEntity.MODE_SPIN_FORM, player.getLookAngle());
    }
}