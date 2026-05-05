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
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.network.PacketDistributor;

import java.util.List;

public class ApocalypseMeteorEntity extends Projectile {

    private static final EntityDataAccessor<Float> DAMAGE = SynchedEntityData.defineId(ApocalypseMeteorEntity.class, EntityDataSerializers.FLOAT);
    private static final EntityDataAccessor<Float> EXPLOSION_RADIUS = SynchedEntityData.defineId(ApocalypseMeteorEntity.class, EntityDataSerializers.FLOAT);
    private static final EntityDataAccessor<Integer> BURN_TICKS = SynchedEntityData.defineId(ApocalypseMeteorEntity.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Integer> BURN_DAMAGE = SynchedEntityData.defineId(ApocalypseMeteorEntity.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Float> VISUAL_SCALE = SynchedEntityData.defineId(ApocalypseMeteorEntity.class, EntityDataSerializers.FLOAT);

    private static final ResourceLocation FX_TRAIL = ResourceLocation.parse("photon:apocalypse_meteor_trail");
    private static final ResourceLocation FX_IMPACT = ResourceLocation.parse("photon:apocalypse_meteor_impact");

    private int lifetime = 0;
    private static final int MAX_LIFETIME = 100;

    public ApocalypseMeteorEntity(EntityType<? extends ApocalypseMeteorEntity> type, Level level) {
        super(type, level);
        this.noPhysics = false;
    }

    public ApocalypseMeteorEntity(Level level, LivingEntity owner, float damage, float radius, int burnTicks, int burnDamage, float visualScale) {
        this(SinsCustomEntities.APOCALYPSE_METEOR.get(), level);
        this.setOwner(owner);
        this.entityData.set(DAMAGE, damage);
        this.entityData.set(EXPLOSION_RADIUS, radius);
        this.entityData.set(BURN_TICKS, burnTicks);
        this.entityData.set(BURN_DAMAGE, burnDamage);
        this.entityData.set(VISUAL_SCALE, visualScale);
        this.setDeltaMovement(new Vec3(0, -2.5, 0));
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {
        builder.define(DAMAGE, 10.0f);
        builder.define(EXPLOSION_RADIUS, 3.0f);
        builder.define(BURN_TICKS, 100);
        builder.define(BURN_DAMAGE, 2);
        builder.define(VISUAL_SCALE, 2.0f);
    }

    @Override
    public void tick() {
        super.tick();
        if (this.level().isClientSide) return;

        lifetime++;
        if (lifetime > MAX_LIFETIME) { this.discard(); return; }

        Vec3 motion = this.getDeltaMovement();
        this.setPos(this.getX() + motion.x, this.getY() + motion.y, this.getZ() + motion.z);

        float scale = this.entityData.get(VISUAL_SCALE);
        if (lifetime % 2 == 0) {
            sendEntityEffect(FX_TRAIL, this, Vec3.ZERO, new Vec3(scale, scale, scale));
        }

        HitResult hit = ProjectileUtil.getHitResultOnMoveVector(this, this::canHitEntity);
        if (hit.getType() == HitResult.Type.ENTITY) { onHitEntity((EntityHitResult) hit); } 
        else if (hit.getType() == HitResult.Type.BLOCK) { onHitBlock((BlockHitResult) hit); }
    }

    @Override
    protected void onHitEntity(EntityHitResult result) { triggerImpact(); }

    @Override
    protected void onHitBlock(BlockHitResult result) { triggerImpact(); }

    private void triggerImpact() {
        if (this.level().isClientSide) return;

        float damage = this.entityData.get(DAMAGE);
        float radius = this.entityData.get(EXPLOSION_RADIUS);
        int burnTicks = this.entityData.get(BURN_TICKS);
        int burnDamage = this.entityData.get(BURN_DAMAGE);
        float scale = this.entityData.get(VISUAL_SCALE);

        // ИСПРАВЛЕНО: Взрыв привязан к БЛОКУ, а не к умирающему метеориту!
        sendBlockEffect(FX_IMPACT, this.level(), this.position(), Vec3.ZERO, new Vec3(scale, scale, scale));

        AABB hitbox = new AABB(this.getX() - radius, this.getY() - radius, this.getZ() - radius, this.getX() + radius, this.getY() + radius, this.getZ() + radius);
        List<LivingEntity> targets = this.level().getEntitiesOfClass(LivingEntity.class, hitbox, e -> e != this.getOwner() && e.isAlive());
        for (LivingEntity target : targets) {
            target.hurt(this.level().damageSources().indirectMagic((LivingEntity) this.getOwner(), (LivingEntity) this.getOwner()), damage);
            HellfireEffectsManager.applyHellfireBurn(target, burnTicks, burnDamage);
        }
        this.discard();
    }

    @Override
    protected boolean canHitEntity(Entity entity) {
        return entity instanceof LivingEntity && entity != this.getOwner() && entity.isAlive();
    }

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
        cmd.setAutoRotate(EntityEffectExecutor.AutoRotate.NONE);
        PacketDistributor.sendToAllPlayers(cmd);
    }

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
        this.lifetime = tag.getInt("Lifetime");
    }

    @Override
    protected void addAdditionalSaveData(CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putFloat("Damage", this.entityData.get(DAMAGE));
        tag.putFloat("Radius", this.entityData.get(EXPLOSION_RADIUS));
        tag.putInt("BurnTicks", this.entityData.get(BURN_TICKS));
        tag.putInt("BurnDamage", this.entityData.get(BURN_DAMAGE));
        tag.putFloat("VisualScale", this.entityData.get(VISUAL_SCALE));
        tag.putInt("Lifetime", this.lifetime);
    }
}