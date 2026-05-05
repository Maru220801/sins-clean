package net.mcreator.sins.entity;

import net.mcreator.sins.network.SinsModVariables;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.event.entity.RegisterSpawnPlacementsEvent;
import net.neoforged.neoforge.network.PacketDistributor;

import java.util.List;

public class SacredBarrierDomeEntity extends PathfinderMob {
    public SacredBarrierDomeEntity(EntityType<? extends SacredBarrierDomeEntity> type, Level level) {
        super(type, level);
        this.setNoAi(true);
        this.setInvisible(true);
        this.setPersistenceRequired();
        this.noPhysics = true;
        this.xpReward = 0;
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Mob.createMobAttributes()
            .add(Attributes.MAX_HEALTH, 100.0)
            .add(Attributes.MOVEMENT_SPEED, 0.0)
            .add(Attributes.KNOCKBACK_RESISTANCE, 1.0)
            .add(Attributes.FOLLOW_RANGE, 0.0);
    }

    public static void init(RegisterSpawnPlacementsEvent event) {
    }

    public static boolean canSpawn(EntityType<SacredBarrierDomeEntity> entityType, ServerLevelAccessor world, MobSpawnType reason,
                                   net.minecraft.core.BlockPos pos, net.minecraft.util.RandomSource random) {
        return reason == MobSpawnType.MOB_SUMMONED;
    }

    public String getTexture() {
        return "air";
    }

    @Override
    public boolean checkSpawnRules(LevelAccessor world, MobSpawnType spawnType) {
        return spawnType == MobSpawnType.MOB_SUMMONED;
    }

    @Override
    public boolean isInvisible() {
        return true;
    }

    @Override
    public boolean isInvisibleTo(Player player) {
        return true;
    }

    @Override
    public boolean isPushable() {
        return false;
    }

    @Override
    protected void doPush(Entity entity) {
    }

    @Override
    public void push(double x, double y, double z) {
    }

    @Override
    public void knockback(double strength, double xRatio, double zRatio) {
    }

    @Override
    public void tick() {
        super.tick();

        if (this.level().isClientSide()) return;

        LivingEntity owner = getOwnerLiving();
        if (owner == null || !owner.isAlive()) {
            this.discard();
            return;
        }

        if (!owner.getPersistentData().getBoolean("SacredBarrierHolding")) {
            this.discard();
            return;
        }

        double centerX = this.getPersistentData().getDouble("BarrierX");
        double centerY = this.getPersistentData().getDouble("BarrierY");
        double centerZ = this.getPersistentData().getDouble("BarrierZ");
        int level = Math.max(1, this.getPersistentData().getInt("BarrierLevel"));
        double magicPower = owner.getData(SinsModVariables.PLAYER_VARIABLES).MagicPower;
        double radius = this.getPersistentData().contains("BarrierRadius")
            ? this.getPersistentData().getDouble("BarrierRadius")
            : 5.0 + (level - 1.0) * 0.25 + magicPower * 0.01;

        this.setDeltaMovement(0, 0, 0);
        this.setPos(centerX, centerY, centerZ);

        if (!this.getPersistentData().getBoolean("BarrierFxStarted")) {
            startEntityPhoton("photon:sacred_barrier", 0, 0.5, 0, Math.max(2.2, radius * 0.5));
            this.getPersistentData().putBoolean("BarrierFxStarted", true);
        }

        destroyProjectiles(owner, centerX, centerY, centerZ, radius);
        protectAlliesInside(owner, centerX, centerY, centerZ, radius);

        if (this.tickCount % 10 == 0) {
            pulseHeal(owner, centerX, centerY, centerZ, radius, level, magicPower);
        }

        keepEnemiesOut(owner, centerX, centerY, centerZ, radius, level);

        int life = this.getPersistentData().getInt("BarrierLife");
        if (life > 0) {
            life--;
            this.getPersistentData().putInt("BarrierLife", life);
            if (life <= 0) this.discard();
        }

        if (this.getPersistentData().contains("BarrierShieldHP") && this.getPersistentData().getDouble("BarrierShieldHP") <= 0.0) {
            this.discard();
        }
    }

    private void destroyProjectiles(LivingEntity owner, double x, double y, double z, double radius) {
        String ownerTeam = getTeamName(owner);
        Vec3 center = new Vec3(x, y + 1.0, z);
        double killRadius = radius + 1.5;

        AABB scanBox = new AABB(x - killRadius - 2, y - killRadius - 2, z - killRadius - 2,
            x + killRadius + 2, y + killRadius + 2, z + killRadius + 2);

        for (Projectile projectile : this.level().getEntitiesOfClass(Projectile.class, scanBox)) {
            if (projectile == null || projectile.isRemoved()) continue;

            Entity projectileOwner = projectile.getOwner();
            if (projectileOwner == owner) continue;

            if (projectileOwner instanceof LivingEntity livingOwner) {
                String projectileOwnerTeam = getTeamName(livingOwner);
                if (!ownerTeam.isEmpty() && ownerTeam.equals(projectileOwnerTeam)) continue;
            }

            Vec3 p0 = projectile.position();
            Vec3 p1 = p0.add(projectile.getDeltaMovement().scale(2.2));

            if (p0.distanceTo(center) <= killRadius || distancePointToSegment(center, p0, p1) <= killRadius) {
                projectile.discard();
            }
        }
    }

    private static double distancePointToSegment(Vec3 point, Vec3 a, Vec3 b) {
        Vec3 ab = b.subtract(a);
        double abLen2 = ab.lengthSqr();
        if (abLen2 <= 1.0E-6) return point.distanceTo(a);
        double t = point.subtract(a).dot(ab) / abLen2;
        t = Math.max(0.0, Math.min(1.0, t));
        Vec3 proj = a.add(ab.scale(t));
        return point.distanceTo(proj);
    }

    private void pulseHeal(LivingEntity owner, double x, double y, double z, double radius, int level, double magicPower) {
        String ownerTeam = getTeamName(owner);
        if (ownerTeam.isEmpty()) return;

        double heal = 2.0 + level * 0.55 + magicPower / 7.5;
        int resistanceAmp = Math.min(3, 1 + level / 5);

        for (LivingEntity target : this.level().getEntitiesOfClass(LivingEntity.class,
            new AABB(x - radius, y - 3, z - radius, x + radius, y + 5, z + radius))) {
            if (target == this) continue;

            String targetTeam = getTeamName(target);
            if (!targetTeam.isEmpty() && targetTeam.equals(ownerTeam)) {
                target.heal((float) heal);
                target.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 25, resistanceAmp, false, false));
            }
        }
    }

    private void protectAlliesInside(LivingEntity owner, double x, double y, double z, double radius) {
        String ownerTeam = getTeamName(owner);
        if (ownerTeam.isEmpty()) return;

        for (LivingEntity target : this.level().getEntitiesOfClass(LivingEntity.class,
            new AABB(x - radius, y - 3, z - radius, x + radius, y + 5, z + radius))) {
            if (target == this) continue;

            String targetTeam = getTeamName(target);
            if (!targetTeam.isEmpty() && targetTeam.equals(ownerTeam)) {
                // Снимаем «горение от взрыва» и типовые дебаффы, которые часто проходят вместе с уроном.
                target.clearFire();
                target.setRemainingFireTicks(0);
                target.removeEffect(MobEffects.POISON);
                target.removeEffect(MobEffects.WITHER);
                target.removeEffect(MobEffects.BLINDNESS);
                target.removeEffect(MobEffects.MOVEMENT_SLOWDOWN);
                target.removeEffect(MobEffects.WEAKNESS);
                target.removeEffect(MobEffects.DIG_SLOWDOWN);
                target.removeEffect(MobEffects.CONFUSION);
                target.removeEffect(MobEffects.HUNGER);
            }
        }
    }

    private void keepEnemiesOut(LivingEntity owner, double x, double y, double z, double radius, int level) {
        String ownerTeam = getTeamName(owner);

        for (LivingEntity target : this.level().getEntitiesOfClass(LivingEntity.class,
            new AABB(x - radius - 2.5, y - 3, z - radius - 2.5, x + radius + 2.5, y + 5, z + radius + 2.5))) {
            if (target == this || target == owner) continue;

            String targetTeam = getTeamName(target);
            boolean isAlly = !targetTeam.isEmpty() && targetTeam.equals(ownerTeam);
            if (isAlly) continue;

            Vec3 center = new Vec3(x, target.getY(), z);
            Vec3 pos = new Vec3(target.getX(), target.getY(), target.getZ());
            Vec3 diff = pos.subtract(center);
            double dist = diff.length();
            if (dist < 0.0001) continue;

            Vec3 dir = diff.normalize();
            double shellOuter = radius + 1.2;

            if (dist <= shellOuter) {
                double force = dist <= radius ? 0.85 : 0.55;
                force += Math.min(0.35, level * 0.02);
                Vec3 outward = dir.scale(force);
                target.setDeltaMovement(outward.x, Math.max(target.getDeltaMovement().y, 0.12), outward.z);
                target.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 20, 2, false, false));
                target.hurtMarked = true;
            }
        }
    }

    private LivingEntity getOwnerLiving() {
        String uuid = this.getPersistentData().getString("BarrierOwnerUUID");
        if (uuid == null || uuid.isEmpty()) return null;

        for (LivingEntity living : this.level().getEntitiesOfClass(LivingEntity.class, this.getBoundingBox().inflate(256))) {
            if (living.getStringUUID().equals(uuid)) return living;
        }
        return null;
    }

    private String getTeamName(LivingEntity entity) {
        return entity.level().getScoreboard().getPlayersTeam(entity instanceof Player player ? player.getGameProfile().getName() : entity.getStringUUID()) != null
            ? entity.level().getScoreboard().getPlayersTeam(entity instanceof Player player ? player.getGameProfile().getName() : entity.getStringUUID()).getName()
            : "";
    }

    private void startEntityPhoton(String effectId, double offX, double offY, double offZ, double scale) {
        try {
            com.lowdragmc.photon.command.EntityEffectCommand command = new com.lowdragmc.photon.command.EntityEffectCommand();
            command.setLocation(ResourceLocation.parse(effectId));
            command.setEntities(List.of(this));
            command.setOffset(new Vec3(offX, offY, offZ));
            command.setRotation(Vec3.ZERO);
            command.setScale(new Vec3(scale, scale, scale));
            command.setDelay(0);
            command.setForcedDeath(false);
            command.setAllowMulti(false);
            command.setAutoRotate(com.lowdragmc.photon.client.fx.EntityEffectExecutor.AutoRotate.NONE);
            PacketDistributor.sendToAllPlayers(command);
        } catch (Exception ignored) {
        }
    }

    private void removeEntityPhoton(String effectId) {
        try {
            com.lowdragmc.photon.command.RemoveEntityEffectCommand command = new com.lowdragmc.photon.command.RemoveEntityEffectCommand();
            command.setEntities(List.of(this));
            command.setForce(true);
            command.setLocation(ResourceLocation.parse(effectId));
            PacketDistributor.sendToAllPlayers(command);
        } catch (Exception ignored) {
        }
    }

    @Override
    public void remove(RemovalReason reason) {
        if (!this.level().isClientSide()) {
            removeEntityPhoton("photon:sacred_barrier");
        }
        super.remove(reason);
    }
}