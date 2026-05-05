package net.mcreator.sins.entity;

import com.mojang.authlib.GameProfile;
import net.minecraft.commands.CommandSource;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.Connection;
import net.minecraft.network.PacketSendListener;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.PacketFlow;
import net.minecraft.network.protocol.game.ClientboundHurtAnimationPacket;
import net.minecraft.network.protocol.game.ClientboundPlayerInfoRemovePacket;
import net.minecraft.network.protocol.game.ClientboundPlayerInfoUpdatePacket;
import net.minecraft.network.protocol.game.ClientboundRotateHeadPacket;
import net.minecraft.network.protocol.game.ClientboundSetEntityDataPacket;
import net.minecraft.network.protocol.game.ClientboundSetEntityMotionPacket;
import net.minecraft.network.protocol.game.ClientboundTeleportEntityPacket;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ClientInformation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.network.CommonListenerCookie;
import net.minecraft.server.network.ServerGamePacketListenerImpl;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.MoverType;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.SwordItem;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.mcreator.sins.network.PlayPlayerAnimationMessage;
import net.mcreator.sins.network.SetAnimSpeedPayload;
import net.mcreator.sins.network.SinsModVariables;
import net.neoforged.neoforge.network.PacketDistributor;

import javax.annotation.Nullable;
import java.util.Comparator;
import java.util.List;
import java.util.UUID;

public class PlayerCloneEntity extends ServerPlayer {

    private Entity owner;
    private UUID ownerUUID;
    private LivingEntity currentTarget;
    private int targetSearchCooldown;
    private int slotIndex = 0;
    private final GameProfile skinProfile;
    private boolean isDying = false;

    // Frenzy Brain
    private int mode = 1;
    private int modeTimer;
    private int strafeSign = 1;
    private int strafeTimer;
    private int dashCooldown;

    // Battle cache
    private boolean attacking = false;
    private double attackWindow = 0;
    private double attackSwing = 0;
    private double attackID = 0;
    private double attackCount = 0;

    private static final double TELEPORT_DISTANCE = 30.0;
    private static final double TARGET_SEARCH_RADIUS = 16.0;
    private static final int TARGET_SEARCH_INTERVAL = 10;

    private static final double TOO_CLOSE = 2.2;
    private static final double CLOSE = 3.8;
    private static final double MID_MIN = 4.0;
    private static final double MID_MAX = 7.5;
    private static final double FAR = 15.0;

    private static final double SPEED_PRESS = 0.85;
    private static final double SPEED_CIRCLE = 0.78;
    private static final double SPEED_RETREAT = 0.68;
    private static final double SPEED_FAR = 1.10;

    private static final int DASH_CD_TICKS = 8;
    private static final double DASH_STRAFE_SPEED = 7.5;
    private static final double DASH_BACK_SPEED = 6.0;
    private static final double DASH_FORWARD_SPEED = 8.0;
    private static final double DASH_FORWARD_BONUS = 0.35;
    private static final double DASH_Y_BOOST = 0.18;

    private static final int MODE_MIN_T = 12;
    private static final int MODE_MAX_T = 28;
    private static final int STRAFE_MIN_T = 4;
    private static final int STRAFE_MAX_T = 10;

    public PlayerCloneEntity(ServerLevel level, GameProfile profile, Entity owner) {
        super(level.getServer(), level, profile, ClientInformation.createDefault());

        this.skinProfile = profile;
        this.owner = owner;
        this.ownerUUID = owner.getUUID();
        this.connection = createFakeConnection(level.getServer(), this);

        if (owner instanceof Player ownerPlayer) {
            copyFromOwner(ownerPlayer);
        }
    }

    @Override
    public GameProfile getGameProfile() {
        return skinProfile;
    }

    private void copyFromOwner(Player ownerPlayer) {
        double angle = Math.toRadians(ownerPlayer.getYRot() + 90 + (slotIndex * 72));
        this.setPos(
            ownerPlayer.getX() + Math.cos(angle) * 1.5,
            ownerPlayer.getY(),
            ownerPlayer.getZ() + Math.sin(angle) * 1.5
        );
        this.setYRot(ownerPlayer.getYRot());
        this.setXRot(ownerPlayer.getXRot());

        for (EquipmentSlot slot : EquipmentSlot.values()) {
            this.setItemSlot(slot, ownerPlayer.getItemBySlot(slot).copy());
        }

        this.getAttribute(Attributes.MOVEMENT_SPEED)
            .setBaseValue(ownerPlayer.getAttributeValue(Attributes.MOVEMENT_SPEED));
        this.getAttribute(Attributes.ATTACK_SPEED)
            .setBaseValue(ownerPlayer.getAttributeValue(Attributes.ATTACK_SPEED));

        if (ownerPlayer instanceof ServerPlayer sp) {
            try {
                SinsModVariables.PlayerVariables ownerVars = sp.getData(SinsModVariables.PLAYER_VARIABLES);
                SinsModVariables.PlayerVariables cloneVars = this.getData(SinsModVariables.PLAYER_VARIABLES);

                cloneVars.INDDash = ownerVars.INDDash;
                cloneVars.INDDashRegen = ownerVars.INDDashRegen;
                cloneVars.AvailableDashes = 99;
                cloneVars.AirDashesUsed = 0;
                cloneVars.DashRegenTimer = 0;
                cloneVars.Arm_heath = this.getMaxHealth();
                cloneVars.markSyncDirty();
            } catch (Exception ignored) {}
        }

        initBattleData();
    }

    private void initBattleData() {
        this.getPersistentData().putBoolean("Parry", false);
        this.getPersistentData().putBoolean("ClickParry", false);
        this.getPersistentData().putBoolean("ClickParryTrue", false);
        this.getPersistentData().putBoolean("Attacking", false);
        this.getPersistentData().putBoolean("HitUsed", false);
        this.getPersistentData().putBoolean("Unparry", false);
        this.getPersistentData().putBoolean("armregen", false);

        this.getPersistentData().putDouble("AttackWindow", 0);
        this.getPersistentData().putDouble("AttackSwing", 0);
        this.getPersistentData().putDouble("AttackWaiting", 0);
        this.getPersistentData().putDouble("AttackID", 0);
        this.getPersistentData().putDouble("AttackCount", 0);
        this.getPersistentData().putDouble("ParryID", 0);
        this.getPersistentData().putDouble("ParryBuffer", 0);
        this.getPersistentData().putDouble("parrytickanimation", 0);

        double aps = this.getAttributeValue(Attributes.ATTACK_SPEED);
        this.getPersistentData().putDouble("aps", aps);
        this.getPersistentData().putDouble("stagger", Math.max(2, 10 - aps * 2));
        this.getPersistentData().putDouble("StaggerTime", 0);
    }

    public void updateStatsFromCloneCount(int totalClones) {
        if (owner instanceof LivingEntity ownerLe) {
            double multiplier = 0.5 / totalClones;

            double ownerDamage = ownerLe.getAttributeValue(Attributes.ATTACK_DAMAGE);
            this.getAttribute(Attributes.ATTACK_DAMAGE).setBaseValue(ownerDamage * multiplier);

            double ownerMaxHP = ownerLe.getAttributeValue(Attributes.MAX_HEALTH);
            double newMaxHP = Math.max(1.0, ownerMaxHP * multiplier);

            this.getAttribute(Attributes.MAX_HEALTH).setBaseValue(newMaxHP);
            this.setHealth((float) newMaxHP);

            try {
                SinsModVariables.PlayerVariables cloneVars = this.getData(SinsModVariables.PLAYER_VARIABLES);
                cloneVars.Arm_heath = newMaxHP;
                cloneVars.markSyncDirty();
            } catch (Exception ignored) {}
        }
    }

    public void setSlotIndex(int index) {
        this.slotIndex = index;
    }

    public int getSlotIndex() {
        return slotIndex;
    }

    @Override
    public void tick() {
        this.baseTick();

        if (!this.onGround() && !this.isInWater()) {
            this.setDeltaMovement(this.getDeltaMovement().add(0, -0.08, 0));
        }
        this.setDeltaMovement(this.getDeltaMovement().multiply(0.91, 0.98, 0.91));
        this.move(MoverType.SELF, this.getDeltaMovement());

        if (this.level().isClientSide()) return;

        if (this.tickCount % 2 == 0) {
            syncToClients();
        }

        if (owner == null || !owner.isAlive()) {
            owner = findOwner();
            if (owner == null) {
                despawnWithEffects();
                return;
            }
        }

        if (this.distanceTo(owner) > TELEPORT_DISTANCE) {
            this.teleportTo(owner.getX(), owner.getY(), owner.getZ());
        }

        syncLocalAttackStateFromPData();
        tickBattleTimers();
        updateTarget();
        tickFrenzyBrain();
        tickBattleSystem();
    }

    private void syncLocalAttackStateFromPData() {
        this.attacking = this.getPersistentData().getBoolean("Attacking");
        this.attackWindow = this.getPersistentData().getDouble("AttackWindow");
        this.attackSwing = this.getPersistentData().getDouble("AttackSwing");
        this.attackID = this.getPersistentData().getDouble("AttackID");
        this.attackCount = this.getPersistentData().getDouble("AttackCount");
    }

    private void tickBattleTimers() {
        double attackWaiting = this.getPersistentData().getDouble("AttackWaiting");
        if (attackWaiting > 0) {
            this.getPersistentData().putDouble("AttackWaiting", attackWaiting - 1);
        }

        double staggerTime = this.getPersistentData().getDouble("StaggerTime");
        if (staggerTime > 0) {
            this.getPersistentData().putDouble("StaggerTime", staggerTime - 1);
        }

        double parryAnim = this.getPersistentData().getDouble("parrytickanimation");
        if (parryAnim > 0) {
            this.getPersistentData().putDouble("parrytickanimation", parryAnim - 1);
        }
    }

    private void syncToClients() {
        if (!(this.level() instanceof ServerLevel level)) return;

        for (ServerPlayer viewer : level.players()) {
            if (viewer.distanceTo(this) > 64) continue;

            try {
                if (this.tickCount % 60 == 0) {
                    ClientboundPlayerInfoUpdatePacket infoPacket =
                        ClientboundPlayerInfoUpdatePacket.createPlayerInitializing(List.of(this));
                    viewer.connection.send(infoPacket);
                }

                viewer.connection.send(new ClientboundTeleportEntityPacket(this));
                viewer.connection.send(new ClientboundRotateHeadPacket(
                    this, (byte) ((this.getYHeadRot() * 256.0F) / 360.0F)
                ));
                viewer.connection.send(new ClientboundSetEntityMotionPacket(this));
            } catch (Exception ignored) {}
        }
    }

    private void tickFrenzyBrain() {
        if (currentTarget == null || !currentTarget.isAlive()) {
            tickFollowOwner();
            return;
        }

        if (dashCooldown > 0) dashCooldown--;

        modeTimer--;
        if (modeTimer <= 0) {
            mode = (random.nextFloat() < 0.70f) ? 1 : 0;
            modeTimer = MODE_MIN_T + random.nextInt(MODE_MAX_T - MODE_MIN_T + 1);
        }

        strafeTimer--;
        if (strafeTimer <= 0) {
            strafeSign = random.nextBoolean() ? 1 : -1;
            strafeTimer = STRAFE_MIN_T + random.nextInt(STRAFE_MAX_T - STRAFE_MIN_T + 1);
        }

        Vec3 to = currentTarget.position().subtract(this.position());
        Vec3 forward = new Vec3(to.x, 0, to.z);
        double d2 = forward.lengthSqr();
        if (d2 < 1.0E-6) return;

        double dist = Math.sqrt(d2);
        Vec3 f = forward.scale(1.0 / dist);
        Vec3 right = new Vec3(-f.z, 0, f.x);

        faceTarget(currentTarget);

        if (dashCooldown <= 0 && dist < FAR) {
            float dashChance;
            if (dist < TOO_CLOSE) dashChance = 0.42f;
            else if (dist > MID_MAX) dashChance = 0.28f;
            else if (mode == 0) dashChance = 0.24f;
            else dashChance = 0.18f;

            if (random.nextFloat() < dashChance) {
                if (dist > MID_MAX) {
                    doForwardDash(f);
                } else if (dist < TOO_CLOSE && random.nextFloat() < 0.65f) {
                    doBackDash(f);
                } else {
                    doStrafeDash(f, right, strafeSign);
                }
                dashCooldown = DASH_CD_TICKS;
                return;
            }
        }

        Vec3 move;
        double speed;

        if (dist > FAR) {
            move = f;
            speed = SPEED_FAR;
        } else if (dist < TOO_CLOSE) {
            move = f.scale(-0.95).add(right.scale(strafeSign * 0.85)).normalize();
            speed = SPEED_RETREAT;
        } else {
            if (mode == 1) {
                if (dist > CLOSE) {
                    move = f.scale(1.0).add(right.scale(strafeSign * 0.30)).normalize();
                    speed = SPEED_PRESS;
                } else {
                    move = right.scale(strafeSign).add(f.scale(0.20)).normalize();
                    speed = SPEED_CIRCLE;
                }
            } else {
                if (dist < MID_MIN) {
                    move = f.scale(-0.50).add(right.scale(strafeSign * 1.10)).normalize();
                    speed = SPEED_CIRCLE;
                } else if (dist > MID_MAX) {
                    move = f.scale(0.65).add(right.scale(strafeSign * 0.95)).normalize();
                    speed = SPEED_CIRCLE;
                } else {
                    move = right.scale(strafeSign).add(f.scale(0.15)).normalize();
                    speed = SPEED_CIRCLE;
                }
            }
        }

        Vec3 vel = new Vec3(move.x * speed, this.getDeltaMovement().y, move.z * speed);

        boolean targetHigher = currentTarget.getY() > this.getY() + 0.8;
        if (this.onGround() && (this.horizontalCollision || targetHigher)) {
            vel = vel.add(0, 0.62, 0);
        }

        if (this.onGround() && Math.abs(this.getDeltaMovement().x) + Math.abs(this.getDeltaMovement().z) < 0.05 && targetHigher) {
            vel = vel.add(0, 0.20, 0);
        }

        this.setSprinting(true);
        this.setDeltaMovement(vel);
        this.hurtMarked = true;
    }

    private void tickFollowOwner() {
        if (owner == null) return;

        double dist = this.distanceTo(owner);
        faceTarget(owner);

        if (dist > 5) {
            Vec3 dir = owner.position().subtract(this.position()).normalize();
            Vec3 vel = new Vec3(dir.x * 0.5, this.getDeltaMovement().y, dir.z * 0.5);

            if (this.onGround() && this.horizontalCollision) {
                vel = vel.add(0, 0.42, 0);
            }

            this.setDeltaMovement(vel);
            this.hurtMarked = true;
        }
    }

    private void doForwardDash(Vec3 forward) {
        Vec3 dashDir = forward.normalize();
        Vec3 vel = new Vec3(
            dashDir.x * DASH_FORWARD_SPEED,
            this.getDeltaMovement().y + DASH_Y_BOOST,
            dashDir.z * DASH_FORWARD_SPEED
        );
        this.setDeltaMovement(vel);
        this.hurtMarked = true;
        applyDashTrailEffect();
        playDashAnimation("forward");
    }

    private void doStrafeDash(Vec3 forward, Vec3 right, int sign) {
        Vec3 dashDir = right.scale(sign).add(forward.scale(DASH_FORWARD_BONUS)).normalize();
        Vec3 vel = new Vec3(
            dashDir.x * DASH_STRAFE_SPEED,
            this.getDeltaMovement().y + DASH_Y_BOOST,
            dashDir.z * DASH_STRAFE_SPEED
        );
        this.setDeltaMovement(vel);
        this.hurtMarked = true;
        applyDashTrailEffect();
        playDashAnimation(sign < 0 ? "left" : "right");
    }

    private void doBackDash(Vec3 forward) {
        Vec3 dashDir = forward.scale(-1).normalize();
        Vec3 vel = new Vec3(
            dashDir.x * DASH_BACK_SPEED,
            this.getDeltaMovement().y + DASH_Y_BOOST,
            dashDir.z * DASH_BACK_SPEED
        );
        this.setDeltaMovement(vel);
        this.hurtMarked = true;
        applyDashTrailEffect();
        playDashAnimation("backward");
    }

    private void applyDashTrailEffect() {
        ResourceLocation id = ResourceLocation.fromNamespaceAndPath("sins", "dashtrail");
        ResourceKey<MobEffect> key = ResourceKey.create(Registries.MOB_EFFECT, id);
        BuiltInRegistries.MOB_EFFECT.getHolder(key).ifPresent(holder -> {
            this.addEffect(new MobEffectInstance(holder, 10, 0, false, false, false));
        });
    }

    private void playDashAnimation(String direction) {
        String animId = "sins:dash_" + direction;
        double animMult = 1.55;
        PacketDistributor.sendToPlayersTrackingEntityAndSelf(
            this, new SetAnimSpeedPayload(this.getId(), true, animMult, animId)
        );
        if (this.level() instanceof ServerLevel sl) {
            PacketDistributor.sendToPlayersInDimension(
                sl, new PlayPlayerAnimationMessage(this.getId(), animId, true, true)
            );
        }
    }

    // ═══════════════════════════════════════════════════════
    // БОЕВАЯ СИСТЕМА — ЗДЕСЬ ДЕРЖИМ CLICKPARRY ДОЛЬШЕ
    // ═══════════════════════════════════════════════════════

    private void tickBattleSystem() {
        if (currentTarget == null || !currentTarget.isAlive()) return;

        ItemStack weapon = this.getMainHandItem();
        if (!(weapon.getItem() instanceof SwordItem)) return;

        double dist = this.distanceTo(currentTarget);

        if (!this.getPersistentData().getBoolean("Parry")) {
            if (!this.getPersistentData().getBoolean("Attacking")) {
                if (this.getPersistentData().getDouble("AttackWaiting") <= 0) {
                    if (this.getPersistentData().getDouble("StaggerTime") <= 0) {
                        if (dist <= 3.4) {
                            startAttackLikePlayer();
                        }
                    }
                }
            }
        }

        if (this.getPersistentData().getBoolean("Attacking")) {
            performAttackLikePlayer();
        }
    }

    private void startAttackLikePlayer() {
        this.attackID = this.getPersistentData().getDouble("AttackID") + 1;
        this.getPersistentData().putDouble("AttackID", this.attackID);
        this.getPersistentData().putDouble("ParryID", this.getPersistentData().getDouble("ParryID") + 1);

        double locaps = this.getAttributeValue(Attributes.ATTACK_SPEED);
        this.getPersistentData().putDouble("aps", Math.max(0.1, locaps));

        double swingF = 32 / this.getPersistentData().getDouble("aps");
        double swing = Math.floor(swingF);

        double pb = Math.floor(swingF * 0.5);
        pb = Math.max(5, pb);
        pb = Math.min(10, pb);
        pb = pb + 4; // даём клону чуть больше окна клинча
        this.getPersistentData().putDouble("ParryBuffer", pb);

        if (swingF > swing) {
            swing = swing + 1;
        }
        swing = Math.max(1, swing);

        this.attackSwing = swing;
        this.attackWindow = 0;
        this.attacking = true;

        this.getPersistentData().putDouble("AttackSwing", swing);
        this.getPersistentData().putDouble("AttackWaiting", swing);
        this.getPersistentData().putDouble("AttackWindow", 0);
        this.getPersistentData().putBoolean("HitUsed", false);
        this.getPersistentData().putBoolean("ClickParry", true);
        this.getPersistentData().putBoolean("Attacking", true);

        if (this.getPersistentData().getDouble("AttackCount") == 0) {
            this.getPersistentData().putDouble("AttackCount", 1);
            this.attackCount = 1;
            playAttackAnimation("sins:attackswipeleftright");
        } else {
            this.getPersistentData().putDouble("AttackCount", 0);
            this.attackCount = 0;
            playAttackAnimation("sins:attackswiperightleft");
        }
    }

    private void performAttackLikePlayer() {
        this.attackWindow = this.getPersistentData().getDouble("AttackWindow") + 1;
        this.getPersistentData().putDouble("AttackWindow", this.attackWindow);

        double range = 3.4;
        double halfW = 0.5;
        double hitstart = Math.max(1, Math.floor(this.attackSwing * 0.25));
        double hitend = Math.max(hitstart, Math.floor(this.attackSwing * 0.5));

        // Держим ClickParry до конца хит-окна + чуть дольше
        double clickParryRelease = Math.max(this.getPersistentData().getDouble("ParryBuffer"), hitend + 2);
        if (this.attackWindow > clickParryRelease) {
            this.getPersistentData().putBoolean("ClickParry", false);
        }

        if (this.attackWindow >= hitstart && this.attackWindow <= hitend) {
            if (!this.getPersistentData().getBoolean("HitUsed")) {
                double yLow = 0;
                double yHigh = this.getEyeHeight() + 2;
                double startOff = 0.4;

                double sx = this.getX() + this.getLookAngle().x * startOff;
                double sz = this.getZ() + this.getLookAngle().z * startOff;
                double ex = this.getX() + this.getLookAngle().x * range;
                double ez = this.getZ() + this.getLookAngle().z * range;

                AABB hitbox = new AABB(
                    Math.min(sx, ex) - halfW,
                    this.getY() + yLow,
                    Math.min(sz, ez) - halfW,
                    Math.max(sx, ex) + halfW,
                    this.getY() + yHigh,
                    Math.max(sz, ez) + halfW
                );

                for (Entity target : this.level().getEntities(this, hitbox)) {
                    if (target instanceof LivingEntity && target != owner && !(target instanceof PlayerCloneEntity)) {
                        if (!target.getPersistentData().getString("LastHitById").equals(this.getStringUUID())
                            || target.getPersistentData().getDouble("LastHitAttack") != this.attackID) {

                            target.getPersistentData().putString("LastHitById", this.getStringUUID());
                            target.getPersistentData().putDouble("LastHitAttack", this.attackID);

                            double damage = this.getAttributeValue(Attributes.ATTACK_DAMAGE);
                            boolean hitResult = target.hurt(new DamageSource(
                                this.level().holderOrThrow(DamageTypes.MOB_ATTACK), this
                            ), (float) damage);

                            if (hitResult) {
                                this.getPersistentData().putBoolean("HitUsed", true);
                            }

                            this.swing(InteractionHand.MAIN_HAND);
                        }
                    }
                }
            }
        }

        if (this.attackWindow >= this.attackSwing) {
            stopAttackState();
        }
    }

    private void stopAttackState() {
        this.attacking = false;
        this.attackWindow = 0;

        this.getPersistentData().putBoolean("Attacking", false);
        this.getPersistentData().putBoolean("ClickParry", false);
        this.getPersistentData().putDouble("AttackWindow", 0);
        this.getPersistentData().putDouble("AttackWaiting", 0);
        this.getPersistentData().putBoolean("HitUsed", false);
    }

    private void playAttackAnimation(String animId) {
        double base = 1.6;
        double aps = this.getAttributeValue(Attributes.ATTACK_SPEED);
        double mult = Math.max(0.25, Math.min(3.0, aps / base));

        PacketDistributor.sendToPlayersTrackingEntityAndSelf(
            this, new SetAnimSpeedPayload(this.getId(), true, mult, animId)
        );

        if (this.level() instanceof ServerLevel sl) {
            PacketDistributor.sendToPlayersInDimension(
                sl, new PlayPlayerAnimationMessage(this.getId(), animId, true, true)
            );
        }
    }

    public void playParryFx() {
        if (!this.level().isClientSide() && this.getServer() != null) {
            this.getServer().getCommands().performPrefixedCommand(
                new CommandSourceStack(
                    CommandSource.NULL,
                    this.position(),
                    this.getRotationVector(),
                    this.level() instanceof ServerLevel ? (ServerLevel) this.level() : null,
                    4,
                    this.getName().getString(),
                    this.getDisplayName(),
                    this.level().getServer(),
                    this
                ),
                "/photon fx photon:parrydef entity @s 0 0 0 0 0 0 0.5 0.5 0.5 0 false true"
            );
        }
    }

    private Entity findOwner() {
        if (ownerUUID == null) return null;
        if (this.level() instanceof ServerLevel serverLevel) {
            return serverLevel.getEntity(ownerUUID);
        }
        return null;
    }

    private void updateTarget() {
        if (currentTarget != null && currentTarget.isAlive()
            && currentTarget != owner
            && currentTarget.distanceTo(this) < TARGET_SEARCH_RADIUS * 2) {
            return;
        }

        if (targetSearchCooldown-- > 0) return;
        targetSearchCooldown = TARGET_SEARCH_INTERVAL;

        currentTarget = this.level()
            .getEntitiesOfClass(LivingEntity.class,
                this.getBoundingBox().inflate(TARGET_SEARCH_RADIUS),
                this::isValidTarget)
            .stream()
            .min(Comparator.comparingDouble(le -> le.distanceToSqr(this)))
            .orElse(null);
    }

    private boolean isValidTarget(LivingEntity target) {
        if (target == this) return false;
        if (target == owner) return false;
        if (!target.isAlive()) return false;
        if (target instanceof PlayerCloneEntity) return false;
        return true;
    }

    private void faceTarget(Entity target) {
        Vec3 to = target.position().subtract(this.position());
        Vec3 horiz = new Vec3(to.x, 0, to.z);
        if (horiz.lengthSqr() < 1.0E-6) return;

        Vec3 dir = horiz.normalize();
        float yaw = (float) (Mth.atan2(dir.z, dir.x) * (180.0 / Math.PI)) - 90.0f;
        this.setYRot(yaw);
        this.setYHeadRot(yaw);

        double dxz = Math.sqrt(to.x * to.x + to.z * to.z);
        float pitch = (float) (-(Mth.atan2(to.y, dxz) * (180.0 / Math.PI)));
        this.setXRot(pitch);
    }

    @Override
    public boolean hurt(DamageSource source, float amount) {
        if (isDying || this.isRemoved()) return false;

        if (source.getEntity() == owner) return false;

        if (source.getEntity() instanceof PlayerCloneEntity otherClone) {
            if (otherClone.getOwnerUUID() != null && otherClone.getOwnerUUID().equals(this.ownerUUID)) {
                return false;
            }
        }

        float newHealth = this.getHealth() - amount;
        this.setHealth(newHealth);

        this.hurtMarked = true;
        this.hurtTime = 10;
        this.hurtDuration = 10;

        if (this.level() instanceof ServerLevel level) {
            for (ServerPlayer viewer : level.players()) {
                if (viewer.distanceTo(this) < 64) {
                    try {
                        viewer.connection.send(new ClientboundHurtAnimationPacket(this));
                        var nonDefault = this.getEntityData().getNonDefaultValues();
                        if (nonDefault != null) {
                            viewer.connection.send(new ClientboundSetEntityDataPacket(this.getId(), nonDefault));
                        }
                    } catch (Exception ignored) {}
                }
            }
        }

        double aps = this.getAttributeValue(Attributes.ATTACK_SPEED);
        this.getPersistentData().putDouble("aps", aps);
        this.getPersistentData().putDouble("stagger", Math.max(2, 10 - aps * 2));
        this.getPersistentData().putDouble("StaggerTime", this.getPersistentData().getDouble("stagger"));

        stopAttackState();

        if (newHealth <= 0) {
            isDying = true;
            CloneManager.onCloneDeath(this);
            despawnWithEffects();
        }

        return true;
    }

    @Override
    public void die(DamageSource source) {
        if (isDying) return;
        isDying = true;
        CloneManager.onCloneDeath(this);
        despawnWithEffects();
    }

    @Override
    public boolean isInvulnerableTo(DamageSource source) {
        return false;
    }

    @Override
    public boolean isInvulnerable() {
        return false;
    }

    @Override
    public void setInvulnerable(boolean invulnerable) {
    }

    public void despawnWithEffects() {
        if (this.level() instanceof ServerLevel level) {
            for (ServerPlayer viewer : level.players()) {
                try {
                    viewer.connection.send(new ClientboundPlayerInfoRemovePacket(List.of(this.getUUID())));
                } catch (Exception ignored) {}
            }

            level.sendParticles(ParticleTypes.POOF,
                getX(), getY() + 1, getZ(),
                20, 0.5, 1.0, 0.5, 0.05);
            level.sendParticles(ParticleTypes.SMOKE,
                getX(), getY() + 0.5, getZ(),
                10, 0.3, 0.5, 0.3, 0.02);
        }
        this.discard();
    }

    @Override public boolean isSpectator() { return false; }
    @Override public boolean isCreative() { return false; }
    @Override protected void dropEquipment() {}
    @Override protected void dropAllDeathLoot(ServerLevel level, DamageSource source) {}
    @Override public boolean shouldShowName() { return false; }

    public Entity getOwner() { return owner; }
    public UUID getOwnerUUID() { return ownerUUID; }

    private static ServerGamePacketListenerImpl createFakeConnection(MinecraftServer server, ServerPlayer player) {
        Connection fakeConnection = new Connection(PacketFlow.SERVERBOUND) {
            @Override public void send(Packet<?> packet) {}
            @Override public void send(Packet<?> packet, @Nullable PacketSendListener listener) {}
            @Override public boolean isConnected() { return true; }
        };

        return new ServerGamePacketListenerImpl(
            server,
            fakeConnection,
            player,
            new CommonListenerCookie(
                player.getGameProfile(),
                0,
                player.clientInformation(),
                false
            )
        ) {
            @Override public void send(Packet<?> packet) {}
            @Override public void send(Packet<?> packet, @Nullable PacketSendListener listener) {}
        };
    }
}