package net.mcreator.sins.entity;

import com.lowdragmc.photon.client.fx.EntityEffectExecutor;
import com.lowdragmc.photon.command.EntityEffectCommand;
import com.lowdragmc.photon.command.RemoveEntityEffectCommand;
import net.mcreator.sins.network.SinsModVariables;
import net.mcreator.sins.skills.MagicScaling;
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

public class SmallKovchegEntity extends PathfinderMob {
	public SmallKovchegEntity(EntityType<? extends SmallKovchegEntity> type, Level level) {
		super(type, level);
		this.setNoAi(true);
		this.setInvisible(true);
		this.setPersistenceRequired();
		this.noPhysics = true;
		this.xpReward = 0;
	}

	public static AttributeSupplier.Builder createAttributes() {
		return Mob.createMobAttributes()
			.add(Attributes.MAX_HEALTH, 80.0)
			.add(Attributes.MOVEMENT_SPEED, 0.0)
			.add(Attributes.KNOCKBACK_RESISTANCE, 1.0)
			.add(Attributes.FOLLOW_RANGE, 0.0);
	}

	public static void init(RegisterSpawnPlacementsEvent event) {}

	public static boolean canSpawn(EntityType<SmallKovchegEntity> entityType, ServerLevelAccessor world, MobSpawnType reason, net.minecraft.core.BlockPos pos, net.minecraft.util.RandomSource random) {
		return reason == MobSpawnType.MOB_SUMMONED;
	}

	public String getTexture() { return "air"; }

	@Override
	public boolean checkSpawnRules(LevelAccessor world, MobSpawnType spawnType) {
		return spawnType == MobSpawnType.MOB_SUMMONED;
	}

	@Override
	public boolean isInvisible() { return true; }

	@Override
	public boolean isInvisibleTo(Player player) { return true; }

	@Override
	public boolean isPushable() { return false; }

	@Override
	protected void doPush(Entity entity) {}

	@Override
	public void push(double x, double y, double z) {}

	@Override
	public void knockback(double strength, double xRatio, double zRatio) {}

	@Override
	public void tick() {
		super.tick();

		if (this.level().isClientSide()) return;

		LivingEntity owner = getOwnerLiving();
		LivingEntity target = getTargetLiving();
		if (owner == null || target == null || !target.isAlive()) {
			this.discard();
			return;
		}

		boolean allyMode = this.getPersistentData().getBoolean("ArkAllyMode");
		int level = Math.max(1, this.getPersistentData().getInt("ArkLevel"));
		double radius = 1.5;

		this.setDeltaMovement(0, 0, 0);
		this.setPos(target.getX(), target.getY(), target.getZ());

		if (!this.getPersistentData().getBoolean("ArkFxStarted")) {
			startEntityPhoton("photon:kovcheg", 0, 1.0, 0, 1.2 + level * 0.06);
			this.getPersistentData().putBoolean("ArkFxStarted", true);
		}

		if (allyMode) {
			handleAllyMode(owner, target, level);
		} else {
			handleEnemyMode(owner, target, level, radius);
		}

		int life = this.getPersistentData().getInt("ArkLife");
		if (life > 0) {
			life--;
			this.getPersistentData().putInt("ArkLife", life);
			if (life <= 0) this.discard();
		}
	}

	private void handleAllyMode(LivingEntity owner, LivingEntity target, int level) {
		double magicPower = owner.getData(SinsModVariables.PLAYER_VARIABLES).MagicPower;

		// HEALING: 5 + level * 1.0 + MagicPower / 5.0
		// Base: 5, Level bonus: 1.0 per level, MagicPower bonus: 0.2 per MP
		// MP=100 -> +20, MP=500 -> +100
		double heal = 5.0 + level * 1.0 + magicPower / 5.0;

		if (this.tickCount % 10 == 0) target.heal((float) heal);

		if (!owner.getPersistentData().getBoolean("SmallArkHolding")) {
			this.discard();
		}
	}

	private void handleEnemyMode(LivingEntity owner, LivingEntity target, int level, double radius) {
		double magicPower = owner.getData(SinsModVariables.PLAYER_VARIABLES).MagicPower;

		// DAMAGE: 4 + level * 1.1 + MagicPower / 5.0
		// Base: 4, Level bonus: 1.1 per level, MagicPower bonus: 0.2 per MP
		// MP=100 -> +20, MP=500 -> +100
		double damage = 4.0 + level * 1.1 + magicPower / 5.0;

		if (this.tickCount % 10 == 0) {
			target.hurt(this.level().damageSources().indirectMagic(this, owner), (float) damage);
		}

		Vec3 center = new Vec3(this.getX(), this.getY() + 1.0, this.getZ());
		Vec3 targetPos = target.position().add(0, 1.0, 0);
		Vec3 fromCenter = targetPos.subtract(center);
		double dist = fromCenter.length();

		if (dist > radius) {
			Vec3 inward = fromCenter.normalize().scale(-0.18);
			target.setDeltaMovement(inward.x, Math.min(target.getDeltaMovement().y, 0.05), inward.z);
		} else {
			Vec3 softCenter = fromCenter.lengthSqr() > 0.001 ? fromCenter.normalize().scale(-0.05) : Vec3.ZERO;
			target.setDeltaMovement(target.getDeltaMovement().scale(0.4).add(softCenter.x, 0, softCenter.z));
		}

		target.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 10, 6, false, false));
		target.hurtMarked = true;
	}

	private LivingEntity getOwnerLiving() {
		String uuid = this.getPersistentData().getString("ArkOwnerUUID");
		if (uuid == null || uuid.isEmpty()) return null;

		for (LivingEntity living : this.level().getEntitiesOfClass(LivingEntity.class, this.getBoundingBox().inflate(256))) {
			if (living.getStringUUID().equals(uuid)) return living;
		}
		return null;
	}

	private LivingEntity getTargetLiving() {
		String uuid = this.getPersistentData().getString("ArkTargetUUID");
		if (uuid == null || uuid.isEmpty()) return null;

		for (LivingEntity living : this.level().getEntitiesOfClass(LivingEntity.class, this.getBoundingBox().inflate(256))) {
			if (living.getStringUUID().equals(uuid)) return living;
		}
		return null;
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
		} catch (Exception ignored) {}
	}

	private void removeEntityPhoton(String effectId) {
		try {
			com.lowdragmc.photon.command.RemoveEntityEffectCommand command = new com.lowdragmc.photon.command.RemoveEntityEffectCommand();
			command.setEntities(List.of(this));
			command.setForce(true);
			command.setLocation(ResourceLocation.parse(effectId));
			PacketDistributor.sendToAllPlayers(command);
		} catch (Exception ignored) {}
	}

	@Override
	public void remove(RemovalReason reason) {
		if (!this.level().isClientSide()) removeEntityPhoton("photon:kovcheg");
		super.remove(reason);
	}
}
