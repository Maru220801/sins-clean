package net.mcreator.sins.entity;

import net.neoforged.neoforge.event.entity.RegisterSpawnPlacementsEvent;

import net.minecraft.world.level.Level;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.AnimationState;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.InteractionHand;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.core.registries.BuiltInRegistries;

import net.mcreator.sins.procedures.ChastiefolPriShchielchkiePKMPoSushchnostiProcedure;
import net.mcreator.sins.procedures.ChastiefolPriObnovlieniiTikaSushchnostiProcedure;
import net.mcreator.sins.client.model.animations.chastiefolAnimation;

public class ChastiefolEntity extends PathfinderMob {

	public static final EntityDataAccessor<String> TEXTURE = SynchedEntityData.defineId(ChastiefolEntity.class, EntityDataSerializers.STRING);
	public static final EntityDataAccessor<Integer> ANIM = SynchedEntityData.defineId(ChastiefolEntity.class, EntityDataSerializers.INT);
	public final AnimationState animationState0 = new AnimationState();
	public final AnimationState animationState1 = new AnimationState();
	public final AnimationState animationState2 = new AnimationState();
	public final AnimationState animationState3 = new AnimationState();
	public final AnimationState animationState4 = new AnimationState();
	public final AnimationState animationState5 = new AnimationState();

	public ChastiefolEntity(EntityType<ChastiefolEntity> type, Level world) {
		super(type, world);
		xpReward = 0;
		setNoAi(true);
		setPersistenceRequired();
	}

	@Override
	public void onSyncedDataUpdated(EntityDataAccessor<?> data) {
		if (ANIM.equals(data)) {
			switch (this.entityData.get(ANIM)) {
				case -1 :
					this.animationState0.stop();
					break;
				case -2 :
					this.animationState1.stop();
					break;
				case -3 :
					this.animationState2.stop();
					break;
				case -4 :
					this.animationState3.stop();
					break;
				case -5 :
					this.animationState4.stop();
					break;
				case -6 :
					this.animationState5.stop();
					break;
				case 0 :
					this.animationState0.start(this.tickCount);
					break;
				case 1 :
					this.animationState1.start(this.tickCount);
					break;
				case 2 :
					this.animationState2.start(this.tickCount);
					break;
				case 3 :
					this.animationState3.start(this.tickCount);
					break;
				case 4 :
					this.animationState4.start(this.tickCount);
					break;
				case 5 :
					this.animationState5.start(this.tickCount);
					break;
			}
		}
		super.onSyncedDataUpdated(data);
	}

	@Override
	protected void defineSynchedData(SynchedEntityData.Builder builder) {
		super.defineSynchedData(builder);
		builder.define(TEXTURE, "chastiefol");
		builder.define(ANIM, 0);
	}

	public void setTexture(String texture) {
		this.entityData.set(TEXTURE, texture);
	}

	public String getTexture() {
		return this.entityData.get(TEXTURE);
	}

	@Override
	public boolean removeWhenFarAway(double distanceToClosestPlayer) {
		return false;
	}

	@Override
	public SoundEvent getHurtSound(DamageSource ds) {
		return BuiltInRegistries.SOUND_EVENT.get(ResourceLocation.parse("entity.generic.hurt"));
	}

	@Override
	public SoundEvent getDeathSound() {
		return BuiltInRegistries.SOUND_EVENT.get(ResourceLocation.parse("entity.generic.death"));
	}

	@Override
	public boolean hurt(DamageSource damagesource, float amount) {
		if (damagesource.is(DamageTypes.FALL))
			return false;
		if (damagesource.is(DamageTypes.DROWN))
			return false;
		return super.hurt(damagesource, amount);
	}

	@Override
	public void addAdditionalSaveData(CompoundTag compound) {
		super.addAdditionalSaveData(compound);
		compound.putString("Texture", this.getTexture());
	}

	@Override
	public void readAdditionalSaveData(CompoundTag compound) {
		super.readAdditionalSaveData(compound);
		if (compound.contains("Texture"))
			this.setTexture(compound.getString("Texture"));
	}

	@Override
	public InteractionResult mobInteract(Player sourceentity, InteractionHand hand) {
		ItemStack itemstack = sourceentity.getItemInHand(hand);
		InteractionResult retval = InteractionResult.sidedSuccess(this.level().isClientSide());
		super.mobInteract(sourceentity, hand);
		double x = this.getX();
		double y = this.getY();
		double z = this.getZ();
		Entity entity = this;
		Level world = this.level();

		ChastiefolPriShchielchkiePKMPoSushchnostiProcedure.execute(entity, sourceentity);
		return retval;
	}

	@Override
	public void tick() {
		super.tick();
		if (this.level().isClientSide()) {
			if (this.animationState0.isStarted()) {
				float elapsedSeconds = this.animationState0.getAccumulatedTime() / 1000.0F;
				if (elapsedSeconds >= chastiefolAnimation.defencestart.lengthInSeconds()) {
					if (!chastiefolAnimation.defencestart.looping())
						this.animationState0.stop();
					else
						this.animationState0.start(this.tickCount);
				}
			}
			if (this.animationState1.isStarted()) {
				float elapsedSeconds = this.animationState1.getAccumulatedTime() / 1000.0F;
				if (elapsedSeconds >= chastiefolAnimation.defenceactive.lengthInSeconds()) {
					if (!chastiefolAnimation.defenceactive.looping())
						this.animationState1.stop();
					else
						this.animationState1.start(this.tickCount);
				}
			}
			if (this.animationState2.isStarted()) {
				float elapsedSeconds = this.animationState2.getAccumulatedTime() / 1000.0F;
				if (elapsedSeconds >= chastiefolAnimation.defencedisable.lengthInSeconds()) {
					if (!chastiefolAnimation.defencedisable.looping())
						this.animationState2.stop();
					else
						this.animationState2.start(this.tickCount);
				}
			}
			if (this.animationState3.isStarted()) {
				float elapsedSeconds = this.animationState3.getAccumulatedTime() / 1000.0F;
				if (elapsedSeconds >= chastiefolAnimation.rotation.lengthInSeconds()) {
					if (!chastiefolAnimation.rotation.looping())
						this.animationState3.stop();
					else
						this.animationState3.start(this.tickCount);
				}
			}
			if (this.animationState4.isStarted()) {
				float elapsedSeconds = this.animationState4.getAccumulatedTime() / 1000.0F;
				if (elapsedSeconds >= chastiefolAnimation.AttackRotation.lengthInSeconds()) {
					if (!chastiefolAnimation.AttackRotation.looping())
						this.animationState4.stop();
					else
						this.animationState4.start(this.tickCount);
				}
			}
			if (this.animationState5.isStarted()) {
				float elapsedSeconds = this.animationState5.getAccumulatedTime() / 1000.0F;
				if (elapsedSeconds >= chastiefolAnimation.AttackStop.lengthInSeconds()) {
					if (!chastiefolAnimation.AttackStop.looping())
						this.animationState5.stop();
					else
						this.animationState5.start(this.tickCount);
				}
			}
		}
	}

	@Override
	public void baseTick() {
		super.baseTick();
		ChastiefolPriObnovlieniiTikaSushchnostiProcedure.execute(this.level(), this.getX(), this.getY(), this.getZ(), this);
	}

	@Override
	public boolean isPushedByFluid() {
		double x = this.getX();
		double y = this.getY();
		double z = this.getZ();
		Level world = this.level();
		Entity entity = this;
		return false;
	}

	@Override
	public boolean isPushable() {
		return false;
	}

	@Override
	protected void doPush(Entity entityIn) {
	}

	@Override
	protected void pushEntities() {
	}

	public static void init(RegisterSpawnPlacementsEvent event) {
	}

	public static AttributeSupplier.Builder createAttributes() {
		AttributeSupplier.Builder builder = Mob.createMobAttributes();
		builder = builder.add(Attributes.MOVEMENT_SPEED, 1);
		builder = builder.add(Attributes.MAX_HEALTH, 200);
		builder = builder.add(Attributes.ARMOR, 0);
		builder = builder.add(Attributes.ATTACK_DAMAGE, 0);
		builder = builder.add(Attributes.FOLLOW_RANGE, 16);
		builder = builder.add(Attributes.STEP_HEIGHT, 0.6);
		return builder;
	}
}