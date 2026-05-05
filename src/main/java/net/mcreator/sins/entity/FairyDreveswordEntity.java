package net.mcreator.sins.entity;

import com.lowdragmc.photon.client.fx.EntityEffectExecutor;
import com.lowdragmc.photon.command.EntityEffectCommand;
import com.lowdragmc.photon.command.RemoveEntityEffectCommand;
import net.minecraft.commands.arguments.EntityAnchorArgument;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.damagesource.DamageSource;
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
import net.neoforged.neoforge.network.PacketDistributor;
import software.bernie.geckolib.animatable.GeoEntity;
import software.bernie.geckolib.animatable.instance.AnimatableInstanceCache;
import software.bernie.geckolib.animation.AnimatableManager;
import software.bernie.geckolib.animation.AnimationController;
import software.bernie.geckolib.animation.RawAnimation;
import software.bernie.geckolib.util.GeckoLibUtil;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class FairyDreveswordEntity extends PathfinderMob implements GeoEntity {
    public static final int MODE_IDLE = 0;
    public static final int MODE_THROW = 1;
    public static final int MODE_SPIN = 2;
    public static final int MODE_FRONT = 3;
    public static final int MODE_FOLLOW = 4;
    public static final int MODE_RETURN = 5;
    public static final int MODE_SPIN_FORM = 6;
    public static final int MODE_DEFENSE = 7;
    public static final int MODE_BROKEN = 8;
    public static final int MODE_PIERCE = 9;

    public static final int FORM_NORMAL = 0;
    public static final int FORM_SHARD = 1;

    private static final EntityDataAccessor<Integer> DATA_MODE = SynchedEntityData.defineId(FairyDreveswordEntity.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Integer> DATA_FORM = SynchedEntityData.defineId(FairyDreveswordEntity.class, EntityDataSerializers.INT);

    private static final double LERP_SPEED     = 0.12;
    private static final double THROW_SPEED    = 2.6;
    private static final double PIERCE_SPEED   = 4.0;
    private static final double FRONT_SPEED    = 4.8;
    private static final double SPIN_RADIUS    = 2.1;
    private static final double COMMAND_ZONE   = 64.0;
    private static final double THROW_MAX_RNG  = 32.0;
    private static final double WALL_CHECK     = 0.5;

    private static final int THROW_TICKS     = 100;
    private static final int PIERCE_TICKS    = 120;
    private static final int FRONT_WINDUP    = 6;
    private static final int FRONT_DASH      = 12;
    private static final int SPIN_TICKS      = 70;
    private static final int DEFENSE_TICKS   = 60;
    private static final int SPIN_FORM_TICKS = 20;
    private static final int HIT_CD          = 5;
    private static final int DEFENSE_ACT_CD  = 3;

    private final AnimatableInstanceCache cache = GeckoLibUtil.createInstanceCache(this);
    private UUID ownerUuid, lockTargetUuid, grabbedUuid;
    private int life, hitCooldown, defenseActCd;
    private double orbitAngle;
    private Vec3 throwOrigin = Vec3.ZERO;
    private Vec3 currentVelocity = Vec3.ZERO;
    private Vec3 targetVelocity = Vec3.ZERO;
    private Vec3 prevPos;
    private final List<UUID> shardUuids = new ArrayList<>();

    private static final ResourceLocation FX_THROW        = ResourceLocation.parse("photon:drevespear_throw");
    private static final ResourceLocation FX_FRONT_SWING  = ResourceLocation.parse("photon:drevespear_front_swing");
    private static final ResourceLocation FX_FRONT_ATTACK = ResourceLocation.parse("photon:drevespear_front_attack");
    private static final ResourceLocation FX_SPIN         = ResourceLocation.parse("photon:drevespear_spin");
    private static final ResourceLocation FX_DEFENCE      = ResourceLocation.parse("photon:drevespear_defence");
    private static final ResourceLocation FX_RETURN       = ResourceLocation.parse("photon:drevespear_return");
    private static final ResourceLocation FX_LOCK         = ResourceLocation.parse("photon:drevespear_lock");
    private static final ResourceLocation FX_PIERCE       = ResourceLocation.parse("photon:drevespear_pierce");
    private static final ResourceLocation FX_SPLIT        = ResourceLocation.parse("photon:drevespear_split");
    private static final ResourceLocation FX_SHIFT_FORM   = ResourceLocation.parse("photon:drevespear_shift_form");

    public FairyDreveswordEntity(EntityType<? extends FairyDreveswordEntity> type, Level level) {
        super(type, level);
        setNoGravity(true);
        setNoAi(true);
        xpReward = 0;
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Monster.createMonsterAttributes()
            .add(Attributes.MAX_HEALTH, 200.0)
            .add(Attributes.MOVEMENT_SPEED, 1.0)
            .add(Attributes.KNOCKBACK_RESISTANCE, 1.0)
            .add(Attributes.ATTACK_DAMAGE, 1.0)
            .add(Attributes.FOLLOW_RANGE, 64.0);
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder b) {
        super.defineSynchedData(b);
        b.define(DATA_MODE, MODE_IDLE);
        b.define(DATA_FORM, FORM_NORMAL);
    }

    @Override protected void registerGoals() {}
    @Override public boolean isPickable() { return false; }
    @Override public boolean isPushable() { return false; }
    @Override public boolean canCollideWith(Entity e) { return false; }
    @Override public boolean canBeCollidedWith() { return false; }

    public void setOwner(Player p) { ownerUuid = p != null ? p.getUUID() : null; }
    public Player getOwnerPlayer() {
        if (ownerUuid == null || !(level() instanceof ServerLevel sl)) return null;
        return sl.getEntity(ownerUuid) instanceof Player p ? p : null;
    }
    public void setLockedTarget(LivingEntity t) { lockTargetUuid = t != null ? t.getUUID() : null; }
    public void clearLockedTarget() { lockTargetUuid = null; }
    public LivingEntity getLockedTarget() {
        if (lockTargetUuid == null || !(level() instanceof ServerLevel sl)) return null;
        return sl.getEntity(lockTargetUuid) instanceof LivingEntity le && le.isAlive() ? le : null;
    }
    public int getMode() { return entityData.get(DATA_MODE); }

    public void setMode(int mode) {
        entityData.set(DATA_MODE, mode);
        life = 0;
        hitCooldown = 0;
        defenseActCd = 0;
        if (mode == MODE_THROW || mode == MODE_PIERCE) throwOrigin = position();
        if (mode == MODE_FOLLOW || mode == MODE_SPIN || mode == MODE_DEFENSE) orbitAngle = 0;
        grabbedUuid = null;
    }

    public int getForm() { return entityData.get(DATA_FORM); }
    public void setForm(int form) { entityData.set(DATA_FORM, form); }
    public boolean isShardForm() { return getForm() == FORM_SHARD; }

    public void markCommand() {}

    private void applySmoothPhysics() {
        currentVelocity = currentVelocity.lerp(targetVelocity, LERP_SPEED);
        if (currentVelocity.lengthSqr() > 1e-6) {
            setDeltaMovement(currentVelocity);
            move(MoverType.SELF, currentVelocity);
            Vec3 vel = currentVelocity;
            if (vel.lengthSqr() > 1e-6) {
                float yaw = (float) Math.toDegrees(Math.atan2(vel.x, vel.z));
                setYRot(yaw); setYBodyRot(yaw); setYHeadRot(yaw);
            }
        }
    }

    private void photonPlay(ResourceLocation fx) {
        if (fx == null || level().isClientSide()) return;
        var cmd = new EntityEffectCommand();
        cmd.setLocation(fx); cmd.setEntities(List.of(this));
        cmd.setOffset(Vec3.ZERO); cmd.setRotation(Vec3.ZERO);
        cmd.setScale(new Vec3(1, 1, 1)); cmd.setDelay(0);
        cmd.setForcedDeath(false); cmd.setAllowMulti(false);
        cmd.setAutoRotate(EntityEffectExecutor.AutoRotate.XROT);
        PacketDistributor.sendToAllPlayers(cmd);
    }

    private void photonRemoveAll() {
        if (level().isClientSide()) return;
        var cmd = new RemoveEntityEffectCommand();
        cmd.setEntities(List.of(this)); cmd.setForce(false); cmd.setLocation(null);
        PacketDistributor.sendToAllPlayers(cmd);
    }

    public void beginMode(int mode, Vec3 aimDir) {
        setMode(mode);
        photonRemoveAll();
        if (aimDir != null && aimDir.lengthSqr() > 1e-12) {
            currentVelocity = aimDir.normalize().scale(0.5);
        }
        switch (mode) {
            case MODE_THROW     -> photonPlay(FX_THROW);
            case MODE_PIERCE    -> photonPlay(FX_PIERCE);
            case MODE_FRONT     -> photonPlay(FX_FRONT_SWING);
            case MODE_SPIN      -> photonPlay(FX_SPIN);
            case MODE_DEFENSE   -> photonPlay(FX_DEFENCE);
            case MODE_RETURN    -> photonPlay(FX_RETURN);
            case MODE_FOLLOW    -> photonPlay(FX_LOCK);
            case MODE_SPIN_FORM -> photonPlay(FX_SHIFT_FORM);
            default -> {}
        }
    }

    @Override
    public void tick() {
        prevPos = position();
        super.tick();
        life++;
        if (hitCooldown > 0) hitCooldown--;
        if (defenseActCd > 0) defenseActCd--;
        this.noPhysics = true;
        if (level().isClientSide()) return;

        Player owner = getOwnerPlayer();
        if (owner == null || !owner.isAlive()) { discardWithShards(); return; }

        if (position().distanceToSqr(owner.position()) > COMMAND_ZONE * COMMAND_ZONE) {
            beginMode(MODE_RETURN, owner.getLookAngle());
        }

        switch (getMode()) {
            case MODE_IDLE      -> tickIdle(owner);
            case MODE_THROW     -> tickThrow();
            case MODE_PIERCE    -> tickPierce();
            case MODE_FOLLOW    -> tickFollow(owner);
            case MODE_FRONT     -> tickFront();
            case MODE_SPIN      -> tickSpin(owner);
            case MODE_DEFENSE   -> tickDefense(owner);
            case MODE_RETURN    -> tickReturn(owner);
            case MODE_SPIN_FORM -> tickSpinForm(owner);
            default             -> tickIdle(owner);
        }
    }

    private void tickIdle(Player owner) {
        orbitAngle += 0.06;
        Vec3 look = owner.getLookAngle().normalize();
        Vec3 right = new Vec3(look.z, 0, -look.x).normalize();
        Vec3 target = owner.position().add(
            right.x * 1.3 * Math.cos(orbitAngle),
            1.4 + 0.3 * Math.sin(orbitAngle * 0.7),
            right.z * 1.3 * Math.sin(orbitAngle)
        );
        targetVelocity = target.subtract(position()).scale(0.08);
        applySmoothPhysics();
    }

    private void tickThrow() {
        if (throwOrigin.distanceToSqr(position()) > THROW_MAX_RNG * THROW_MAX_RNG || checkWallCollision()) {
            finishAttack(); return;
        }
        targetVelocity = targetVelocity.normalize().scale(THROW_SPEED);
        applySmoothPhysics();
        if (life > 1 && hitCooldown <= 0) {
            List<LivingEntity> hits = collectSweptTargets(1.45);
            if (!hits.isEmpty()) { damageTargets(hits, 7.5f); return; }
        }
        if (life >= THROW_TICKS) finishAttack();
    }

    private void tickPierce() {
        if (throwOrigin.distanceToSqr(position()) > THROW_MAX_RNG * THROW_MAX_RNG || checkWallCollision()) {
            releaseGrab(); finishAttack(); return;
        }
        targetVelocity = targetVelocity.normalize().scale(PIERCE_SPEED);
        applySmoothPhysics();
        dragGrabbed();
        if (life > 1 && hitCooldown <= 0) {
            List<LivingEntity> hits = collectSweptTargets(1.55);
            if (!hits.isEmpty()) {
                damageTargets(hits, 8.5f);
                if (grabbedUuid == null && !hits.isEmpty()) grabEntity(hits.get(0));
            }
        }
        if (life >= PIERCE_TICKS) { releaseGrab(); finishAttack(); }
    }

    private void tickFront() {
        if (life < FRONT_WINDUP) {
            Player owner = getOwnerPlayer();
            if (owner != null) {
                Vec3 target = owner.position().add(owner.getLookAngle().scale(1.0)).add(0, 1.4, 0);
                targetVelocity = target.subtract(position()).scale(0.1);
                applySmoothPhysics();
            }
            return;
        }
        if (life == FRONT_WINDUP) {
            targetVelocity = targetVelocity.normalize().scale(FRONT_SPEED);
            photonRemoveAll();
            photonPlay(FX_FRONT_ATTACK);
        }
        if (checkWallCollision()) { finishAttack(); return; }
        applySmoothPhysics();
        damageSwept(1.45, 9.5f);
        if (life >= FRONT_DASH) finishAttack();
    }

    private void tickFollow(Player owner) {
        LivingEntity target = getLockedTarget();
        if (target == null || !target.isAlive()) { clearLockedTarget(); beginMode(MODE_IDLE, owner.getLookAngle()); return; }
        if (position().distanceToSqr(target.position()) > 256.0) { beginMode(MODE_RETURN, owner.getLookAngle()); return; }
        orbitAngle += 0.08;
        Vec3 orbitPos = target.position().add(
            Math.cos(orbitAngle) * 1.35,
            target.getBbHeight() * 0.55 + 0.3 * Math.sin(orbitAngle),
            Math.sin(orbitAngle) * 1.35
        );
        targetVelocity = orbitPos.subtract(position()).scale(0.08);
        applySmoothPhysics();
        lookAt(EntityAnchorArgument.Anchor.EYES, target.getEyePosition());
    }

    private void tickSpin(Player owner) {
        orbitAngle += 0.12;
        Vec3 orbitPos = owner.position().add(
            Math.cos(orbitAngle) * SPIN_RADIUS,
            1.3 + 0.4 * Math.sin(orbitAngle * 0.8),
            Math.sin(orbitAngle) * SPIN_RADIUS
        );
        targetVelocity = orbitPos.subtract(position()).scale(0.1);
        applySmoothPhysics();
        damageSwept(SPIN_RADIUS, 6.5f);
        if (life >= SPIN_TICKS) finishAttack();
    }

    private void tickDefense(Player owner) {
        Vec3 target = owner.position().add(owner.getLookAngle().scale(1.45)).add(0, 1.3, 0);
        targetVelocity = target.subtract(position()).scale(0.1);
        applySmoothPhysics();
        lookAt(EntityAnchorArgument.Anchor.EYES, owner.getEyePosition().add(owner.getLookAngle().scale(4)));
        if (defenseActCd <= 0) {
            defenseActCd = DEFENSE_ACT_CD;
            deflectProjectiles(owner, 2.3);
            knockbackMobs(owner, 3.0, 1.8, 3.0f);
        }
        if (life >= DEFENSE_TICKS) finishAttack();
    }

    private void tickReturn(Player owner) {
        Vec3 tgt = owner.position().add(0, 1.4, 0);
        Vec3 toTgt = tgt.subtract(position());
        double dist = toTgt.length();
        if (dist > 1.5) {
            targetVelocity = toTgt.normalize().scale(3.0);
            applySmoothPhysics();
        } else if (dist < 0.8) {
            beginMode(MODE_FOLLOW, owner.getLookAngle());
        } else {
            targetVelocity = toTgt.scale(0.08);
            applySmoothPhysics();
        }
    }

    private void tickSpinForm(Player owner) {
        Vec3 hover = owner.position().add(0, 1.4, 0).add(owner.getLookAngle().scale(1.0));
        targetVelocity = hover.subtract(position()).scale(0.08);
        applySmoothPhysics();
        if (life >= SPIN_FORM_TICKS) {
            if (getForm() == FORM_NORMAL) {
                setForm(FORM_SHARD);
                spawnShards(owner);
            } else {
                recallShardsAndGoNormal();
            }
            beginMode(MODE_FOLLOW, owner.getLookAngle());
        }
    }

    private void finishAttack() {
        LivingEntity target = getLockedTarget();
        Player owner = getOwnerPlayer();
        if (owner == null) return;
        if (target != null && target.isAlive()) {
            beginMode(MODE_FOLLOW, owner.getLookAngle());
        } else {
            beginMode(MODE_FOLLOW, owner.getLookAngle());
        }
    }

    private void spawnShards(Player owner) {
        if (level().isClientSide()) return;
        shardUuids.clear();
        int count = 12;
        for (int i = 0; i < count; i++) {
            FairyDreveswordShardEntity sh = new FairyDreveswordShardEntity(SinsCustomEntities.FAIRY_SPEAR_SHARD.get(), level());
            sh.setOwner(owner); sh.setIndex(i); sh.setTotalCount(count);
            sh.setPos(position().x, position().y, position().z);
            sh.setForm(FairyDreveswordShardEntity.FORM_ORBIT);
            sh.setOrbitAnchor(position());
            sh.setMoveDir(targetVelocity.normalize());
            level().addFreshEntity(sh);
            shardUuids.add(sh.getUUID());
        }
        photonPlay(FX_SPLIT);
    }

    public void recallShardsAndGoNormal() {
        if (level() instanceof ServerLevel sl) {
            for (UUID id : shardUuids) if (sl.getEntity(id) instanceof FairyDreveswordShardEntity sh) sh.discard();
        }
        shardUuids.clear(); setForm(FORM_NORMAL);
    }

    public void discardWithShards() {
        if (level() instanceof ServerLevel sl) {
            for (UUID id : shardUuids) if (sl.getEntity(id) instanceof FairyDreveswordShardEntity sh) sh.discard();
        }
        shardUuids.clear(); discard();
    }

    private void grabEntity(LivingEntity e) { grabbedUuid = e.getUUID(); }
    private void releaseGrab() { grabbedUuid = null; }
    private void dragGrabbed() {
        if (grabbedUuid == null || !(level() instanceof ServerLevel sl)) return;
        if (sl.getEntity(grabbedUuid) instanceof LivingEntity le && le.isAlive()) {
            Vec3 ahead = position().add(targetVelocity.normalize().scale(0.8)).add(0, 0.3, 0);
            le.teleportTo(ahead.x, ahead.y, ahead.z);
            le.setDeltaMovement(targetVelocity.scale(0.5));
            le.hurtMarked = true;
        } else releaseGrab();
    }

    private boolean checkWallCollision() {
        Vec3 vel = getDeltaMovement(); if (vel.lengthSqr() < 1e-6) return false;
        Vec3 step = vel.normalize().scale(WALL_CHECK); int steps = (int)(vel.length() / WALL_CHECK) + 1; Vec3 c = position();
        for (int i = 0; i < steps; i++) { c = c.add(step); BlockPos bp = BlockPos.containing(c); VoxelShape s = level().getBlockState(bp).getCollisionShape(level(), bp); if (!s.isEmpty() && s.bounds().move(bp).distanceToSqr(c) < 0.2 * 0.2) return true; }
        return false;
    }

    private List<LivingEntity> collectSweptTargets(double radius) {
        Player owner = getOwnerPlayer();
        if (owner == null) return List.of();
        Vec3 from = prevPos != null ? prevPos.add(0, getBbHeight() * 0.5, 0) : position().add(0, getBbHeight() * 0.5, 0);
        Vec3 to = position().add(0, getBbHeight() * 0.5, 0);
        AABB scan = new AABB(from, to).inflate(radius + 1.0);
        return level().getEntitiesOfClass(LivingEntity.class, scan, e -> e != owner && e != this && e.isAlive() && !e.isSpectator() && !(e instanceof FairyDreveswordShardEntity));
    }

    private boolean damageTargets(List<LivingEntity> targets, float dmg) {
        if (targets.isEmpty()) return false;
        Player owner = getOwnerPlayer(); if (owner == null) return false;
        boolean hit = false;
        for (LivingEntity e : targets) if (e.hurt(owner.damageSources().playerAttack(owner), dmg)) hit = true;
        if (hit) hitCooldown = HIT_CD; return hit;
    }
    private boolean damageSwept(double r, float dmg) { if (hitCooldown > 0) return false; return damageTargets(collectSweptTargets(r), dmg); }

    private void knockbackMobs(Player owner, double range, double force, float dmg) {
        AABB box = getBoundingBox().inflate(range);
        List<LivingEntity> list = level().getEntitiesOfClass(LivingEntity.class, box, e -> e != owner && e != this && e.isAlive() && !e.isSpectator());
        for (LivingEntity mob : list) {
            Vec3 away = mob.position().subtract(position());
            if (away.lengthSqr() < 1e-6) away = owner.getLookAngle();
            mob.setDeltaMovement(away.normalize().scale(force).add(0, 0.3, 0)); mob.hurtMarked = true;
            if (hitCooldown <= 0) mob.hurt(owner.damageSources().playerAttack(owner), dmg);
        }
        if (!list.isEmpty() && hitCooldown <= 0) hitCooldown = HIT_CD;
    }

    private void deflectProjectiles(Player owner, double radius) {
        for (Projectile proj : level().getEntitiesOfClass(Projectile.class, getBoundingBox().inflate(radius), Projectile::isAlive)) {
            if (proj.getOwner() == owner) continue;
            Vec3 fromOwner = proj.position().subtract(owner.position());
            if (fromOwner.lengthSqr() < 1e-12) fromOwner = owner.getLookAngle();
            proj.setOwner(owner); proj.setDeltaMovement(fromOwner.normalize().scale(Math.max(0.7, proj.getDeltaMovement().length())));
        }
    }

    @Override public boolean hurt(DamageSource src, float amount) { return !level().isClientSide(); }

    @Override
    public void readAdditionalSaveData(CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        if (tag.hasUUID("Owner")) ownerUuid = tag.getUUID("Owner");
        if (tag.hasUUID("LockTarget")) lockTargetUuid = tag.getUUID("LockTarget");
        if (tag.hasUUID("Grabbed")) grabbedUuid = tag.getUUID("Grabbed");
        life = tag.getInt("Life"); hitCooldown = tag.getInt("HitCooldown"); orbitAngle = tag.getDouble("Orbit");
        setMode(tag.getInt("Mode")); setForm(tag.getInt("Form"));
        currentVelocity = new Vec3(tag.getDouble("DirX"), tag.getDouble("DirY"), tag.getDouble("DirZ"));
        targetVelocity = currentVelocity;
    }

    @Override
    public void addAdditionalSaveData(CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        if (ownerUuid != null) tag.putUUID("Owner", ownerUuid);
        if (lockTargetUuid != null) tag.putUUID("LockTarget", lockTargetUuid);
        if (grabbedUuid != null) tag.putUUID("Grabbed", grabbedUuid);
        tag.putInt("Life", life); tag.putInt("HitCooldown", hitCooldown); tag.putDouble("Orbit", orbitAngle);
        tag.putInt("Mode", getMode()); tag.putInt("Form", getForm());
        tag.putDouble("DirX", currentVelocity.x); tag.putDouble("DirY", currentVelocity.y); tag.putDouble("DirZ", currentVelocity.z);
    }

    @Override
    public void registerControllers(AnimatableManager.ControllerRegistrar ctr) {
        ctr.add(new AnimationController<>(this, "drevesword_ctrl", 0, state -> switch (getMode()) {
            case MODE_FRONT -> { if (life < FRONT_WINDUP) yield state.setAndContinue(RawAnimation.begin().thenLoop("idle")); yield state.setAndContinue(RawAnimation.begin().thenPlay("Attack")); }
            case MODE_SPIN_FORM -> state.setAndContinue(RawAnimation.begin().thenPlay("Spin"));
            case MODE_SPIN -> state.setAndContinue(RawAnimation.begin().thenLoop("SpinWheel"));
            case MODE_DEFENSE -> state.setAndContinue(RawAnimation.begin().thenLoop("SpinWheelDefence"));
            default -> state.setAndContinue(RawAnimation.begin().thenLoop("idle"));
        }));
    }

    @Override public AnimatableInstanceCache getAnimatableInstanceCache() { return cache; }
}