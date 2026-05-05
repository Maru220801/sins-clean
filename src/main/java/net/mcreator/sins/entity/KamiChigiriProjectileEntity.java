package net.mcreator.sins.entity;

import com.lowdragmc.photon.client.fx.EntityEffectExecutor;
import com.lowdragmc.photon.command.BlockEffectCommand;
import com.lowdragmc.photon.command.EntityEffectCommand;
import net.mcreator.sins.procedures.PurpleFlameEffectsManager;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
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

public class KamiChigiriProjectileEntity extends Projectile {

    private static final ResourceLocation FX_TRAIL = ResourceLocation.parse("photon:kami_arc_trail");
    private static final ResourceLocation FX_EXPLODE = ResourceLocation.parse("photon:kami_arc_explode");
    private static final ResourceLocation FX_ZONE = ResourceLocation.parse("photon:kami_fire_zone");

    private int lifetime = 0;
    private static final int MAX_LIFETIME = 30;

    private float damage = 10.0f;
    private int burnTicks = 100;
    private int burnDamage = 3;
    private float zoneRadius = 3.0f;
    private int zoneDuration = 200;

    public KamiChigiriProjectileEntity(EntityType<? extends KamiChigiriProjectileEntity> type, Level level) {
        super(type, level);
    }

    public KamiChigiriProjectileEntity(Level level, LivingEntity owner, float damage, int burnTicks, int burnDamage, float zoneRadius, int zoneDuration) {
        this(SinsCustomEntities.KAMI_CHIGIRI.get(), level);
        this.setOwner(owner);
        this.setPos(owner.getEyePosition().add(owner.getLookAngle().scale(1.0)));
        this.damage = damage;
        this.burnTicks = burnTicks;
        this.burnDamage = burnDamage;
        this.zoneRadius = zoneRadius;
        this.zoneDuration = zoneDuration;
        this.setDeltaMovement(owner.getLookAngle().scale(1.8));
    }

    @Override
    protected void defineSynchedData(net.minecraft.network.syncher.SynchedEntityData.Builder builder) {}

    @Override
    public void tick() {
        super.tick();
        if (level().isClientSide) return;

        lifetime++;
        if (lifetime > MAX_LIFETIME) {
            explode();
            return;
        }

        Vec3 motion = getDeltaMovement();
        setPos(getX() + motion.x, getY() + motion.y, getZ() + motion.z);

        if (lifetime % 2 == 0) {
            sendEntityEffect(FX_TRAIL, this, Vec3.ZERO, new Vec3(1.5, 1.0, 1.5));
        }

        HitResult hit = ProjectileUtil.getHitResultOnMoveVector(this, this::canHitEntity);
        if (hit.getType() != HitResult.Type.MISS) {
            explode();
        }
    }

    private void explode() {
        if (level().isClientSide) return;

        Vec3 pos = position();
        AABB hitbox = new AABB(pos.x - 3, pos.y - 2, pos.z - 3, pos.x + 3, pos.y + 2, pos.z + 3);
        List<LivingEntity> targets = level().getEntitiesOfClass(LivingEntity.class, hitbox, e -> e != getOwner());

        for (LivingEntity target : targets) {
            Entity owner = getOwner();
            var src = owner instanceof LivingEntity livingOwner
                ? level().damageSources().indirectMagic(this, livingOwner)
                : level().damageSources().magic();

            target.hurt(src, damage);
            PurpleFlameEffectsManager.applyPurpleBurn(target, burnTicks, burnDamage);
        }

        sendEntityEffect(FX_EXPLODE, this, Vec3.ZERO, new Vec3(2, 2, 2));
        spawnFireZones(pos);
        discard();
    }

    private void spawnFireZones(Vec3 center) {
        if (!(level() instanceof ServerLevel serverLevel)) return;

        for (int i = 0; i < 3; i++) {
            double offsetX = (level().random.nextDouble() - 0.5) * zoneRadius;
            double offsetZ = (level().random.nextDouble() - 0.5) * zoneRadius;
            BlockPos zonePos = BlockPos.containing(center.x + offsetX, center.y, center.z + offsetZ);

            level().getChunk(zonePos).setBlockState(zonePos, net.minecraft.world.level.block.Blocks.FIRE.defaultBlockState(), false);

            BlockEffectCommand cmd = new BlockEffectCommand();
            cmd.setLocation(FX_ZONE);
            cmd.setPos(zonePos);
            cmd.setScale(new Vec3(1, 1, 1));
            PacketDistributor.sendToPlayersTrackingChunk(serverLevel, new ChunkPos(zonePos), cmd);
        }
    }

    @Override
    protected boolean canHitEntity(Entity entity) {
        return entity instanceof LivingEntity && entity != getOwner();
    }

    private void sendEntityEffect(ResourceLocation fx, Entity target, Vec3 offset, Vec3 scale) {
        if (!(level() instanceof ServerLevel)) return;

        EntityEffectCommand cmd = new EntityEffectCommand();
        cmd.setLocation(fx);
        cmd.setEntities(List.of(target));

        if (FX_TRAIL.equals(fx)) {
            cmd.setOffset(new Vec3(offset.x, offset.y - 0.6, offset.z)); // requested visual down shift
            cmd.setAutoRotate(EntityEffectExecutor.AutoRotate.XROT);      // requested autorotate
        } else {
            cmd.setOffset(offset);
            cmd.setAutoRotate(EntityEffectExecutor.AutoRotate.NONE);
        }

        cmd.setScale(scale);
        PacketDistributor.sendToAllPlayers(cmd);
    }

    @Override
    protected void readAdditionalSaveData(CompoundTag tag) {}

    @Override
    protected void addAdditionalSaveData(CompoundTag tag) {}
}