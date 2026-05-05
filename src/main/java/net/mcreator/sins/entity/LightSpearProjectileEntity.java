package net.mcreator.sins.entity;

import com.lowdragmc.photon.client.fx.EntityEffectExecutor;
import com.lowdragmc.photon.command.BlockEffectCommand;
import net.mcreator.sins.network.SinsModVariables;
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

import java.util.List;

public class LightSpearProjectileEntity extends AbstractArrow implements ItemSupplier {
	public LightSpearProjectileEntity(EntityType<? extends LightSpearProjectileEntity> type, Level level) {
		super(type, level);
		this.pickup = Pickup.DISALLOWED;
		this.setBaseDamage(0);
	}

	@Override
	protected void doPostHurtEffects(LivingEntity living) {
	}

	@Override
	protected void onHitEntity(EntityHitResult result) {
		if (this.level().isClientSide()) {
			this.discard();
			return;
		}

		Entity owner = this.getOwner();
		Entity hitEntity = result.getEntity();
		int level = this.getPersistentData().getInt("SkillLevel");
		double magicPower = owner != null ? owner.getData(SinsModVariables.PLAYER_VARIABLES).MagicPower : 0;

		// DIRECT DAMAGE: 4 + level * 1.0 + MagicPower / 4.0
		// Base: 4, Level bonus: 1.0 per level, MagicPower bonus: 0.25 per MP
		// MP=100 -> +25, MP=500 -> +125
		double directDamage = 4.0 + level * 1.0 + magicPower / 4.0;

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
		if (this.level().isClientSide()) {
			this.discard();
			return;
		}

		Entity owner = this.getOwner();
		int level = this.getPersistentData().getInt("SkillLevel");
		double magicPower = owner != null ? owner.getData(SinsModVariables.PLAYER_VARIABLES).MagicPower : 0;

		// EXPLOSION RADIUS: 8.5 + level * 0.2
		double radius = 8.5 + level * 0.2;

		// EXPLOSION DAMAGE: 7 + level * 1.5 + MagicPower / 3.0
		// Base: 7, Level bonus: 1.5 per level, MagicPower bonus: 0.33 per MP
		// MP=100 -> +33, MP=500 -> +166
		double damage = 7.0 + level * 1.5 + magicPower / 3.0;

		// EXPLOSION FX SCALE: 3.2 + level * 0.12
		sendBlockPhoton(this.level(), x, y, z, "photon:light_spear_explosion", 0, 0, 0, 3.2 + level * 0.12);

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
		if (!(source instanceof LivingEntity sourceLiving) || !(target instanceof LivingEntity targetLiving))
			return false;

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
			if (!(level instanceof ServerLevel serverLevel))
				return;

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
		} catch (Exception ignored) {
		}
	}

	@Override
	public void tick() {
		super.tick();

		// Виртуальные параметры коллизии: физический хитбокс стрелы не меняем.
		int skillLevel = Math.max(1, this.getPersistentData().getInt("SkillLevel"));
		double visualScale = 1.2 + skillLevel * 0.05;
		this.getPersistentData().putDouble("CollisionBaseRadius", 0.45);
		this.getPersistentData().putDouble("CollisionVisualScale", visualScale);
		this.getPersistentData().putDouble("CollisionPowerBonus", 2.0 + skillLevel * 0.15);

		this.setDeltaMovement(0, -2.5, 0);
		this.hurtMarked = true;

		if (this.tickCount > 100) {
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
