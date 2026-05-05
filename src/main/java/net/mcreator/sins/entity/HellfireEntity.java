package net.mcreator.sins.entity;

import com.lowdragmc.photon.client.fx.EntityEffectExecutor;
import com.lowdragmc.photon.command.EntityEffectCommand;
import net.mcreator.sins.procedures.HellfireEffectsManager;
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
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.network.PacketDistributor;

import java.util.List;

public class HellfireEntity extends Projectile {

    private static final EntityDataAccessor<Float> DAMAGE = SynchedEntityData.defineId(HellfireEntity.class, EntityDataSerializers.FLOAT);
    private static final EntityDataAccessor<Integer> BURN_TICKS = SynchedEntityData.defineId(HellfireEntity.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Integer> BURN_DAMAGE = SynchedEntityData.defineId(HellfireEntity.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Float> VISUAL_SCALE = SynchedEntityData.defineId(HellfireEntity.class, EntityDataSerializers.FLOAT);

    private static final ResourceLocation FX_TRAIL = ResourceLocation.parse("photon:hellfire_trail");
    private static final ResourceLocation FX_IMPACT = ResourceLocation.parse("photon:hellfire_impact");

    private int lifetime = 0;
    private static final int MAX_LIFETIME = 60;

    public HellfireEntity(EntityType<? extends HellfireEntity> type, Level level) {
        super(type, level);
        this.noPhysics = false;
    }

    public HellfireEntity(Level level, LivingEntity owner, float damage, int burnTicks, int burnDamage, float visualScale) {
        this(SinsCustomEntities.HELLFIRE.get(), level);
        this.setOwner(owner);
        this.setPos(owner.getEyePosition());
        this.entityData.set(DAMAGE, damage);
        this.entityData.set(BURN_TICKS, burnTicks);
        this.entityData.set(BURN_DAMAGE, burnDamage);
        this.entityData.set(VISUAL_SCALE, visualScale);

        Vec3 look = owner.getLookAngle();
        this.setDeltaMovement(look.scale(1.5));
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {
        builder.define(DAMAGE, 8.0f);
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
            this.discard();
            return;
        }

        Vec3 motion = this.getDeltaMovement();
        this.setPos(this.getX() + motion.x, this.getY() + motion.y, this.getZ() + motion.z);

        float scale = this.entityData.get(VISUAL_SCALE);

        // Virtual collision tuning is kept in NBT to avoid changing physical arrow-like hitboxes.
        this.getPersistentData().putDouble("CollisionBaseRadius", 0.35);
        this.getPersistentData().putDouble("CollisionVisualScale", Math.max(0.5, scale));
        this.getPersistentData().putDouble("CollisionPowerCoef", 1.0);
        this.getPersistentData().putDouble("CollisionMaxHP", 95.0 + scale * 18.0);

        if (lifetime % 2 == 0) {
            sendEntityEffect(FX_TRAIL, this, Vec3.ZERO, new Vec3(scale, scale, scale));
        }

        HitResult hit = ProjectileUtil.getHitResultOnMoveVector(this, this::canHitEntity);

        if (hit.getType() == HitResult.Type.ENTITY) {
            onHitEntity((EntityHitResult) hit);
        } else if (hit.getType() == HitResult.Type.BLOCK) {
            onHitBlock((BlockHitResult) hit);
        }

        AABB hitbox = this.getBoundingBox().inflate(0.3);
        List<LivingEntity> targets = this.level().getEntitiesOfClass(LivingEntity.class, hitbox,
            e -> e != this.getOwner() && e.isAlive() && canHitEntity(e));

        if (!targets.isEmpty()) {
            onHitEntity(new EntityHitResult(targets.get(0)));
        }
    }

    @Override
    protected void onHitEntity(EntityHitResult result) {
        if (this.level().isClientSide)
            return;

        Entity target = result.getEntity();
        if (target instanceof LivingEntity living && target != this.getOwner()) {
            float damage = this.entityData.get(DAMAGE);
            int burnTicks = this.entityData.get(BURN_TICKS);
            int burnDamage = this.entityData.get(BURN_DAMAGE);
            float scale = this.entityData.get(VISUAL_SCALE);

            living.hurt(this.level().damageSources().magic(), damage);
            HellfireEffectsManager.applyHellfireBurn(living, burnTicks, burnDamage);

            sendEntityEffect(FX_IMPACT, living, new Vec3(0, 1, 0), new Vec3(scale, scale, scale));
        }

        this.discard();
    }

    @Override
    protected void onHitBlock(BlockHitResult result) {
        if (this.level().isClientSide)
            return;

        float scale = this.entityData.get(VISUAL_SCALE);
        sendEntityEffect(FX_IMPACT, this, Vec3.ZERO, new Vec3(scale, scale, scale));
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
        cmd.setAllowMulti(true);
        cmd.setAutoRotate(EntityEffectExecutor.AutoRotate.NONE);
        PacketDistributor.sendToAllPlayers(cmd);
    }

    @Override
    protected void readAdditionalSaveData(CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        this.entityData.set(DAMAGE, tag.getFloat("Damage"));
        this.entityData.set(BURN_TICKS, tag.getInt("BurnTicks"));
        this.entityData.set(BURN_DAMAGE, tag.getInt("BurnDamage"));
        this.entityData.set(VISUAL_SCALE, tag.getFloat("VisualScale"));
        this.lifetime = tag.getInt("Lifetime");
    }

    @Override
    protected void addAdditionalSaveData(CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putFloat("Damage", this.entityData.get(DAMAGE));
        tag.putInt("BurnTicks", this.entityData.get(BURN_TICKS));
        tag.putInt("BurnDamage", this.entityData.get(BURN_DAMAGE));
        tag.putFloat("VisualScale", this.entityData.get(VISUAL_SCALE));
        tag.putInt("Lifetime", this.lifetime);
    }
}
