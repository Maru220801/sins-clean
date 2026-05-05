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
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.MoverType;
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
import java.util.UUID;

public class HellfireBirdEntity extends Projectile {

    private static final EntityDataAccessor<Float> DAMAGE = SynchedEntityData.defineId(HellfireBirdEntity.class, EntityDataSerializers.FLOAT);
    private static final EntityDataAccessor<Float> EXPLOSION_RADIUS = SynchedEntityData.defineId(HellfireBirdEntity.class, EntityDataSerializers.FLOAT);
    private static final EntityDataAccessor<Integer> BURN_TICKS = SynchedEntityData.defineId(HellfireBirdEntity.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Integer> BURN_DAMAGE = SynchedEntityData.defineId(HellfireBirdEntity.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Float> VISUAL_SCALE = SynchedEntityData.defineId(HellfireBirdEntity.class, EntityDataSerializers.FLOAT);

    private static final ResourceLocation FX_TRAIL = ResourceLocation.parse("photon:hellfire_bird_trail");
    private static final ResourceLocation FX_IMPACT = ResourceLocation.parse("photon:hellfire_bird_impact");

    private int lifetime = 0;
    private static final int MAX_LIFETIME = 200;
    
    private UUID targetUUID;
    private UUID grabbedUUID;
    private boolean isAscending = false;

    public HellfireBirdEntity(EntityType<? extends HellfireBirdEntity> type, Level level) {
        super(type, level);
        this.noPhysics = false; // ИСПРАВЛЕНО: Больше не летит сквозь блоки!
    }

    public HellfireBirdEntity(Level level, LivingEntity owner, float damage, float radius, int burnTicks, int burnDamage, float visualScale) {
        this(SinsCustomEntities.HELLFIRE_BIRD.get(), level);
        this.setOwner(owner);
        this.setPos(owner.getEyePosition());
        this.entityData.set(DAMAGE, damage);
        this.entityData.set(EXPLOSION_RADIUS, radius);
        this.entityData.set(BURN_TICKS, burnTicks);
        this.entityData.set(BURN_DAMAGE, burnDamage);
        this.entityData.set(VISUAL_SCALE, visualScale);

        Vec3 look = owner.getLookAngle();
        this.setDeltaMovement(look.scale(1.5));
        this.setYRot((float)(Mth.atan2(-look.x, look.z) * (180F / Math.PI)));
        this.setXRot((float)(Mth.atan2(-look.y, look.horizontalDistance()) * (180F / Math.PI)));
    }

    public void setTargetUUID(UUID uuid) {
        this.targetUUID = uuid;
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {
        builder.define(DAMAGE, 12.0f);
        builder.define(EXPLOSION_RADIUS, 3.0f);
        builder.define(BURN_TICKS, 80);
        builder.define(BURN_DAMAGE, 2);
        builder.define(VISUAL_SCALE, 1.0f);
    }

    @Override
    public void tick() {
        super.tick();
        if (this.level().isClientSide) return;

        lifetime++;

        // === РЕЖИМ 2: ПЛАВНЫЙ ПОДЪЕМ ВВЕРХ ===
        if (isAscending) {
            Vec3 currentMotion = this.getDeltaMovement();
            
            double motionX = Mth.lerp(0.15, currentMotion.x, 0.0);
            double motionY = Mth.lerp(0.15, currentMotion.y, 1.2);
            double motionZ = Mth.lerp(0.15, currentMotion.z, 0.0);
            
            this.setDeltaMovement(motionX, motionY, motionZ);
            move(MoverType.SELF, getDeltaMovement());

            this.setXRot(rotlerp(this.getXRot(), -90.0f, 10.0f));

            if (grabbedUUID != null) {
                Entity grabbed = getEntityByUUID(grabbedUUID);
                if (grabbed instanceof LivingEntity living && living.isAlive()) {
                    living.setDeltaMovement(motionX, motionY * 0.9, motionZ);
                    living.fallDistance = 0;
                    living.hurtMarked = true;
                }
            }

            if (lifetime > 30) {
                triggerImpact();
            }
            return;
        }

        // === РЕЖИМ 1: ПОЛЕТ К ЦЕЛИ ===
        if (lifetime > MAX_LIFETIME) { this.discard(); return; }

        LivingEntity target = getTargetByUUID();
        Vec3 desiredDirection;

        if (target != null && target.isAlive()) {
            desiredDirection = target.getEyePosition().subtract(this.position()).normalize();
        } else {
            if (this.getOwner() instanceof LivingEntity owner) {
                desiredDirection = owner.getLookAngle();
            } else {
                desiredDirection = this.getDeltaMovement().normalize();
            }
        }

        Vec3 currentDir = this.getDeltaMovement().normalize();
        Vec3 newDir = currentDir.add(desiredDirection.scale(0.3)).normalize();
        this.setDeltaMovement(newDir.scale(1.5));

        move(MoverType.SELF, getDeltaMovement());

        Vec3 motion = this.getDeltaMovement();
        if (motion.lengthSqr() > 0.001) {
            float targetYaw = (float)(Mth.atan2(-motion.x, motion.z) * (180F / Math.PI));
            float targetPitch = (float)(Mth.atan2(-motion.y, motion.horizontalDistance()) * (180F / Math.PI));
            
            this.setYRot(rotlerp(this.getYRot(), targetYaw, 10.0f));
            this.setXRot(rotlerp(this.getXRot(), targetPitch, 10.0f));
        }

        float scale = this.entityData.get(VISUAL_SCALE);
        if (lifetime % 2 == 0) {
            sendEntityEffect(FX_TRAIL, this, Vec3.ZERO, new Vec3(scale, scale, scale));
        }

        HitResult hit = ProjectileUtil.getHitResultOnMoveVector(this, this::canHitEntity);
        if (hit.getType() == HitResult.Type.ENTITY) { onHitEntity((EntityHitResult) hit); } 
        else if (hit.getType() == HitResult.Type.BLOCK) { onHitBlock((BlockHitResult) hit); }
    }

    private float rotlerp(float current, float target, float speed) {
        float f = Mth.wrapDegrees(target - current);
        if (f > speed) f = speed;
        if (f < -speed) f = -speed;
        return current + f;
    }

    private LivingEntity getTargetByUUID() {
        if (targetUUID == null) return null;
        Entity e = getEntityByUUID(targetUUID);
        if (e instanceof LivingEntity living && living.isAlive()) return living;
        return null;
    }

    private Entity getEntityByUUID(UUID uuid) {
        if (this.level() instanceof ServerLevel sl) {
            return sl.getEntity(uuid);
        }
        return null;
    }

    @Override
    protected void onHitEntity(EntityHitResult result) {
        if (this.level().isClientSide || isAscending) return;
        
        Entity target = result.getEntity();
        if (target instanceof LivingEntity living && living != this.getOwner()) {
            this.grabbedUUID = living.getUUID();
            
            float damage = this.entityData.get(DAMAGE);
            int burnTicks = this.entityData.get(BURN_TICKS);
            int burnDamage = this.entityData.get(BURN_DAMAGE);
            
            living.hurt(this.level().damageSources().indirectMagic((LivingEntity) this.getOwner(), (LivingEntity) this.getOwner()), damage);
            HellfireEffectsManager.applyHellfireBurn(living, burnTicks, burnDamage);
            
            isAscending = true;
            lifetime = 0;
        }
    }

    @Override
    protected void onHitBlock(BlockHitResult result) {
        // Если влетела в стену — просто взрывается
        triggerImpact();
    }

    private void triggerImpact() {
        if (this.level().isClientSide) return;

        float damage = this.entityData.get(DAMAGE);
        float radius = this.entityData.get(EXPLOSION_RADIUS);
        int burnTicks = this.entityData.get(BURN_TICKS);
        int burnDamage = this.entityData.get(BURN_DAMAGE);
        float birdScale = this.entityData.get(VISUAL_SCALE);

        // ИДЕАЛЬНЫЙ МАСШТАБ ВЗРЫВА: 
        // Твой эффект в Photon = 3 блока. 
        // Делим текущий хитбокс на 3 = получаем нужный масштаб для Photon.
        // (3.5 блока / 3 = 1.16 ... 8 блоков / 3 = 2.66)
        float explosionVisualScale = radius / 3.0f;

        sendBlockEffect(FX_IMPACT, this.level(), this.position(), new Vec3(0, 0, 0), new Vec3(explosionVisualScale, explosionVisualScale, explosionVisualScale));

        AABB hitbox = new AABB(this.getX() - radius, this.getY() - radius, this.getZ() - radius, this.getX() + radius, this.getY() + radius, this.getZ() + radius);
        List<LivingEntity> targets = this.level().getEntitiesOfClass(LivingEntity.class, hitbox, e -> e != this.getOwner() && e.isAlive());
        for (LivingEntity target : targets) {
            target.hurt(this.level().damageSources().indirectMagic((LivingEntity) this.getOwner(), (LivingEntity) this.getOwner()), damage);
            HellfireEffectsManager.applyHellfireBurn(target, burnTicks, burnDamage);
            target.setDeltaMovement(target.getDeltaMovement().add(0, 0.5, 0));
            target.hurtMarked = true;
        }

        this.discard();
    }

    @Override
    protected boolean canHitEntity(Entity entity) {
        return entity instanceof LivingEntity && entity != this.getOwner() && entity.isAlive();
    }

    // Для следа (привязан к самой птице, она еще жива)
    private void sendEntityEffect(ResourceLocation fx, Entity target, Vec3 offset, Vec3 scale) {
        if (!(this.level() instanceof ServerLevel)) return;
        EntityEffectCommand cmd = new EntityEffectCommand();
        cmd.setLocation(fx);
        cmd.setEntities(List.of(target));
        cmd.setOffset(offset);
        cmd.setRotation(Vec3.ZERO);
        cmd.setScale(scale);
        cmd.setDelay(0);
        cmd.setForcedDeath(false);
        cmd.setAllowMulti(false);
        cmd.setAutoRotate(EntityEffectExecutor.AutoRotate.LOOK);
        PacketDistributor.sendToAllPlayers(cmd);
    }

    // Для взрывов (привязан к координатам блока, безопасно даже если сущность умерла)
    private void sendBlockEffect(ResourceLocation fx, Level level, Vec3 pos, Vec3 offset, Vec3 scale) {
        if (!(level instanceof ServerLevel)) return;
        BlockEffectCommand cmd = new BlockEffectCommand();
        cmd.setLocation(fx);
        cmd.setPos(BlockPos.containing(pos));
        cmd.setOffset(offset);
        cmd.setRotation(Vec3.ZERO);
        cmd.setScale(scale);
        cmd.setDelay(0);
        cmd.setForcedDeath(false);
        cmd.setAllowMulti(false);
        cmd.setCheckState(false);
        PacketDistributor.sendToAllPlayers(cmd);
    }

    @Override
    protected void readAdditionalSaveData(CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        this.entityData.set(DAMAGE, tag.getFloat("Damage"));
        this.entityData.set(EXPLOSION_RADIUS, tag.getFloat("Radius"));
        this.entityData.set(BURN_TICKS, tag.getInt("BurnTicks"));
        this.entityData.set(BURN_DAMAGE, tag.getInt("BurnDamage"));
        this.entityData.set(VISUAL_SCALE, tag.getFloat("VisualScale"));
        if (tag.hasUUID("TargetUUID")) this.targetUUID = tag.getUUID("TargetUUID");
        if (tag.hasUUID("GrabbedUUID")) this.grabbedUUID = tag.getUUID("GrabbedUUID");
        this.isAscending = tag.getBoolean("IsAscending");
    }

    @Override
    protected void addAdditionalSaveData(CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putFloat("Damage", this.entityData.get(DAMAGE));
        tag.putFloat("Radius", this.entityData.get(EXPLOSION_RADIUS));
        tag.putInt("BurnTicks", this.entityData.get(BURN_TICKS));
        tag.putInt("BurnDamage", this.entityData.get(BURN_DAMAGE));
        tag.putFloat("VisualScale", this.entityData.get(VISUAL_SCALE));
        if (this.targetUUID != null) tag.putUUID("TargetUUID", this.targetUUID);
        if (this.grabbedUUID != null) tag.putUUID("GrabbedUUID", this.grabbedUUID);
        tag.putBoolean("IsAscending", this.isAscending);
    }
}