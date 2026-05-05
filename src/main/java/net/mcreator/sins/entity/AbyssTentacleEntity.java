package net.mcreator.sins.entity;

import net.mcreator.sins.AbyssTentaclePersistent;
import net.mcreator.sins.AbyssTentacleStats;
import net.mcreator.sins.init.SinsModCustomEntities;
import net.mcreator.sins.network.SinsModVariables;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.util.Mth;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;

import javax.annotation.Nullable;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.UUID;

public class AbyssTentacleEntity extends Entity {

    private static final EntityDataAccessor<Integer> OWNER_ID =
        SynchedEntityData.defineId(AbyssTentacleEntity.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Integer> INDEX =
        SynchedEntityData.defineId(AbyssTentacleEntity.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Integer> STATE =
        SynchedEntityData.defineId(AbyssTentacleEntity.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Boolean> ANCHORED =
        SynchedEntityData.defineId(AbyssTentacleEntity.class, EntityDataSerializers.BOOLEAN);
    private static final EntityDataAccessor<Float> OFF_X =
        SynchedEntityData.defineId(AbyssTentacleEntity.class, EntityDataSerializers.FLOAT);
    private static final EntityDataAccessor<Float> OFF_Y =
        SynchedEntityData.defineId(AbyssTentacleEntity.class, EntityDataSerializers.FLOAT);
    private static final EntityDataAccessor<Float> OFF_Z =
        SynchedEntityData.defineId(AbyssTentacleEntity.class, EntityDataSerializers.FLOAT);
    private static final EntityDataAccessor<Float> TIP_X =
        SynchedEntityData.defineId(AbyssTentacleEntity.class, EntityDataSerializers.FLOAT);
    private static final EntityDataAccessor<Float> TIP_Y =
        SynchedEntityData.defineId(AbyssTentacleEntity.class, EntityDataSerializers.FLOAT);
    private static final EntityDataAccessor<Float> TIP_Z =
        SynchedEntityData.defineId(AbyssTentacleEntity.class, EntityDataSerializers.FLOAT);

    public static final int STATE_IDLE = 0;
    public static final int STATE_GRAPPLE = 1;
    public static final int STATE_STRIKE = 2;
    public static final int STATE_GRAB_PULL = 4;
    public static final int STATE_IMPALE = 5;
    public static final int STATE_WHIRLWIND = 6;
    public static final int STATE_SHIELD = 7;
    public static final int STATE_SLAM = 8;

    public static final float BASE_LENGTH = 3.5f;
    public static final float MAX_LENGTH = 12.0f;
    public static final int SEGMENTS = 8;

    private static final float STRIKE_RADIUS = 1.85f;

    private int[] zone = {0, 0, 0};

    private UUID ownerUUID;
    private Vec3 baseOffset = Vec3.ZERO;

    private Vec3 anchorPoint;
    private int anchorCooldown;

    private int strikeTimer;
    private int attackCooldown;
    private Entity strikeTarget;
    private boolean didHit;

    public Vec3 tipPos = Vec3.ZERO;
    public Vec3 prevTipPos = Vec3.ZERO;
    private Vec3 tipVel = Vec3.ZERO;

    private Vec3 lastBase = null;
    private float idlePhase = 0;

    public final Vec3[] segments = new Vec3[SEGMENTS];
    public final Vec3[] prevSegments = new Vec3[SEGMENTS];

    public float length = BASE_LENGTH;
    public float prevLength = BASE_LENGTH;

    private Entity grabTarget;
    private int grabTimer;

    private Entity impaleTarget;
    private int impaleTimer;
    private boolean impaleForward = false;

    private int whirlwindTimer;

    private boolean shieldMode = false;

    private boolean slamming = false;
    private int slamTimer;

    public AbyssTentacleEntity(EntityType<? extends AbyssTentacleEntity> type, Level level) {
        super(type, level);
        this.noPhysics = true;
        this.setNoGravity(true);
        this.noCulling = true;
        for (int i = 0; i < SEGMENTS; i++) {
            segments[i] = Vec3.ZERO;
            prevSegments[i] = Vec3.ZERO;
        }
    }

    public AbyssTentacleEntity(Level level, Player owner, int index, int totalCount) {
        this(SinsModCustomEntities.ABYSS_TENTACLE.get(), level);
        this.ownerUUID = owner.getUUID();
        this.baseOffset = calculateBaseOffset(index, totalCount);
        this.zone = calculateZone(index, totalCount);
        this.idlePhase = index * 0.7f;

        Vec3 base = getBaseFromOwner(owner, baseOffset);
        this.lastBase = base;
        setPos(base);

        tipPos = base.add(0, 0.25, 0);
        prevTipPos = tipPos;
        for (int i = 0; i < SEGMENTS; i++) {
            segments[i] = base;
            prevSegments[i] = base;
        }

        entityData.set(OWNER_ID, owner.getId());
        entityData.set(INDEX, index);
        entityData.set(STATE, STATE_IDLE);
        entityData.set(ANCHORED, false);
        entityData.set(OFF_X, (float) baseOffset.x);
        entityData.set(OFF_Y, (float) baseOffset.y);
        entityData.set(OFF_Z, (float) baseOffset.z);
        syncTip();
    }

    private int[] calculateZone(int index, int total) {
        float side = (index % 2 == 0) ? 1 : -1;
        int row = index / 2;
        int rows = Math.max(1, (total + 1) / 2);

        int yDir, zDir;
        if (row < rows / 3.0f) {
            yDir = 1;
            zDir = 1;
        } else if (row < rows * 2 / 3.0f) {
            yDir = 0;
            zDir = (index % 4 < 2) ? 1 : -1;
        } else {
            yDir = -1;
            zDir = -1;
        }

        return new int[]{yDir, (int) side, zDir};
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder b) {
        b.define(OWNER_ID, 0);
        b.define(INDEX, 0);
        b.define(STATE, STATE_IDLE);
        b.define(ANCHORED, false);
        b.define(OFF_X, 0f);
        b.define(OFF_Y, 0f);
        b.define(OFF_Z, 0f);
        b.define(TIP_X, 0f);
        b.define(TIP_Y, 0f);
        b.define(TIP_Z, 0f);
    }

    @Nullable
    public Player getOwner() {
        int id = entityData.get(OWNER_ID);
        if (id != 0) {
            Entity e = level().getEntity(id);
            if (e instanceof Player p && p.isAlive()) return p;
        }
        if (ownerUUID != null) return level().getPlayerByUUID(ownerUUID);
        return null;
    }

    public int getIndex() { return entityData.get(INDEX); }
    public int getState() { return entityData.get(STATE); }
    public void setState(int s) { entityData.set(STATE, s); }
    public boolean isAnchored() { return entityData.get(ANCHORED); }
    private void setAnchored(boolean v) { entityData.set(ANCHORED, v); }

    public void releaseAnchor() {
        anchorPoint = null;
        setAnchored(false);
        anchorCooldown = 5;
    }

    public void startStrike(Entity target) {
        if (attackCooldown > 0 || target == null) return;
        strikeTarget = target;
        strikeTimer = 30;
        didHit = false;
        setState(STATE_STRIKE);
    }

    public void setGrabTarget(Entity target) {
        this.grabTarget = target;
        this.grabTimer = 80;
        setState(STATE_GRAB_PULL);
    }

    public void setImpaleTarget(Entity target) {
        this.impaleTarget = target;
        this.impaleForward = false;
        this.impaleTimer = 60;
        setState(STATE_IMPALE);
    }

    public void setImpaleForward(boolean forward) {
        this.impaleTarget = null;
        this.impaleForward = forward;
        this.impaleTimer = 40;
        setState(STATE_IMPALE);
    }

    public void setWhirlwind(int ticks) {
        this.whirlwindTimer = ticks;
        setState(STATE_WHIRLWIND);
    }

    public void setShieldMode(boolean active) {
        this.shieldMode = active;
        if (active) setState(STATE_SHIELD);
        else setState(STATE_IDLE);
    }

    public void setSlamming(boolean slam) {
        this.slamming = slam;
        if (slam) {
            this.slamTimer = 24;
            setState(STATE_SLAM);
        }
    }

    private void syncTip() {
        entityData.set(TIP_X, (float) tipPos.x);
        entityData.set(TIP_Y, (float) tipPos.y);
        entityData.set(TIP_Z, (float) tipPos.z);
    }

    private Vec3 syncedTip() {
        return new Vec3(entityData.get(TIP_X), entityData.get(TIP_Y), entityData.get(TIP_Z));
    }

    private Vec3 syncedOffset() {
        return new Vec3(entityData.get(OFF_X), entityData.get(OFF_Y), entityData.get(OFF_Z));
    }

    @Override
    public void tick() {
        super.tick();

        if (level().isClientSide) {
            tickClient();
            return;
        }

        Player owner = getOwner();
        if (owner == null || !owner.isAlive()) {
            discard();
            return;
        }

        if (!owner.getData(SinsModVariables.PLAYER_VARIABLES).AbyssTentaclesActive
            || AbyssTentaclePersistent.getHp(owner, getIndex()) <= 0) {
            discard();
            return;
        }

        prevTipPos = tipPos;
        prevLength = length;
        System.arraycopy(segments, 0, prevSegments, 0, SEGMENTS);

        Vec3 base = getBaseFromOwner(owner, baseOffset);
        setPos(base);

        if (lastBase != null) {
            Vec3 delta = base.subtract(lastBase);
            boolean worldLocked = (getState() == STATE_GRAPPLE && isAnchored() && anchorPoint != null);
            if (!worldLocked) {
                tipPos = tipPos.add(delta);
                prevTipPos = prevTipPos.add(delta);
            }
        }
        lastBase = base;

        if (anchorCooldown > 0) anchorCooldown--;
        if (attackCooldown > 0) attackCooldown--;

        switch (getState()) {
            case STATE_GRAPPLE -> tickGrapple(owner, base);
            case STATE_STRIKE -> tickStrike(owner, base);
            case STATE_GRAB_PULL -> tickGrabPull(owner, base);
            case STATE_IMPALE -> tickImpale(owner, base);
            case STATE_WHIRLWIND -> tickWhirlwind(owner, base);
            case STATE_SHIELD -> tickShield(owner, base);
            case STATE_SLAM -> tickSlam(owner, base);
            default -> tickIdle(owner, base);
        }

        tipPos = tipPos.add(tipVel);
        tipVel = tipVel.scale(0.85);
        tipPos = pushOutOfSolid(tipPos);

        float maxLen = (getState() == STATE_STRIKE
            || getState() == STATE_IMPALE
            || getState() == STATE_WHIRLWIND
            || getState() == STATE_SLAM)
            ? AbyssTentacleStats.getRange(owner) * owner.getScale()
            : AbyssTentacleStats.getWalkTolerance(owner) * owner.getScale();

        Vec3 toTip = tipPos.subtract(base);
        double d = toTip.length();
        if (d > maxLen && d > 0.001) tipPos = base.add(toTip.scale(maxLen / d));

        length = (float) base.distanceTo(tipPos);
        updateSegments(base);
        syncTip();
    }

    private void tickClient() {
        Player owner = getOwner();
        Vec3 off = syncedOffset();
        Vec3 base = (owner != null) ? getBaseFromOwner(owner, off) : position();

        Vec3 st = syncedTip();
        prevTipPos = tipPos;
        if (tipPos.equals(Vec3.ZERO)) tipPos = st;
        else tipPos = lerpVec(tipPos, st, 0.35);

        prevLength = length;
        length = (float) base.distanceTo(tipPos);
        System.arraycopy(segments, 0, prevSegments, 0, SEGMENTS);
        updateSegments(base);
    }

    private void tickIdle(Player owner, Vec3 base) {
        setAnchored(false);
        anchorPoint = null;
        idlePhase += 0.06f;

        Vec3 target = idleTarget(owner, base);
        Vec3 to = target.subtract(tipPos);
        double sp = owner.getDeltaMovement().horizontalDistance();
        tipVel = tipVel.add(to.scale(0.10 + sp * 1.1));
    }

    private void tickGrapple(Player owner, Vec3 base) {
        float range = AbyssTentacleStats.getWalkRange(owner) * owner.getScale();
        float tolerance = AbyssTentacleStats.getWalkTolerance(owner) * owner.getScale();

        if (isAnchored() && anchorPoint != null) {
            if (base.distanceTo(anchorPoint) > tolerance) {
                releaseAnchor();
            } else {
                BlockPos bp = BlockPos.containing(anchorPoint);
                boolean solid = false;
                for (Direction dir : Direction.values()) {
                    if (level().getBlockState(bp.relative(dir.getOpposite())).isSolid()) {
                        solid = true;
                        break;
                    }
                }
                if (!solid && !level().getBlockState(bp).isSolid()) {
                    releaseAnchor();
                }
            }
        }

        if (!isAnchored() || anchorPoint == null) {
            findAnchorInZone(owner, base, range);
        }

        if (isAnchored() && anchorPoint != null) {
            Vec3 to = anchorPoint.subtract(tipPos);
            tipVel = tipVel.add(to.scale(0.35));
        } else {
            Vec3 target = idleTarget(owner, base);
            Vec3 to = target.subtract(tipPos);
            tipVel = tipVel.add(to.scale(0.10));
        }
    }

    private void findAnchorInZone(Player owner, Vec3 base, float range) {
        if (anchorCooldown > 0) return;

        int r = (int) Math.ceil(range);
        float yaw = owner.yBodyRot;
        double yawRad = Math.toRadians(yaw);

        Vec3 forward = new Vec3(-Math.sin(yawRad), 0, Math.cos(yawRad));
        Vec3 right = new Vec3(forward.z, 0, -forward.x);

        List<Vec3> candidates = new ArrayList<>();

        for (int dx = -r; dx <= r; dx++) {
            for (int dy = -r; dy <= r; dy++) {
                for (int dz = -r; dz <= r; dz++) {
                    double dist = Math.sqrt(dx * dx + dy * dy + dz * dz);
                    if (dist > range || dist < 1.5) continue;

                    BlockPos bp = BlockPos.containing(base.x + dx, base.y + dy, base.z + dz);
                    BlockState st = level().getBlockState(bp);
                    if (st.isAir() || !st.isSolid()) continue;

                    for (Direction dir : Direction.values()) {
                        if (!level().getBlockState(bp.relative(dir)).isAir()) continue;

                        Vec3 surface = Vec3.atCenterOf(bp).add(
                            dir.getStepX() * 0.5,
                            dir.getStepY() * 0.5,
                            dir.getStepZ() * 0.5
                        );

                        Vec3 rel = surface.subtract(base);
                        if (!matchesZone(rel, forward, right)) continue;
                        if (!canSee(base, surface)) continue;

                        candidates.add(surface);
                        break;
                    }
                }
            }
        }

        if (candidates.isEmpty()) return;

        candidates.sort(Comparator.comparingDouble(c -> {
            double dist = base.distanceTo(c);
            double horiz = Math.sqrt(
                (c.x - base.x) * (c.x - base.x) + (c.z - base.z) * (c.z - base.z)
            );
            return dist - horiz * 0.5;
        }));

        int pick = Math.min(candidates.size() - 1, random.nextInt(Math.min(3, candidates.size())));
        anchorPoint = candidates.get(pick);
        setAnchored(true);
    }

    private boolean matchesZone(Vec3 rel, Vec3 forward, Vec3 right) {
        double dotRight = rel.x * right.x + rel.z * right.z;
        double dotForward = rel.x * forward.x + rel.z * forward.z;
        double dotUp = rel.y;

        if (zone[0] > 0 && dotUp < -0.8) return false;
        if (zone[0] < 0 && dotUp > 0.8) return false;

        if (zone[1] > 0 && dotRight < -0.5) return false;
        if (zone[1] < 0 && dotRight > 0.5) return false;

        if (zone[2] > 0 && dotForward < -0.5) return false;
        if (zone[2] < 0 && dotForward > 0.5) return false;

        return true;
    }

    private void tickStrike(Player owner, Vec3 base) {
        strikeTimer--;
        if (strikeTarget == null || !strikeTarget.isAlive() || strikeTimer <= 0) {
            strikeTarget = null;
            setState(STATE_IDLE);
            attackCooldown = 20;
            return;
        }

        Vec3 targetPos = strikeTarget.getBoundingBox().getCenter();
        Vec3 dir = targetPos.subtract(base);
        if (dir.lengthSqr() < 1e-6) dir = new Vec3(0, 0, 1);
        dir = dir.normalize();

        Vec3 rt = new Vec3(-dir.z, 0, dir.x);
        if (rt.lengthSqr() < 1e-6) rt = new Vec3(1, 0, 0);
        rt = rt.normalize();

        double n = Math.sin((tickCount + getId() * 31) * 0.7) * 1.4;
        double n2 = Math.cos((tickCount + getId() * 17) * 0.9) * 0.9;

        if (strikeTimer >= 21) {
            Vec3 windup = base.subtract(dir.scale(2.9)).add(rt.scale(n)).add(0, 0.35 + n2 * 0.15, 0);
            tipVel = windup.subtract(tipPos).scale(0.26);
        } else if (strikeTimer >= 13) {
            Vec3 pre = targetPos.add(rt.scale(n * 0.12)).add(0, n2 * 0.04, 0);
            tipVel = pre.subtract(tipPos).scale(0.42);
        } else if (strikeTimer >= 7) {
            Vec3 overshoot = targetPos.add(dir.scale(5.2)).add(rt.scale(-n * 0.40)).add(0, n2 * 0.10, 0);
            tipVel = overshoot.subtract(tipPos).scale(0.92);
            trySweepHit(owner, prevTipPos, tipPos, STRIKE_RADIUS, AbyssTentacleStats.getStrikeDamage(owner));
        } else {
            Vec3 back = idleTarget(owner, base);
            tipVel = back.subtract(tipPos).scale(0.15);
        }
    }

    private void tickGrabPull(Player owner, Vec3 base) {
        grabTimer--;

        if (grabTarget == null || !grabTarget.isAlive() || grabTimer <= 0) {
            grabTarget = null;
            setState(STATE_IDLE);
            return;
        }

        Vec3 targetPos = grabTarget.getBoundingBox().getCenter();
        tipVel = targetPos.subtract(tipPos).scale(0.5);

        if (tipPos.distanceTo(targetPos) < 2.0) {
            Vec3 pullDir = owner.position().add(0, 1, 0).subtract(grabTarget.position()).normalize();
            grabTarget.setDeltaMovement(grabTarget.getDeltaMovement().add(pullDir.scale(0.15)));
            grabTarget.hurtMarked = true;

            if (owner.distanceTo(grabTarget) < 2.5) {
                Vec3 throwDir = owner.getLookAngle().scale(1.5).add(0, 0.3, 0);
                grabTarget.setDeltaMovement(throwDir);
                grabTarget.hurtMarked = true;

                if (grabTarget instanceof LivingEntity le) {
                    le.hurt(owner.damageSources().playerAttack(owner), AbyssTentacleStats.getGrabThrowDamage(owner));
                }

                grabTarget = null;
                setState(STATE_IDLE);
            }
        }
    }

    private void tickImpale(Player owner, Vec3 base) {
        impaleTimer--;

        if (impaleTimer <= 0) {
            impaleTarget = null;
            impaleForward = false;
            setState(STATE_IDLE);
            return;
        }

        if (impaleForward) {
            Vec3 look = owner.getLookAngle();
            Vec3 dir = new Vec3(look.x, look.y * 0.35, look.z).normalize();

            if (impaleTimer >= 26) {
                Vec3 windup = base.subtract(dir.scale(2.0)).add(0, 0.4, 0);
                tipVel = windup.subtract(tipPos).scale(0.35);
            } else if (impaleTimer >= 10) {
                Vec3 pierce = base.add(dir.scale(MAX_LENGTH * owner.getScale() * 1.2));
                tipVel = pierce.subtract(tipPos).scale(0.95);
                trySweepHit(owner, prevTipPos, tipPos, STRIKE_RADIUS * 1.15, AbyssTentacleStats.getImpaleDamage(owner));
            } else {
                Vec3 back = idleTarget(owner, base);
                tipVel = back.subtract(tipPos).scale(0.18);
            }
            return;
        }

        if (impaleTarget == null || !impaleTarget.isAlive()) {
            impaleTarget = null;
            setState(STATE_IDLE);
            return;
        }

        Vec3 targetPos = impaleTarget.getBoundingBox().getCenter();

        if (impaleTimer > 50) {
            tipVel = targetPos.subtract(tipPos).scale(0.7);
        } else {
            tipPos = targetPos;
            tipVel = Vec3.ZERO;

            impaleTarget.setDeltaMovement(Vec3.ZERO);
            impaleTarget.hurtMarked = true;

            if (impaleTimer % 10 == 0 && impaleTarget instanceof LivingEntity le) {
                le.hurt(owner.damageSources().playerAttack(owner), AbyssTentacleStats.getImpaleDamage(owner));
            }
        }
    }

    private void tickWhirlwind(Player owner, Vec3 base) {
        whirlwindTimer--;

        if (whirlwindTimer <= 0) {
            setState(STATE_IDLE);
            return;
        }

        int idx = getIndex();
        int total = Math.max(10, AbyssTentacleStats.getTentacleCount(owner));

        float radius = 4.5f * owner.getScale();
        float angle = (tickCount * 22f) + (360f / total) * idx;
        double rad = Math.toRadians(angle);

        double ringY = Math.sin((tickCount * 0.25) + idx) * 1.8;
        Vec3 target = base.add(
            Math.sin(rad) * radius,
            ringY,
            Math.cos(rad) * radius
        );

        tipVel = target.subtract(tipPos).scale(0.65);
    }

    private void tickShield(Player owner, Vec3 base) {
        if (!shieldMode) {
            setState(STATE_IDLE);
            return;
        }

        int idx = getIndex();
        int total = Math.max(10, AbyssTentacleStats.getTentacleCount(owner));

        float phi = (float) Math.acos(1 - 2.0 * (idx + 0.5) / total);
        float theta = (float) (Math.PI * (1 + Math.sqrt(5)) * idx);

        float radius = 2.2f * owner.getScale();
        Vec3 shell = base.add(
            Math.sin(phi) * Math.cos(theta) * radius,
            Math.cos(phi) * radius,
            Math.sin(phi) * Math.sin(theta) * radius
        );

        AABB box = owner.getBoundingBox().inflate(5.0);
        List<LivingEntity> targets = level().getEntitiesOfClass(
            LivingEntity.class, box,
            e -> e != owner && e.isAlive()
        );

        if (!targets.isEmpty()) {
            targets.sort(Comparator.comparingDouble(owner::distanceTo));
            LivingEntity target = targets.get(0);

            if (owner.distanceTo(target) < 4.5) {
                Vec3 attackPos = target.getBoundingBox().getCenter();
                tipVel = attackPos.subtract(tipPos).scale(0.55);

                if (tipPos.distanceTo(attackPos) < 1.8) {
                    target.hurt(level().damageSources().playerAttack(owner), 6.0f);
                    Vec3 away = target.position().subtract(owner.position());
                    if (away.lengthSqr() < 1e-6) away = new Vec3(0, 0.2, 1);
                    away = away.normalize();
                    target.setDeltaMovement(away.x * 1.1, 0.25, away.z * 1.1);
                    target.hurtMarked = true;
                }
                return;
            }
        }

        tipVel = shell.subtract(tipPos).scale(0.5);
    }

    private void tickSlam(Player owner, Vec3 base) {
        slamTimer--;

        if (slamTimer <= 0) {
            slamming = false;
            setState(STATE_IDLE);
            return;
        }

        int idx = getIndex();
        int total = Math.max(10, AbyssTentacleStats.getTentacleCount(owner));

        float angle = (360f / total) * idx;
        double rad = Math.toRadians(angle);

        float spread = 5.0f * owner.getScale();

        if (slamTimer >= 16) {
            Vec3 upTarget = base.add(
                Math.sin(rad) * spread * 0.5,
                5.5 * owner.getScale(),
                Math.cos(rad) * spread * 0.5
            );
            tipVel = upTarget.subtract(tipPos).scale(0.35);

        } else if (slamTimer >= 6) {
            Vec3 groundTarget = base.add(
                Math.sin(rad) * spread,
                -2.0 * owner.getScale(),
                Math.cos(rad) * spread
            );
            tipVel = groundTarget.subtract(tipPos).scale(1.05);

            AABB hitBox = new AABB(tipPos, tipPos).inflate(4.0);
            List<LivingEntity> targets = level().getEntitiesOfClass(
                LivingEntity.class, hitBox,
                e -> e != owner && e.isAlive()
            );
            for (LivingEntity t : targets) {
                t.hurt(level().damageSources().playerAttack(owner), AbyssTentacleStats.getSlamDamage(owner) * 3.0f);
                Vec3 kb = t.position().subtract(base);
                if (kb.lengthSqr() < 1e-6) kb = new Vec3(0, 0.2, 1);
                kb = kb.normalize();
                t.setDeltaMovement(kb.x * 1.2, 0.65, kb.z * 1.2);
                t.hurtMarked = true;
            }

        } else {
            Vec3 back = idleTarget(owner, base);
            tipVel = back.subtract(tipPos).scale(0.20);
        }
    }

    private void trySweepHit(Player owner, Vec3 a, Vec3 b, double radius, float damage) {
        if (didHit) return;
        AABB box = new AABB(a, b).inflate(radius + 0.8);
        List<LivingEntity> targets = level().getEntitiesOfClass(
            LivingEntity.class, box,
            e -> e != owner && e.isAlive() && e.isPickable()
        );
        for (LivingEntity t : targets) {
            double dist = distToSeg(t.getBoundingBox().getCenter(), a, b);
            if (dist <= radius + t.getBbWidth() * 0.55) {
                t.hurt(level().damageSources().playerAttack(owner), damage);
                Vec3 kb = t.position().subtract(owner.position());
                if (kb.lengthSqr() > 1e-4) kb = kb.normalize();
                t.setDeltaMovement(kb.x * 0.75, 0.25, kb.z * 0.75);
                t.hurtMarked = true;
                didHit = true;
                break;
            }
        }
    }

    private static double distToSeg(Vec3 p, Vec3 a, Vec3 b) {
        Vec3 ab = b.subtract(a);
        double ab2 = ab.dot(ab);
        if (ab2 < 1e-9) return p.distanceTo(a);
        double t = Mth.clamp((p.subtract(a)).dot(ab) / ab2, 0, 1);
        return p.distanceTo(a.add(ab.scale(t)));
    }

    private void updateSegments(Vec3 base) {
        segments[0] = base;
        segments[SEGMENTS - 1] = tipPos;

        Vec3 axis = tipPos.subtract(base);
        if (axis.lengthSqr() < 1e-6) axis = new Vec3(0, 0, 1);
        axis = axis.normalize();

        Vec3 up = new Vec3(0, 1, 0);
        Vec3 right = up.cross(axis);
        if (right.lengthSqr() < 1e-6) right = new Vec3(1, 0, 0);
        right = right.normalize();
        Vec3 up2 = axis.cross(right).normalize();

        float phase = (tickCount + getId() * 3) * 0.90f;
        float snakeAmp = (getState() == STATE_STRIKE)
            ? (strikeTimer >= 21 ? 1.3f : strikeTimer >= 13 ? 0.35f : strikeTimer >= 7 ? 0.10f : 0.30f)
            : 0.14f;

        for (int i = 1; i < SEGMENTS - 1; i++) {
            float t = i / (float) (SEGMENTS - 1);
            Vec3 linear = base.add(tipPos.subtract(base).scale(t));

            float bodyBend = (float) Math.sin(Math.PI * t) * length * 0.08f;
            Vec3 p = linear.add(up2.scale(bodyBend * 0.30f));

            float w1 = (float) Math.sin(phase + t * 10f) * snakeAmp;
            float w2 = (float) Math.cos(phase * 0.8f + t * 8f) * snakeAmp * 0.55f;
            float tipMul = (float) Math.sin(Math.PI * t);

            p = p.add(right.scale(w1 * 0.18f * tipMul));
            p = p.add(up2.scale(w2 * 0.14f * tipMul));

            if (getState() == STATE_IDLE) p = p.add(0, -(float) Math.sin(Math.PI * t) * 0.05f, 0);

            p = pushOutOfSolid(p);
            segments[i] = segments[i].add(p.subtract(segments[i]).scale(0.28)); // меньше шатает
        }
    }

    private boolean canSee(Vec3 from, Vec3 to) {
        BlockHitResult hit = level().clip(new ClipContext(from, to, ClipContext.Block.COLLIDER, ClipContext.Fluid.NONE, this));
        return hit.getType() == HitResult.Type.MISS || hit.getLocation().distanceTo(to) < 0.6;
    }

    private Vec3 pushOutOfSolid(Vec3 p) {
        BlockPos bp = BlockPos.containing(p);
        for (int i = 0; i < 6; i++) {
            if (!level().getBlockState(bp).isSolid()) break;
            p = p.add(0, 0.35, 0);
            bp = BlockPos.containing(p);
        }
        return p;
    }

    /**
     * НОВАЯ idle-поза:
     * - сильно назад
     * - чуть в стороны
     * - по рядам вниз
     * - лёгкое покачивание
     */
    private Vec3 idleTarget(Player owner, Vec3 base) {
        int idx = getIndex();
        int row = idx / 2;
        float side = (idx % 2 == 0) ? -1f : 1f;

        float scale = owner.getScale();

        // базовый угол: сильнее назад, не юбка
        float yaw = owner.yBodyRot;
        double baseAngle = Math.toRadians(yaw + 180 + side * (28 + row * 8));

        // чем ниже ряд, тем дальше назад
        double backLen = (1.8 + row * 0.45) * scale;
        double sideLen = (0.55 + row * 0.10) * side * scale;

        // назад от спины
        double x = Math.sin(baseAngle) * backLen + sideLen * Math.cos(Math.toRadians(yaw));
        double z = Math.cos(baseAngle) * backLen - sideLen * Math.sin(Math.toRadians(yaw));

        // высота рядов
        double y = (0.15 - row * 0.25) * scale;

        // живые покачивания
        double sway = Math.sin((tickCount + idx * 11) * 0.08) * 0.18 * scale;
        double lift = Math.cos((tickCount + idx * 7) * 0.06) * 0.08 * scale;

        Vec3 t = base.add(x + sway * side, y + lift, z);

        // не даём уходить в тело: немного ещё назад
        Vec3 backDir = owner.getLookAngle().scale(-0.35 * scale);
        t = t.add(backDir.x, 0, backDir.z);

        t = new Vec3(t.x, Math.max(t.y, base.y - 0.2 * scale), t.z);
        return pushOutOfSolid(t);
    }

    static Vec3 getBaseFromOwner(Player owner, Vec3 off) {
        Vec3 pos = owner.position().add(0, owner.getBbHeight() * 0.63, 0);
        double yaw = Math.toRadians(owner.yBodyRot);
        Vec3 forward = new Vec3(-Math.sin(yaw), 0, Math.cos(yaw));
        Vec3 right = new Vec3(forward.z, 0, -forward.x);
        float s = owner.getScale();
        return pos.add(right.scale(off.x * s)).add(0, off.y * s, 0).add(forward.scale(off.z * s));
    }

    private static Vec3 lerpVec(Vec3 a, Vec3 b, double t) {
        return new Vec3(Mth.lerp(t, a.x, b.x), Mth.lerp(t, a.y, b.y), Mth.lerp(t, a.z, b.z));
    }

    /**
     * Новые базовые точки крепления:
     * сильнее на спине и назад
     */
    private Vec3 calculateBaseOffset(int index, int total) {
        int row = index / 2;
        float side = (index % 2 == 0) ? -1f : 1f;

        return new Vec3(
            (0.18 + row * 0.04) * side,
            -row * 0.06,
            -0.32 - row * 0.04
        );
    }

    @Override
    protected AABB makeBoundingBox() {
        Vec3 p = position();
        return new AABB(p.x - 0.12, p.y - 0.12, p.z - 0.12, p.x + 0.12, p.y + 0.12, p.z + 0.12);
    }

    @Override public boolean isPickable() { return false; }
    @Override public boolean isPushable() { return false; }

    @Override
    public boolean hurt(DamageSource source, float amount) {
        if (isInvulnerableTo(source)) return false;
        Player owner = getOwner();
        if (owner == null) return false;

        releaseAnchor();

        double hp = AbyssTentaclePersistent.getHp(owner, getIndex()) - amount;
        if (hp <= 0) {
            AbyssTentaclePersistent.setHp(owner, getIndex(), 0);
            discard();
        } else {
            AbyssTentaclePersistent.setHp(owner, getIndex(), hp);
        }
        return true;
    }

    @Override
    protected void readAdditionalSaveData(CompoundTag tag) {
        if (tag.hasUUID("Owner")) ownerUUID = tag.getUUID("Owner");
        entityData.set(INDEX, tag.getInt("Index"));
        baseOffset = new Vec3(tag.getDouble("OffX"), tag.getDouble("OffY"), tag.getDouble("OffZ"));
        if (tag.contains("ZoneY")) zone = new int[]{tag.getInt("ZoneY"), tag.getInt("ZoneX"), tag.getInt("ZoneZ")};
    }

    @Override
    protected void addAdditionalSaveData(CompoundTag tag) {
        if (ownerUUID != null) tag.putUUID("Owner", ownerUUID);
        tag.putInt("Index", getIndex());
        tag.putDouble("OffX", baseOffset.x);
        tag.putDouble("OffY", baseOffset.y);
        tag.putDouble("OffZ", baseOffset.z);
        tag.putInt("ZoneY", zone[0]);
        tag.putInt("ZoneX", zone[1]);
        tag.putInt("ZoneZ", zone[2]);
    }
}