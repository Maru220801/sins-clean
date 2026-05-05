package net.mcreator.sins.entity;

import com.lowdragmc.photon.client.fx.EntityEffectExecutor;
import com.lowdragmc.photon.command.BlockEffectCommand;
import com.lowdragmc.photon.command.EntityEffectCommand;
import net.mcreator.sins.procedures.PurpleFlameEffectsManager;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.entity.projectile.ProjectileUtil;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.network.PacketDistributor;

import java.util.List;

public class SupernovaProjectileEntity extends Projectile {

    private static final double HOVER_HEIGHT = 2.25;
    private static final double HOVER_RISE_WHILE_GROWING = 1.15;
    private static final double FLY_SPEED = 0.65;
    private static final int MAX_FLY_LIFETIME = 90;
    private static final int FX_TICK_RATE = 1;
    private static final float SCALE_MIN = 0.1f;
    private static final float SCALE_NORMAL_MAX = 1.0f;
    private static final float SCALE_OVERCHARGE_MAX = 3.0f;

    private static final int STATE_CHARGING = 0;
    private static final int STATE_FLYING = 1;

    private static final EntityDataAccessor<Integer> STATE =
        SynchedEntityData.defineId(SupernovaProjectileEntity.class, EntityDataSerializers.INT);

    private static final EntityDataAccessor<Integer> CHARGE_TICKS =
        SynchedEntityData.defineId(SupernovaProjectileEntity.class, EntityDataSerializers.INT);

    private static final EntityDataAccessor<Integer> MAX_CHARGE_TICKS =
        SynchedEntityData.defineId(SupernovaProjectileEntity.class, EntityDataSerializers.INT);

    private static final EntityDataAccessor<Float> BASE_DAMAGE =
        SynchedEntityData.defineId(SupernovaProjectileEntity.class, EntityDataSerializers.FLOAT);

    private static final EntityDataAccessor<Float> EXTRA_DAMAGE =
        SynchedEntityData.defineId(SupernovaProjectileEntity.class, EntityDataSerializers.FLOAT);

    private static final EntityDataAccessor<Float> BASE_RADIUS =
        SynchedEntityData.defineId(SupernovaProjectileEntity.class, EntityDataSerializers.FLOAT);

    private static final EntityDataAccessor<Float> EXTRA_RADIUS =
        SynchedEntityData.defineId(SupernovaProjectileEntity.class, EntityDataSerializers.FLOAT);

    private static final ResourceLocation FX_CHARGE = ResourceLocation.parse("photon:supernova_sphere");
    private static final ResourceLocation FX_BLAST = ResourceLocation.parse("photon:supernova_blast");

    private int flyLife = 0;

    public SupernovaProjectileEntity(EntityType<? extends SupernovaProjectileEntity> type, Level level) {
        super(type, level);
    }

    public SupernovaProjectileEntity(Level level, LivingEntity owner,
                                     int maxChargeTicks,
                                     float baseDamage, float extraDamage,
                                     float baseRadius, float extraRadius) {
        this(SinsCustomEntities.SUPERNOVA.get(), level);
        setOwner(owner);

        entityData.set(STATE, STATE_CHARGING);
        entityData.set(CHARGE_TICKS, 0);
        entityData.set(MAX_CHARGE_TICKS, Math.max(1, maxChargeTicks));

        entityData.set(BASE_DAMAGE, baseDamage);
        entityData.set(EXTRA_DAMAGE, extraDamage);
        entityData.set(BASE_RADIUS, baseRadius);
        entityData.set(EXTRA_RADIUS, extraRadius);

        setDeltaMovement(Vec3.ZERO);
        updateChargePosition(owner);
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {
        builder.define(STATE, STATE_CHARGING);
        builder.define(CHARGE_TICKS, 0);
        builder.define(MAX_CHARGE_TICKS, 60);

        builder.define(BASE_DAMAGE, 20f);
        builder.define(EXTRA_DAMAGE, 60f);

        builder.define(BASE_RADIUS, 5f);
        builder.define(EXTRA_RADIUS, 8f);
    }

    public boolean isCharging() {
        return entityData.get(STATE) == STATE_CHARGING;
    }

    public void setChargeTicks(int ticks) {
        entityData.set(CHARGE_TICKS, Math.max(0, ticks));
    }

    public void launch(Vec3 dir) {
        if (level().isClientSide) return;
        if (!isCharging()) return;

        entityData.set(STATE, STATE_FLYING);
        Vec3 launchDir = dir.lengthSqr() > 0.0001 ? dir.normalize() : new Vec3(0, 0, 1);
        setDeltaMovement(launchDir.scale(FLY_SPEED));
        flyLife = 0;
    }

    @Override
    public void tick() {
        super.tick();
        if (level().isClientSide) return;

        LivingEntity owner = (getOwner() instanceof LivingEntity le) ? le : null;
        if (owner == null || !owner.isAlive()) {
            discard();
            return;
        }

        if (isCharging()) {
            updateChargePosition(owner);

            float sc = getChargeScale();
            // During charge we expose hold/scale to collision manager.
            this.getPersistentData().putInt("HoldTicks", entityData.get(CHARGE_TICKS));
            this.getPersistentData().putDouble("CollisionBaseRadius", 0.45);
            this.getPersistentData().putDouble("CollisionVisualScale", Math.max(0.8, sc));
            this.getPersistentData().putDouble("CollisionPowerCoef", 1.08);
            this.getPersistentData().putDouble("CollisionVirtualRadius", 0.90 + sc * 0.85);
            this.getPersistentData().putDouble("CollisionMaxHP", 260.0 + sc * 70.0);

            if (tickCount % FX_TICK_RATE == 0) {
                sendChargeFx(FX_CHARGE, this, Vec3.ZERO, new Vec3(sc, sc, sc));
            }
            return;
        }

        flyLife++;
        if (flyLife > MAX_FLY_LIFETIME) {
            detonate();
            return;
        }

        // In flight keep scale-aware virtual radius.
        this.getPersistentData().putInt("HoldTicks", entityData.get(CHARGE_TICKS));
        this.getPersistentData().putDouble("CollisionBaseRadius", 0.55);
        float flightScale = Math.max(1.0f, getChargeScale());
        this.getPersistentData().putDouble("CollisionVisualScale", flightScale);
        this.getPersistentData().putDouble("CollisionVirtualRadius", 1.10 + flightScale * 0.90);
        this.getPersistentData().putDouble("CollisionMaxHP", 280.0 + flightScale * 80.0);

        HitResult hit = ProjectileUtil.getHitResultOnMoveVector(this, this::canHitEntity);
        if (hit.getType() == HitResult.Type.BLOCK || hit.getType() == HitResult.Type.ENTITY) {
            detonate();
            return;
        }

        Vec3 m = getDeltaMovement();
        setPos(getX() + m.x, getY() + m.y, getZ() + m.z);

        if (tickCount % FX_TICK_RATE == 0) {
            float sc = getChargeScale();
            sendChargeFx(FX_CHARGE, this, Vec3.ZERO, new Vec3(sc, sc, sc));
        }
    }

    private void updateChargePosition(LivingEntity owner) {
        Vec3 p = owner.position();
        float grow = getChargeScale();
        float rise01 = Math.max(0f, (grow - SCALE_MIN) / (SCALE_OVERCHARGE_MAX - SCALE_MIN));
        double rise = HOVER_RISE_WHILE_GROWING * rise01;
        setPos(p.x, owner.getY() + owner.getBbHeight() + HOVER_HEIGHT + rise, p.z);
    }

    private float charge01() {
        int c = entityData.get(CHARGE_TICKS);
        int max = Math.max(1, entityData.get(MAX_CHARGE_TICKS));
        return Math.min(1f, c / (float) max);
    }

    private float overcharge01() {
        int c = entityData.get(CHARGE_TICKS);
        int max = Math.max(1, entityData.get(MAX_CHARGE_TICKS));
        if (c <= max) return 0f;
        return Math.min(1f, (c - max) / (float) max);
    }

    private float getChargeScale() {
        float normal = charge01();
        if (normal < 1f) {
            return SCALE_MIN + (SCALE_NORMAL_MAX - SCALE_MIN) * normal;
        }
        float over = overcharge01();
        return SCALE_NORMAL_MAX + (SCALE_OVERCHARGE_MAX - SCALE_NORMAL_MAX) * over;
    }

    private void detonate() {
        if (!(level() instanceof ServerLevel serverLevel)) {
            discard();
            return;
        }

        Vec3 pos = position();
        float t = charge01();

        float damage = entityData.get(BASE_DAMAGE) + entityData.get(EXTRA_DAMAGE) * t;
        float radius = entityData.get(BASE_RADIUS) + entityData.get(EXTRA_RADIUS) * t;

        BlockPos bp = blockPosition();
        BlockEffectCommand bcmd = new BlockEffectCommand();
        bcmd.setLocation(FX_BLAST);
        bcmd.setPos(bp);
        bcmd.setOffset(Vec3.ZERO);
        bcmd.setRotation(Vec3.ZERO);
        bcmd.setScale(new Vec3(radius / 5f, radius / 5f, radius / 5f));
        bcmd.setDelay(0);
        bcmd.setForcedDeath(false);
        bcmd.setAllowMulti(false);
        bcmd.setCheckState(false);
        PacketDistributor.sendToPlayersTrackingChunk(serverLevel, new ChunkPos(bp), bcmd);

        AABB box = new AABB(pos, pos).inflate(radius);
        List<LivingEntity> targets = level().getEntitiesOfClass(LivingEntity.class, box,
            e -> e.isAlive() && e != getOwner());

        for (LivingEntity target : targets) {
            double dist = target.position().distanceTo(pos);
            if (dist > radius) continue;

            float mult = (float) (1.0 - dist / radius);
            mult = Math.max(0.25f, mult);

            Entity owner = getOwner();
            var src = owner instanceof LivingEntity livingOwner
                ? level().damageSources().indirectMagic(this, livingOwner)
                : level().damageSources().magic();
            target.hurt(src, damage * mult);
            PurpleFlameEffectsManager.applyPurpleBurn(target, 120, 4);

            Vec3 kb = target.position().subtract(pos).normalize().scale(1.5 + 2.5 * t);
            target.setDeltaMovement(target.getDeltaMovement().add(kb.x, 0.25, kb.z));
            target.hurtMarked = true;
        }

        discard();
    }

    @Override
    protected boolean canHitEntity(Entity e) {
        return e instanceof LivingEntity && e != getOwner() && e.isAlive();
    }

    private void sendChargeFx(ResourceLocation fx, Entity target, Vec3 offset, Vec3 scale) {
        if (!(level() instanceof ServerLevel serverLevel)) return;

        EntityEffectCommand cmd = new EntityEffectCommand();
        cmd.setLocation(fx);
        cmd.setEntities(List.of(target));
        cmd.setOffset(offset);
        cmd.setRotation(Vec3.ZERO);
        cmd.setScale(scale);
        cmd.setDelay(0);
        cmd.setForcedDeath(false);
        cmd.setAllowMulti(true);
        cmd.setAutoRotate(EntityEffectExecutor.AutoRotate.NONE);

        PacketDistributor.sendToPlayersTrackingChunk(serverLevel, new ChunkPos(target.blockPosition()), cmd);
    }

    @Override
    protected void readAdditionalSaveData(CompoundTag tag) {}

    @Override
    protected void addAdditionalSaveData(CompoundTag tag) {}
}
