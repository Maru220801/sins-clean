package net.mcreator.sins.entity;

import net.mcreator.sins.skills.MagicScaling;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.AbstractArrow;
import net.minecraft.world.entity.projectile.ItemSupplier;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.network.PacketDistributor;

public class HeavenlyJudgmentProjectileEntity extends AbstractArrow implements ItemSupplier {
    public HeavenlyJudgmentProjectileEntity(EntityType<? extends HeavenlyJudgmentProjectileEntity> type, Level level) {
        super(type, level);
        this.pickup = Pickup.DISALLOWED;
        this.setBaseDamage(0);
    }

    @Override
    protected void doPostHurtEffects(LivingEntity living) {}

    @Override
    protected void onHitEntity(EntityHitResult result) {
        if (this.level().isClientSide()) {
            this.discard();
            return;
        }

        Entity owner = this.getOwner();
        Entity hitEntity = result.getEntity();
        int chargeTicks = this.getPersistentData().getInt("ChargeTicks");
        double chargePower = Math.min(chargeTicks, 100) / 100.0;

        double dmgMul = MagicScaling.damageMultiplier(owner);
        double directDamage = (6.0 + chargePower * 10.0) * dmgMul;

        if (hitEntity instanceof LivingEntity targetLiving) {
            if (owner instanceof LivingEntity ownerLiving) {
                targetLiving.hurt(this.level().damageSources().indirectMagic(this, ownerLiving), (float) directDamage);
            } else {
                targetLiving.hurt(this.damageSources().magic(), (float) directDamage);
            }
        }

        explodeAt(hitEntity.getX(), hitEntity.getY(), hitEntity.getZ());
    }

    @Override
    protected void onHitBlock(net.minecraft.world.phys.BlockHitResult result) {
        if (this.level().isClientSide()) {
            this.discard();
            return;
        }
        Vec3 hit = result.getLocation();
        explodeAt(hit.x, hit.y, hit.z);
    }

    private void explodeAt(double x, double y, double z) {
        if (this.level().isClientSide()) {
            this.discard();
            return;
        }

        Entity owner = this.getOwner();
        int chargeTicks = this.getPersistentData().getInt("ChargeTicks");

        double chargePower = Math.min(chargeTicks, 100) / 100.0;
        double dmgMul = MagicScaling.damageMultiplier(owner);
        double radiusMul = MagicScaling.radiusMultiplier(owner);

        double radius = (4.0 + chargePower * 12.0) * radiusMul;
        double damage = (10.0 + chargePower * 20.0) * dmgMul;
        double explosionScale = (0.2 + chargePower * 2.8) * radiusMul;

        sendBlockPhoton(this.level(), x, y, z, "photon:heavenly_judgment_explosion", 0, 0, 0, explosionScale);

        for (LivingEntity target : this.level().getEntitiesOfClass(LivingEntity.class,
            new AABB(x - radius, y - 2, z - radius, x + radius, y + 10, z + radius))) {
            if (owner != null && target == owner) continue;
            if (owner != null && isSameParty(owner, target)) continue;

            if (owner instanceof LivingEntity ownerLiving) {
                target.hurt(this.level().damageSources().indirectMagic(this, ownerLiving), (float) damage);
            } else {
                target.hurt(this.damageSources().magic(), (float) damage);
            }
        }

        this.discard();
    }

    private boolean isSameParty(Entity source, Entity target) {
        if (!(source instanceof LivingEntity sourceLiving) || !(target instanceof LivingEntity targetLiving)) return false;

        String teamA = getTeamName(sourceLiving);
        String teamB = getTeamName(targetLiving);
        return !teamA.isEmpty() && teamA.equals(teamB);
    }

    private String getTeamName(LivingEntity entity) {
        return entity.level().getScoreboard().getPlayersTeam(entity instanceof Player player ? player.getGameProfile().getName() : entity.getStringUUID()) != null
            ? entity.level().getScoreboard().getPlayersTeam(entity instanceof Player player ? player.getGameProfile().getName() : entity.getStringUUID()).getName()
            : "";
    }

    private void sendBlockPhoton(Level level, double x, double y, double z, String effectId, double addX, double addY, double addZ, double scale) {
        try {
            if (!(level instanceof ServerLevel serverLevel)) return;

            BlockPos pos = BlockPos.containing(x, y, z);
            double offX = x - pos.getX();
            double offY = y - pos.getY();
            double offZ = z - pos.getZ();

            com.lowdragmc.photon.command.BlockEffectCommand command = new com.lowdragmc.photon.command.BlockEffectCommand();
            command.setLocation(ResourceLocation.parse(effectId));
            command.setPos(pos);
            command.setOffset(new Vec3(offX + addX, offY + addY, offZ + addZ));
            command.setRotation(Vec3.ZERO);
            command.setScale(new Vec3(scale, scale, scale));
            command.setDelay(0);
            command.setForcedDeath(false);
            command.setAllowMulti(true);
            command.setCheckState(false);

            PacketDistributor.sendToPlayersTrackingChunk(serverLevel, new ChunkPos(pos), command);
        } catch (Exception ignored) {}
    }

    @Override
    public void tick() {
        super.tick();

        int chargeTicks = this.getPersistentData().getInt("ChargeTicks");
        double chargePower = Math.min(chargeTicks, 100) / 100.0;

        // Виртуальные параметры для коллизий: масштабируются от заряда, а не от физ. hitbox.
        this.getPersistentData().putDouble("CollisionBaseRadius", 0.45 + chargePower * 0.95);
        this.getPersistentData().putDouble("CollisionVisualScale", 1.0 + chargePower * 2.2);
        this.getPersistentData().putDouble("CollisionPowerCoef", 1.0 + chargePower * 0.35);
        this.getPersistentData().putInt("HoldTicks", chargeTicks);

        this.setDeltaMovement(0, -9.0, 0);
        this.hurtMarked = true;

        if (this.tickCount > 120) {
            this.discard();
        }
    }

    @Override
    protected ItemStack getDefaultPickupItem() {
        return ItemStack.EMPTY;
    }

    @Override
    public ItemStack getItem() {
        return ItemStack.EMPTY;
    }
}