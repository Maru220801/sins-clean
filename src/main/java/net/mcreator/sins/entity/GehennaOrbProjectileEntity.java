package net.mcreator.sins.entity;

import com.lowdragmc.photon.client.fx.EntityEffectExecutor;
import com.lowdragmc.photon.command.BlockEffectCommand;
import com.lowdragmc.photon.command.EntityEffectCommand;
import net.mcreator.sins.procedures.HellfireEffectsManager;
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
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.network.PacketDistributor;

import java.util.List;

public class GehennaOrbProjectileEntity extends Projectile {

    private static final EntityDataAccessor<Float> DAMAGE = SynchedEntityData.defineId(GehennaOrbProjectileEntity.class, EntityDataSerializers.FLOAT);
    private static final EntityDataAccessor<Float> RADIUS = SynchedEntityData.defineId(GehennaOrbProjectileEntity.class, EntityDataSerializers.FLOAT);
    private static final EntityDataAccessor<Integer> BURN_TICKS = SynchedEntityData.defineId(GehennaOrbProjectileEntity.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Integer> BURN_DAMAGE = SynchedEntityData.defineId(GehennaOrbProjectileEntity.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Float> VISUAL_SCALE = SynchedEntityData.defineId(GehennaOrbProjectileEntity.class, EntityDataSerializers.FLOAT);

    private static final ResourceLocation FX_TRAIL = ResourceLocation.parse("photon:gehenna_orb_trail");
    private static final ResourceLocation FX_EXPLOSION = ResourceLocation.parse("photon:gehenna_orb_explosion");
    private static final ResourceLocation FX_HIT = ResourceLocation.parse("photon:gehenna_orb_hit");

    private static final float FX_EXPLOSION_BASE = 2.0f;

    private int lifetime = 0;
    private static final int MAX_LIFETIME = 100;

    public GehennaOrbProjectileEntity(EntityType<? extends GehennaOrbProjectileEntity> type, Level level) {
        super(type, level);
        this.noPhysics = false;
    }

    public GehennaOrbProjectileEntity(Level level, LivingEntity owner, float damage, float radius, int burnTicks, int burnDamage, float visualScale) {
        this(SinsCustomEntities.GEHENNA_ORB_PROJECTILE.get(), level);
        this.setOwner(owner);
        this.setPos(owner.getEyePosition());
        this.entityData.set(DAMAGE, damage);
        this.entityData.set(RADIUS, radius);
        this.entityData.set(BURN_TICKS, burnTicks);
        this.entityData.set(BURN_DAMAGE, burnDamage);
        this.entityData.set(VISUAL_SCALE, visualScale);

        Vec3 look = owner.getLookAngle();
        this.setDeltaMovement(look.scale(1.2));
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {
        builder.define(DAMAGE, 10.0f);
        builder.define(RADIUS, 3.0f);
        builder.define(BURN_TICKS, 100);
        builder.define(BURN_DAMAGE, 2);
        builder.define(VISUAL_SCALE, 1.0f);
    }

    @Override
    public void tick() {
        super.tick();

        if (this.level().isClientSide)
            return;

        lifetime++;
        if (lifetime > MAX_LIFETIME) {
            explode();
            return;
        }

        Vec3 motion = this.getDeltaMovement();
        this.setPos(this.getX() + motion.x, this.getY() + motion.y, this.getZ() + motion.z);

        float trailScale = this.entityData.get(VISUAL_SCALE);
        float aoeRadius = this.entityData.get(RADIUS);

        // Feed virtual collision values from spell data (visual size + explosion radius).
        this.getPersistentData().putDouble("CollisionBaseRadius", Math.max(0.4, aoeRadius * 0.12));
        this.getPersistentData().putDouble("CollisionVisualScale", Math.max(0.6, trailScale));
        this.getPersistentData().putDouble("CollisionPowerCoef", 1.05);
        this.getPersistentData().putDouble("CollisionVirtualRadius", Math.max(0.85, aoeRadius * 0.28 + trailScale * 0.35));
        this.getPersistentData().putDouble("CollisionMaxHP", 135.0 + aoeRadius * 18.0 + trailScale * 10.0);

        if (lifetime % 3 == 0) {
            sendEntityEffect(FX_TRAIL, this, Vec3.ZERO, new Vec3(trailScale, trailScale, trailScale));
        }

        HitResult hit = ProjectileUtil.getHitResultOnMoveVector(this, this::canHitEntity);

        if (hit.getType() == HitResult.Type.ENTITY) {
            onHitEntity((EntityHitResult) hit);
        } else if (hit.getType() == HitResult.Type.BLOCK) {
            onHitBlock((BlockHitResult) hit);
        }

        AABB hitbox = this.getBoundingBox().inflate(0.4);
        List<LivingEntity> targets = this.level().getEntitiesOfClass(LivingEntity.class, hitbox,
            e -> e != this.getOwner() && e.isAlive() && canHitEntity(e));

        if (!targets.isEmpty()) {
            explode();
        }
    }

    @Override
    protected void onHitEntity(EntityHitResult result) {
        if (this.level().isClientSide)
            return;
        explode();
    }

    @Override
    protected void onHitBlock(BlockHitResult result) {
        if (this.level().isClientSide)
            return;
        explode();
    }

    private void explode() {
        if (this.level().isClientSide)
            return;

        float damage = this.entityData.get(DAMAGE);
        float radius = this.entityData.get(RADIUS);
        int burnTicks = this.entityData.get(BURN_TICKS);
        int burnDamage = this.entityData.get(BURN_DAMAGE);

        Vec3 pos = this.position();
        BlockPos blockPos = this.blockPosition();

        float explosionScale = radius / FX_EXPLOSION_BASE;
        sendBlockEffect(FX_EXPLOSION, blockPos, Vec3.ZERO, new Vec3(explosionScale, explosionScale, explosionScale));

        AABB explosionBox = new AABB(
            pos.x - radius, pos.y - radius, pos.z - radius,
            pos.x + radius, pos.y + radius, pos.z + radius
        );

        List<LivingEntity> targets = this.level().getEntitiesOfClass(LivingEntity.class, explosionBox,
            e -> e != this.getOwner() && e.isAlive());

        for (LivingEntity target : targets) {
            double dist = target.position().distanceTo(pos);
            if (dist > radius)
                continue;

            float damageMultiplier = (float) (1.0 - (dist / (radius * 1.2)));
            damageMultiplier = Math.max(damageMultiplier, 0.3f);

            target.hurt(this.level().damageSources().magic(), damage * damageMultiplier);
            HellfireEffectsManager.applyHellfireBurn(target, burnTicks, burnDamage);

            Vec3 knockback = target.position().subtract(pos).normalize().scale(0.5);
            target.setDeltaMovement(target.getDeltaMovement().add(knockback.x, 0.2, knockback.z));
            target.hurtMarked = true;

            sendEntityEffect(FX_HIT, target, new Vec3(0, 1, 0), new Vec3(1, 1, 1));
        }

        this.discard();
    }

    @Override
    protected boolean canHitEntity(Entity entity) {
        return entity instanceof LivingEntity && entity != this.getOwner() && entity.isAlive();
    }

    private void sendEntityEffect(ResourceLocation fx, Entity target, Vec3 offset, Vec3 scale) {
        if (!(this.level() instanceof ServerLevel))
            return;

        EntityEffectCommand cmd = new EntityEffectCommand();
        cmd.setLocation(fx);
        cmd.setEntities(List.of(target));
        cmd.setOffset(offset);
        cmd.setRotation(Vec3.ZERO);
        cmd.setScale(scale);
        cmd.setDelay(0);
        cmd.setForcedDeath(false);
        cmd.setAllowMulti(false);
        cmd.setAutoRotate(EntityEffectExecutor.AutoRotate.NONE);
        PacketDistributor.sendToAllPlayers(cmd);
    }

    private void sendBlockEffect(ResourceLocation fx, BlockPos pos, Vec3 offset, Vec3 scale) {
        if (!(this.level() instanceof ServerLevel serverLevel))
            return;

        BlockEffectCommand cmd = new BlockEffectCommand();
        cmd.setLocation(fx);
        cmd.setPos(pos);
        cmd.setOffset(offset);
        cmd.setRotation(Vec3.ZERO);
        cmd.setScale(scale);
        cmd.setDelay(0);
        cmd.setForcedDeath(false);
        cmd.setAllowMulti(true);
        cmd.setCheckState(false);
        PacketDistributor.sendToPlayersTrackingChunk(serverLevel, new ChunkPos(pos), cmd);
    }

    @Override
    protected void readAdditionalSaveData(CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        this.entityData.set(DAMAGE, tag.getFloat("Damage"));
        this.entityData.set(RADIUS, tag.getFloat("Radius"));
        this.entityData.set(BURN_TICKS, tag.getInt("BurnTicks"));
        this.entityData.set(BURN_DAMAGE, tag.getInt("BurnDamage"));
        this.entityData.set(VISUAL_SCALE, tag.getFloat("VisualScale"));
        this.lifetime = tag.getInt("Lifetime");
    }

    @Override
    protected void addAdditionalSaveData(CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putFloat("Damage", this.entityData.get(DAMAGE));
        tag.putFloat("Radius", this.entityData.get(RADIUS));
        tag.putInt("BurnTicks", this.entityData.get(BURN_TICKS));
        tag.putInt("BurnDamage", this.entityData.get(BURN_DAMAGE));
        tag.putFloat("VisualScale", this.entityData.get(VISUAL_SCALE));
        tag.putInt("Lifetime", this.lifetime);
    }
}
