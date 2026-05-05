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

public class StarfallProjectileEntity extends AbstractArrow implements ItemSupplier {
	public StarfallProjectileEntity(EntityType<? extends StarfallProjectileEntity> type, Level level) {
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
	protected void onHitEntity(EntityHitResult result) {
		if (this.level().isClientSide()) {
			this.discard();
			return;
		}

		explodeAt(result.getEntity().getX(), result.getEntity().getY(), result.getEntity().getZ());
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

		// EXPLOSION RADIUS: 1.5 + level * 0.05
		double radius = 1.5 + level * 0.05;

		// EXPLOSION DAMAGE: 3.5 + level * 0.8 + MagicPower / 6.0
		// Base: 3.5, Level bonus: 0.8 per level, MagicPower bonus: 0.167 per MP
		// MP=100 -> +16.7, MP=500 -> +83.3
		double damage = 3.5 + level * 0.8 + magicPower / 6.0;

		// FX SCALE: 0.55 + level * 0.03
		sendBlockPhoton(this.level(), x, y, z, "photon:starfall_explosion", 0, 0, 0, 0.55 + level * 0.03);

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

		// Виртуальные параметры коллизии: учитываем визуальный масштаб метеора.
		int skillLevel = Math.max(1, this.getPersistentData().getInt("SkillLevel"));
		double visualScale = 0.8 + skillLevel * 0.04;
		this.getPersistentData().putDouble("CollisionBaseRadius", 0.38);
		this.getPersistentData().putDouble("CollisionVisualScale", visualScale);


		// Спиральное движение при падении
		double angle = this.tickCount * 0.9;
		double spiralRadius = 0.6;
		double offsetX = Math.cos(angle) * spiralRadius;
		double offsetZ = Math.sin(angle) * spiralRadius;

		Vec3 motion = this.getDeltaMovement();
		this.setDeltaMovement(motion.x * 0.92 + offsetX * 0.08, -1.1, motion.z * 0.92 + offsetZ * 0.08);
		this.hurtMarked = true;

		if (this.tickCount > 80) {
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
