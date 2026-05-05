package net.mcreator.sins.entity;

import com.lowdragmc.photon.client.fx.EntityEffectExecutor;
import com.lowdragmc.photon.command.EntityEffectCommand;
import net.mcreator.sins.procedures.PurpleFlameEffectsManager;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.entity.projectile.ProjectileUtil;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.network.PacketDistributor;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.UUID;

public class PurpleFlameOrbProjectileEntity extends Projectile {

    public static final int CHARGE_TICKS = 20;
    public static final float SCALE_START = 2.0f;
    public static final float SCALE_END = 1.0f;

    public static final float FLY_SPEED = 1.2f;
    public static final int MAX_FLY_TICKS = 30;

    public static final float HITBOX_INFLATE = 0.28f;
    public static final float KNOCKBACK_Y = 0.05f;
    public static final float MAX_HOR_SPEED = 0.55f;

    public static final int FX_RATE_CHARGE = 1;
    public static final int FX_RATE_FLY = 6;

    private static final EntityDataAccessor<Float> DAMAGE =
        SynchedEntityData.defineId(PurpleFlameOrbProjectileEntity.class, EntityDataSerializers.FLOAT);
    private static final EntityDataAccessor<Float> KNOCKBACK =
        SynchedEntityData.defineId(PurpleFlameOrbProjectileEntity.class, EntityDataSerializers.FLOAT);
    private static final EntityDataAccessor<Integer> CHARGE_LEFT =
        SynchedEntityData.defineId(PurpleFlameOrbProjectileEntity.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Integer> FLY_LEFT =
        SynchedEntityData.defineId(PurpleFlameOrbProjectileEntity.class, EntityDataSerializers.INT);

    private static final ResourceLocation FX_ORB = ResourceLocation.parse("photon:purple_orb_trail");
    private static final ResourceLocation FX_HIT = ResourceLocation.parse("photon:purple_orb_hit");

    private final Set<UUID> hitEntities = new HashSet<>();

    private Vec3 fixedChargePos = Vec3.ZERO;
    private boolean launched = false;

    public PurpleFlameOrbProjectileEntity(EntityType<? extends PurpleFlameOrbProjectileEntity> type, Level level) {
        super(type, level);
    }

    public PurpleFlameOrbProjectileEntity(Level level, LivingEntity owner, float damage, float knockback, Vec3 spawnOffset) {
        this(SinsCustomEntities.PURPLE_ORB.get(), level);
        setOwner(owner);

        Vec3 spawnPos = owner.position().add(0, 1.0, 0).add(spawnOffset);
        this.fixedChargePos = spawnPos;

        setPos(spawnPos.x, spawnPos.y, spawnPos.z);
        setDeltaMovement(Vec3.ZERO);

        entityData.set(DAMAGE, damage);
        entityData.set(KNOCKBACK, knockback);
        entityData.set(CHARGE_LEFT, CHARGE_TICKS);
        entityData.set(FLY_LEFT, MAX_FLY_TICKS);
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {
        builder.define(DAMAGE, 4.0f);
        builder.define(KNOCKBACK, 0.06f);
        builder.define(CHARGE_LEFT, CHARGE_TICKS);
        builder.define(FLY_LEFT, MAX_FLY_TICKS);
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

        int chargeLeft = entityData.get(CHARGE_LEFT);
        if (!launched && chargeLeft > 0) {
            entityData.set(CHARGE_LEFT, chargeLeft - 1);

            setPos(fixedChargePos.x, fixedChargePos.y, fixedChargePos.z);
            setDeltaMovement(Vec3.ZERO);

            float t = 1f - ((chargeLeft - 1) / (float) CHARGE_TICKS);
            float scale = SCALE_START + (SCALE_END - SCALE_START) * t;

            // Feed collision system with visual radius and hold/charge progress.
            this.getPersistentData().putDouble("CollisionBaseRadius", 0.30);
            this.getPersistentData().putDouble("CollisionVisualScale", Math.max(0.6, scale));
            this.getPersistentData().putInt("HoldTicks", CHARGE_TICKS - chargeLeft + 1);
            this.getPersistentData().putDouble("CollisionMaxHP", 90.0 + scale * 22.0);

            if (tickCount % FX_RATE_CHARGE == 0) {
                // Tiny upward drift while compressing makes growth/shrink easier to read.
                setPos(fixedChargePos.x, fixedChargePos.y + t * 0.25, fixedChargePos.z);
                sendEntityFx(FX_ORB, this, Vec3.ZERO, new Vec3(scale, scale, scale));
            }

            if (chargeLeft - 1 <= 0) {
                launched = true;
                Vec3 dir = owner.getLookAngle().normalize();
                setDeltaMovement(dir.scale(FLY_SPEED));
            }
            return;
        }

        int flyLeft = entityData.get(FLY_LEFT);
        if (flyLeft <= 0) {
            discard();
            return;
        }
        entityData.set(FLY_LEFT, flyLeft - 1);

        // During flight keep a stable virtual radius for projectile-vs-projectile collisions.
        this.getPersistentData().putDouble("CollisionBaseRadius", 0.28);
        this.getPersistentData().putDouble("CollisionVisualScale", SCALE_END);
        this.getPersistentData().putDouble("CollisionMaxHP", 95.0);

        HitResult hit = ProjectileUtil.getHitResultOnMoveVector(this, this::canHitEntity);
        if (hit.getType() == HitResult.Type.BLOCK) {
            discard();
            return;
        }

        Vec3 m = getDeltaMovement();
        setPos(getX() + m.x, getY() + m.y, getZ() + m.z);

        if (tickCount % FX_RATE_FLY == 0) {
            sendEntityFx(FX_ORB, this, Vec3.ZERO, new Vec3(SCALE_END, SCALE_END, SCALE_END));
        }

        AABB hitbox = getBoundingBox().inflate(HITBOX_INFLATE);
        List<LivingEntity> targets = level().getEntitiesOfClass(LivingEntity.class, hitbox,
            e -> e.isAlive() && e != owner && !hitEntities.contains(e.getUUID()));

        DamageSource source = buildPlayerOwnedMagicDamage(owner);
        for (LivingEntity target : targets) {
            hitEntities.add(target.getUUID());

            float dmg = entityData.get(DAMAGE);
            float kb = entityData.get(KNOCKBACK);

            target.hurt(source, dmg);
            PurpleFlameEffectsManager.applyPurpleBurn(target, 40, 1);

            Vec3 away = target.position().subtract(position()).normalize().scale(kb);
            Vec3 newVel = target.getDeltaMovement().add(away.x, KNOCKBACK_Y, away.z);

            double hor = Math.sqrt(newVel.x * newVel.x + newVel.z * newVel.z);
            if (hor > MAX_HOR_SPEED) {
                double k = MAX_HOR_SPEED / hor;
                newVel = new Vec3(newVel.x * k, newVel.y, newVel.z * k);
            }

            target.setDeltaMovement(newVel);
            target.hurtMarked = true;

            sendEntityFx(FX_HIT, target, new Vec3(0, 1, 0), new Vec3(1, 1, 1));
        }
    }

    @Override
    protected boolean canHitEntity(Entity e) {
        return e instanceof LivingEntity && e != getOwner() && e.isAlive();
    }

    private DamageSource buildPlayerOwnedMagicDamage(LivingEntity owner) {
        if (owner instanceof Player player) {
            return level().damageSources().indirectMagic(this, player);
        }
        return level().damageSources().magic();
    }

    private void sendEntityFx(ResourceLocation fx, Entity target, Vec3 offset, Vec3 scale) {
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
    protected void readAdditionalSaveData(CompoundTag tag) {
        fixedChargePos = new Vec3(tag.getDouble("CX"), tag.getDouble("CY"), tag.getDouble("CZ"));
        launched = tag.getBoolean("Launched");
    }

    @Override
    protected void addAdditionalSaveData(CompoundTag tag) {
        tag.putDouble("CX", fixedChargePos.x);
        tag.putDouble("CY", fixedChargePos.y);
        tag.putDouble("CZ", fixedChargePos.z);
        tag.putBoolean("Launched", launched);
    }
}
