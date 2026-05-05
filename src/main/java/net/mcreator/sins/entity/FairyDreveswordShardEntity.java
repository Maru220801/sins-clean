package net.mcreator.sins.entity;

import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.VoxelShape;
import software.bernie.geckolib.animatable.GeoEntity;
import software.bernie.geckolib.animatable.instance.AnimatableInstanceCache;
import software.bernie.geckolib.animation.AnimatableManager;
import software.bernie.geckolib.animation.AnimationController;
import software.bernie.geckolib.animation.RawAnimation;
import software.bernie.geckolib.util.GeckoLibUtil;

import java.util.UUID;

public class FairyDreveswordShardEntity extends PathfinderMob implements GeoEntity {
    public static final int FORM_ORBIT = 0;
    public static final int FORM_ATTACK = 1;
    public static final int FORM_RETURN = 2;
    public static final int FORM_ATTACK_STAGGERED = 3;
    public static final int FORM_ORBIT_DEFENCE = 4;

    private static final EntityDataAccessor<Integer> DATA_INDEX = SynchedEntityData.defineId(FairyDreveswordShardEntity.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Integer> DATA_FORM = SynchedEntityData.defineId(FairyDreveswordShardEntity.class, EntityDataSerializers.INT);

    // ── Физика: плавная дуга ──
    private static final double SHARD_LERP = 0.10;   // Плавность разворота шардов (меньше = плавнее дуга)
    private static final double ORBIT_SPEED = 0.20;
    private static final double ATTACK_SPEED = 2.5;
    private static final double RETURN_SPEED = 3.0;
    private static final double DEF_ORBIT_R_XZ = 6.5;
    private static final double DEF_ORBIT_R_Y = 3.0;
    private static final double DEF_ORBIT_SPEED = 0.65;
    private static final double DEF_KB_RANGE = 3.5;
    private static final double DEF_KB_FORCE = 2.0;
    private static final double DEF_DEFLECT_R = 4.0;
    private static final double WALL_CHECK = 0.4;
    private static final int SHARD_HIT_CD = 8;  // Cooldown урона шардов

    private static final double GOLDEN_ANGLE = Math.PI * (3.0 - Math.sqrt(5.0));

    private final AnimatableInstanceCache cache = GeckoLibUtil.createInstanceCache(this);
    private UUID ownerUuid, targetUuid;
    private int life, attackDelay, totalCount = 8;
    private int hitCooldown;
    private Vec3 orbitAnchor = Vec3.ZERO;
    private Vec3 currentVelocity = Vec3.ZERO;  // Плавная физика
    private Vec3 targetVelocity = Vec3.ZERO;

    public FairyDreveswordShardEntity(EntityType<? extends FairyDreveswordShardEntity> type, Level level) {
        super(type, level);
        setNoGravity(true);
        setNoAi(true);
        xpReward = 0;
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Monster.createMonsterAttributes()
            .add(Attributes.MAX_HEALTH, 20.0).add(Attributes.MOVEMENT_SPEED, 1.0)
            .add(Attributes.KNOCKBACK_RESISTANCE, 1.0).add(Attributes.ATTACK_DAMAGE, 1.0);
    }

    @Override protected void registerGoals() {}

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder b) {
        super.defineSynchedData(b);
        b.define(DATA_INDEX, 0);
        b.define(DATA_FORM, FORM_ORBIT);
    }

    @Override public boolean isPickable() { return false; }
    @Override public boolean isPushable() { return false; }
    @Override public boolean canCollideWith(Entity e) { return false; }
    @Override public boolean canBeCollidedWith() { return false; }

    public void setOwner(Player p) { ownerUuid = p != null ? p.getUUID() : null; }
    public Player getOwnerPlayer() {
        if (ownerUuid == null || !(level() instanceof ServerLevel sl)) return null;
        return sl.getEntity(ownerUuid) instanceof Player p ? p : null;
    }
    public void setTarget(LivingEntity t) { targetUuid = t != null ? t.getUUID() : null; }
    public LivingEntity getTarget() {
        if (targetUuid == null || !(level() instanceof ServerLevel sl)) return null;
        return sl.getEntity(targetUuid) instanceof LivingEntity le && le.isAlive() ? le : null;
    }
    public void setIndex(int i) { entityData.set(DATA_INDEX, i); }
    public int getIndex() { return entityData.get(DATA_INDEX); }
    public void setForm(int f) { entityData.set(DATA_FORM, f); life = 0; hitCooldown = 0; }
    public int getForm() { return entityData.get(DATA_FORM); }
    public void setTotalCount(int c) { totalCount = Math.max(1, c); }
    public void setOrbitAnchor(Vec3 p) { orbitAnchor = p; }

    public void setMoveDir(Vec3 d) {
        if (d == null || d.lengthSqr() < 1e-12) d = new Vec3(1, 0, 0);
        currentVelocity = d.normalize().scale(0.5);
        targetVelocity = currentVelocity;
    }
    public void setAttackDelay(int d) { attackDelay = d; }

    // Плавная физика дуги для шардов
    private void applySmoothPhysics() {
        currentVelocity = currentVelocity.lerp(targetVelocity, SHARD_LERP);
        if (currentVelocity.lengthSqr() > 1e-6) {
            setDeltaMovement(currentVelocity);
            move(MoverType.SELF, currentVelocity);
            // Поворот по дуге
            Vec3 vel = currentVelocity;
            if (vel.lengthSqr() > 1e-6) {
                float yaw = (float) Math.toDegrees(Math.atan2(vel.x, vel.z));
                setYRot(yaw); setYBodyRot(yaw); setYHeadRot(yaw);
            }
        }
    }

    @Override
    public void tick() {
        super.tick();
        this.noPhysics = true;
        if (level().isClientSide()) return;
        life++;
        if (hitCooldown > 0) hitCooldown--;

        Player owner = getOwnerPlayer();
        if (owner == null || !owner.isAlive()) { discard(); return; }

        switch (getForm()) {
            case FORM_ORBIT -> tickOrbit(owner);
            case FORM_ATTACK -> tickAttack(owner);
            case FORM_RETURN -> tickReturn(owner);
            case FORM_ATTACK_STAGGERED -> tickStaggered(owner);
            case FORM_ORBIT_DEFENCE -> tickOrbitDefence(owner);
            default -> tickOrbit(owner);
        }
    }

    private void tickOrbit(Player owner) {
        LivingEntity target = getTarget();
        double angle = (life * ORBIT_SPEED) + (getIndex() * (Math.PI * 2.0 / totalCount));
        Vec3 center = target != null && target.isAlive()
            ? target.position().add(0, target.getBbHeight() * 0.55, 0)
            : owner.position().add(0, 1.3, 0);
        Vec3 des = center.add(Math.cos(angle) * 1.35, Math.sin(life * 0.18 + getIndex()) * 0.25, Math.sin(angle) * 1.35);
        targetVelocity = des.subtract(position()).scale(0.08);
        applySmoothPhysics();
    }

    private void tickAttack(Player owner) {
        LivingEntity target = getTarget();
        if (target == null || !target.isAlive()) { backToOrbit(); return; }
        Vec3 toTarget = target.getBoundingBox().getCenter().subtract(position());
        if (toTarget.lengthSqr() < 1e-6) toTarget = currentVelocity;
        // Плавная дуга к цели
        targetVelocity = toTarget.normalize().scale(ATTACK_SPEED);
        applySmoothPhysics();
        if (checkWallCollision()) { backToOrbit(); return; }
        if (hitCooldown <= 0) { damageSweep(owner, 1.0, 4.5f); hitCooldown = SHARD_HIT_CD; }
        if (position().distanceTo(target.position()) < 1.2 || life > 26) backToOrbit();
    }

    private void tickStaggered(Player owner) {
        if (life < attackDelay) {
            Vec3 hold = owner.position().add(0, 1.5, 0);
            targetVelocity = hold.subtract(position()).scale(0.08);
            applySmoothPhysics();
            return;
        }
        LivingEntity target = getTarget();
        Vec3 dir = (target != null && target.isAlive()) ? target.getBoundingBox().getCenter().subtract(position()) : currentVelocity;
        if (dir.lengthSqr() < 1e-12) dir = currentVelocity;
        targetVelocity = dir.normalize().scale(ATTACK_SPEED);
        applySmoothPhysics();
        if (checkWallCollision()) { backToOrbit(); return; }
        if (hitCooldown <= 0) { damageSweep(owner, 1.0, 3.5f); hitCooldown = SHARD_HIT_CD; }
        if (life > attackDelay + 18) backToOrbit();
    }

    private void tickOrbitDefence(Player owner) {
        Vec3 center = owner.position().add(0, 1.35, 0);
        int n = totalCount;
        double idx = getIndex();
        double y = 1.0 - (2.0 * idx + 1.0) / n;
        double rAtY = Math.sqrt(1.0 - y * y);
        double theta = GOLDEN_ANGLE * idx + life * DEF_ORBIT_SPEED;
        Vec3 des = center.add(Math.cos(theta) * rAtY * DEF_ORBIT_R_XZ, y * DEF_ORBIT_R_Y, Math.sin(theta) * rAtY * DEF_ORBIT_R_XZ);
        targetVelocity = des.subtract(position()).scale(0.08);
        applySmoothPhysics();

        AABB deflectBox = getBoundingBox().inflate(DEF_DEFLECT_R);
        for (Projectile proj : level().getEntitiesOfClass(Projectile.class, deflectBox, Projectile::isAlive)) {
            if (proj.getOwner() == owner) continue;
            Vec3 away = proj.position().subtract(center);
            if (away.lengthSqr() < 1e-12) away = owner.getLookAngle();
            proj.setOwner(owner);
            proj.setDeltaMovement(away.normalize().scale(Math.max(0.7, proj.getDeltaMovement().length())));
        }
        for (LivingEntity mob : level().getEntitiesOfClass(LivingEntity.class, getBoundingBox().inflate(DEF_KB_RANGE),
            e -> e != owner && e != this && e.isAlive() && !e.isSpectator() && !(e instanceof FairyDreveswordShardEntity))) {
            Vec3 away = mob.position().subtract(center);
            if (away.lengthSqr() < 1e-6) away = owner.getLookAngle();
            mob.setDeltaMovement(away.normalize().scale(DEF_KB_FORCE).add(0, 0.3, 0));
            mob.hurtMarked = true;
        }
    }

    private void tickReturn(Player owner) {
        Vec3 t = owner.position().add(0, 1.35, 0);
        Vec3 d = t.subtract(position());
        if (d.length() > 1.0) {
            targetVelocity = d.normalize().scale(RETURN_SPEED);
            applySmoothPhysics();
        } else {
            targetVelocity = d.scale(0.08);
            applySmoothPhysics();
            if (position().distanceTo(t) < 0.5) discard();
        }
    }

    private void backToOrbit() { setForm(FORM_ORBIT); currentVelocity = Vec3.ZERO; targetVelocity = Vec3.ZERO; }

    private boolean checkWallCollision() {
        Vec3 vel = getDeltaMovement(); if (vel.lengthSqr() < 1e-6) return false;
        Vec3 step = vel.normalize().scale(WALL_CHECK); int steps = (int)(vel.length() / WALL_CHECK) + 1; Vec3 c = position();
        for (int i = 0; i < steps; i++) { c = c.add(step); BlockPos bp = BlockPos.containing(c); VoxelShape s = level().getBlockState(bp).getCollisionShape(level(), bp); if (!s.isEmpty() && s.bounds().move(bp).distanceToSqr(c) < 0.15 * 0.15) return true; }
        return false;
    }

    private void damageSweep(Player owner, double radius, float dmg) {
        AABB box = getBoundingBox().inflate(radius);
        for (LivingEntity e : level().getEntitiesOfClass(LivingEntity.class, box,
            ent -> ent != owner && ent != this && ent.isAlive() && !ent.isSpectator() && !(ent instanceof FairyDreveswordShardEntity)))
            e.hurt(owner.damageSources().playerAttack(owner), dmg);
    }

    @Override public void readAdditionalSaveData(CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        if (tag.hasUUID("Owner")) ownerUuid = tag.getUUID("Owner");
        if (tag.hasUUID("Target")) targetUuid = tag.getUUID("Target");
        life = tag.getInt("Life"); attackDelay = tag.getInt("AttackDelay"); totalCount = tag.getInt("TotalCount");
        hitCooldown = tag.getInt("HitCd");
        setIndex(tag.getInt("Index")); setForm(tag.getInt("Form"));
        double dx = tag.getDouble("VelX"), dy = tag.getDouble("VelY"), dz = tag.getDouble("VelZ");
        currentVelocity = new Vec3(dx, dy, dz);
        targetVelocity = currentVelocity;
    }

    @Override public void addAdditionalSaveData(CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        if (ownerUuid != null) tag.putUUID("Owner", ownerUuid);
        if (targetUuid != null) tag.putUUID("Target", targetUuid);
        tag.putInt("Life", life); tag.putInt("AttackDelay", attackDelay); tag.putInt("TotalCount", totalCount);
        tag.putInt("HitCd", hitCooldown);
        tag.putInt("Index", getIndex()); tag.putInt("Form", getForm());
        tag.putDouble("VelX", currentVelocity.x); tag.putDouble("VelY", currentVelocity.y); tag.putDouble("VelZ", currentVelocity.z);
    }

    @Override public void registerControllers(AnimatableManager.ControllerRegistrar ctr) {
        ctr.add(new AnimationController<>(this, "drevesword_shard_ctrl", 0,
            s -> s.setAndContinue(RawAnimation.begin().thenLoop("idle"))));
    }

    @Override public AnimatableInstanceCache getAnimatableInstanceCache() { return cache; }
}
