package net.mcreator.sins.procedures;

import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.item.SwordItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.CommandSource;

import net.mcreator.sins.network.SinsModVariables;
import net.mcreator.sins.init.SinsModMobEffects;
import net.mcreator.sins.entity.ChastiefolEntity;

import java.util.Comparator;

public class LKMClickBattleSystemProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
		if (entity == null)
			return;
		if (entity.getData(SinsModVariables.PLAYER_VARIABLES).Fairy == 1) {
			{
				final Vec3 _center = new Vec3(x, y, z);
				for (Entity entityiterator : world.getEntitiesOfClass(Entity.class, new AABB(_center, _center).inflate(256 / 2d), e -> true).stream().sorted(Comparator.comparingDouble(_entcnd -> _entcnd.distanceToSqr(_center))).toList()) {
					if (!(entityiterator.getPersistentData().getString("ChastiefolStatte")).equals("Heal")) {
						if (entityiterator instanceof ChastiefolEntity) {
							if ((entityiterator.getPersistentData().getString("ChastiefolUUID")).equals(entity.getStringUUID())) {
								if (entityiterator instanceof ChastiefolEntity _ent4) {
									_ent4.getEntityData().set(ChastiefolEntity.ANIM, 1000);
									_ent4.getEntityData().set(ChastiefolEntity.ANIM, 4);
								}
								entityiterator.getPersistentData().putDouble("AttackTime", 0);
								{
									Entity _ent = entityiterator;
									if (!_ent.level().isClientSide() && _ent.getServer() != null) {
										_ent.getServer().getCommands().performPrefixedCommand(new CommandSourceStack(CommandSource.NULL, _ent.position(), _ent.getRotationVector(),
												_ent.level() instanceof ServerLevel ? (ServerLevel) _ent.level() : null, 4, _ent.getName().getString(), _ent.getDisplayName(), _ent.level().getServer(), _ent),
												"/photon fx photon:chastiefolver entity @s 0 0 0 0 90 0 1 1 1 0 false false xrot");
									}
								}
							}
						}
					}
				}
			}
		}
		if ((entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getItem() instanceof SwordItem
				|| entity instanceof LivingEntity _livEnt10 && _livEnt10.hasEffect(SinsModMobEffects.GODLIGHTBLADE) && (entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getItem() == Blocks.AIR.asItem()) {
			if (entity.getPersistentData().getBoolean("Parry") == false) {
				if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
					_entity.addEffect(new MobEffectInstance(SinsModMobEffects.SWORDBLACKFLAME, 30, 1));
			}
		}
	}
}