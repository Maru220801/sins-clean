package net.mcreator.sins.entity;

import net.mcreator.sins.network.SinsModVariables;

import net.minecraft.commands.CommandSource;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.arguments.EntityAnchorArgument;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.AbstractArrow;
import net.minecraft.world.entity.projectile.ItemSupplier;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.Vec3;

public class MassHolySpearProjectileEntity extends AbstractArrow implements ItemSupplier {

    public MassHolySpearProjectileEntity(EntityType<? extends MassHolySpearProjectileEntity> type, Level level) {
        super(type, level);
        this.pickup = Pickup.DISALLOWED;
        this.setBaseDamage(0);
        this.setNoGravity(true);
    }

    @Override
    public boolean isNoGravity() {
        return true;
    }

    @Override
    protected void doPostHurtEffects(LivingEntity living) {
    }

    @Override
    protected boolean canHitEntity(Entity entity) {
        if (this.getPersistentData().getBoolean("IsForming"))
            return false;
        return super.canHitEntity(entity);
    }

    @Override
    public void tick() {
        boolean isForming = this.getPersistentData().getBoolean("IsForming");

        if (isForming) {
            this.baseTick();
            if (!this.level().isClientSide()) {
                tickFormation();
            }
        } else {
            super.tick();
            if (!this.level().isClientSide()) {
                tickFlight();
            }
        }
    }

    private void tickFormation() {
        int formTicks = this.getPersistentData().getInt("FormationTicks");
        formTicks--;
        this.getPersistentData().putInt("FormationTicks", formTicks);

        int casterID = this.getPersistentData().getInt("CasterID");
        Entity caster = this.level().getEntity(casterID);

        if (caster == null) {
            this.discard();
            return;
        }

        float yawRad = (float) Math.toRadians(caster.getYRot());
        double backDist = this.getPersistentData().getDouble("BackDistance");
        double sideOff = this.getPersistentData().getDouble("SideOffset");
        double heightOff = this.getPersistentData().getDouble("HeightOffset");

        double behindX = Mth.sin(yawRad) * backDist;
        double behindZ = -Mth.cos(yawRad) * backDist;

        double sideX = Mth.cos(yawRad) * sideOff;
        double sideZ = Mth.sin(yawRad) * sideOff;

        this.xOld = this.getX();
        this.yOld = this.getY();
        this.zOld = this.getZ();

        this.setPos(
                caster.getX() + behindX + sideX,
                caster.getY() + 1.3 + heightOff,
                caster.getZ() + behindZ - sideZ
        );
        this.setDeltaMovement(Vec3.ZERO);

        Vec3 look = caster.getLookAngle();
        this.lookAt(EntityAnchorArgument.Anchor.EYES, new Vec3(
                this.getX() + look.x * 10,
                this.getY() + look.y * 10,
                this.getZ() + look.z * 10
        ));

        if (!this.getPersistentData().getBoolean("FxSpawned")) {
            double mainScale = this.getPersistentData().getDouble("FxScaleMain");
            double secondScale = this.getPersistentData().getDouble("FxScaleSecond");

            runPhotonCommand("photon:mass_holy_spear", mainScale, "look");
            runPhotonCommand("photon:mass_holy_spear_fx", secondScale, "forward");

            this.getPersistentData().putBoolean("FxSpawned", true);
        }

        // Пока формируется, виртуальный радиус/сила меньше, но уже зависят от визуального масштаба.
        double formingVisual = Math.max(0.8, this.getPersistentData().getDouble("FxScaleMain"));
        this.getPersistentData().putDouble("CollisionBaseRadius", 0.30);
        this.getPersistentData().putDouble("CollisionVisualScale", formingVisual);
        this.getPersistentData().putDouble("CollisionPowerCoef", 0.9);

        if (formTicks <= 0) {
            this.getPersistentData().putBoolean("IsForming", false);

            Vec3 launchDir = caster.getLookAngle().normalize();
            int level = this.getPersistentData().getInt("SkillLevel");
            float speed = 2.2f + level * 0.1f;

            this.lookAt(EntityAnchorArgument.Anchor.EYES, new Vec3(
                    this.getX() + launchDir.x * 10,
                    this.getY() + launchDir.y * 10,
                    this.getZ() + launchDir.z * 10
            ));

            this.shoot(launchDir.x, launchDir.y, launchDir.z, speed, 0f);
        }
    }

    private void tickFlight() {
        this.hurtMarked = true;

        Vec3 motion = this.getDeltaMovement();
        if (motion.lengthSqr() > 0.0001) {
            this.lookAt(EntityAnchorArgument.Anchor.EYES, new Vec3(
                    this.getX() + motion.x * 10,
                    this.getY() + motion.y * 10,
                    this.getZ() + motion.z * 10
            ));
        }

        // В полете используем визуальный масштаб из FX и апаем силу от уровня.
        int level = Math.max(1, this.getPersistentData().getInt("SkillLevel"));
        double visual = Math.max(1.0, this.getPersistentData().getDouble("FxScaleMain"));
        this.getPersistentData().putDouble("CollisionBaseRadius", 0.36);
        this.getPersistentData().putDouble("CollisionVisualScale", visual);
        this.getPersistentData().putDouble("CollisionPowerBonus", level * 0.25);

        if (this.tickCount > 60) {
            this.discard();
        }
    }

    private void runPhotonCommand(String effectId, double scale, String autoRotate) {
        if (this.level().isClientSide() || this.getServer() == null)
            return;

        String cmd = "/photon fx " + effectId + " entity @s 0 0 0 0 0 0 "
                + scale + " " + scale + " " + scale + " 0 false false " + autoRotate;

        this.getServer().getCommands().performPrefixedCommand(
                new CommandSourceStack(CommandSource.NULL, this.position(), this.getRotationVector(),
                        this.level() instanceof ServerLevel ? (ServerLevel) this.level() : null,
                        4, this.getName().getString(), this.getDisplayName(), this.level().getServer(), this),
                cmd
        );
    }

    @Override
    protected void onHitEntity(EntityHitResult result) {
        if (this.level().isClientSide()) {
            this.discard();
            return;
        }

        Entity owner = this.getOwner();
        Entity hitEntity = result.getEntity();

        if (owner != null && hitEntity == owner)
            return;
        if (owner != null && isSameParty(owner, hitEntity))
            return;

        int level = this.getPersistentData().getInt("SkillLevel");
        double magicPower = owner != null ? owner.getData(SinsModVariables.PLAYER_VARIABLES).MagicPower : 0;
        double directDamage = 2.0 + level * 0.8 + magicPower / 6.0;

        if (owner instanceof LivingEntity ownerLiving && hitEntity instanceof LivingEntity targetLiving) {
            targetLiving.hurt(ownerLiving.damageSources().mobAttack(ownerLiving), (float) directDamage);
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
        Entity owner = this.getOwner();
        int level = this.getPersistentData().getInt("SkillLevel");
        double magicPower = owner != null ? owner.getData(SinsModVariables.PLAYER_VARIABLES).MagicPower : 0;

        double radius = 1.0 + level * 0.08;
        double damage = 3.0 + level * 0.9 + magicPower / 5.0;

        for (LivingEntity target : this.level().getEntitiesOfClass(LivingEntity.class,
                new AABB(x - radius, y - radius, z - radius, x + radius, y + radius, z + radius))) {
            if (owner != null && target == owner)
                continue;
            if (owner != null && isSameParty(owner, target))
                continue;

            if (owner instanceof LivingEntity ownerLiving) {
                target.hurt(ownerLiving.damageSources().mobAttack(ownerLiving), (float) damage);
            } else {
                target.hurt(this.damageSources().magic(), (float) damage);
            }
        }

        this.discard();
    }

    private boolean isSameParty(Entity source, Entity target) {
        if (!(source instanceof LivingEntity) || !(target instanceof LivingEntity))
            return false;

        if (source instanceof Player sp && target instanceof Player tp) {
            var sv = sp.getData(SinsModVariables.PLAYER_VARIABLES);
            var tv = tp.getData(SinsModVariables.PLAYER_VARIABLES);
            if (sv.In_party && tv.In_party) {
                String a = sv.party_id;
                String b = tv.party_id;
                if (a != null && !a.isEmpty() && a.equals(b))
                    return true;
            }
        }

        String teamA = getTeamName((LivingEntity) source);
        String teamB = getTeamName((LivingEntity) target);
        return !teamA.isEmpty() && teamA.equals(teamB);
    }

    private String getTeamName(LivingEntity entity) {
        var team = entity.level().getScoreboard().getPlayersTeam(
                entity instanceof Player p ? p.getGameProfile().getName() : entity.getStringUUID()
        );
        return team != null ? team.getName() : "";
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