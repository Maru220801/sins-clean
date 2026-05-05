package net.mcreator.sins.procedures;

import net.neoforged.neoforge.network.PacketDistributor;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.nbt.CompoundTag;

import net.mcreator.sins.network.SinsModVariables;
import net.mcreator.sins.network.PlayPlayerAnimationMessage;
import net.mcreator.sins.init.SinsModMobEffects;
import net.mcreator.sins.SinsMod;

public class MeditationPriNazhatiiKlavishiProcedure {
	public static void execute(LevelAccessor world, Entity entity) {
		if (entity == null)
			return;
		entity.getPersistentData().putDouble("leveluptick", 0);
		if (entity.onGround()) {
			if (entity.getData(SinsModVariables.PLAYER_VARIABLES).EXP < entity.getData(SinsModVariables.PLAYER_VARIABLES).EXPLEVELUP) {
				{
					SinsModVariables.PlayerVariables _vars = entity.getData(SinsModVariables.PLAYER_VARIABLES);
					_vars.MeditationPose = true;
					_vars.markSyncDirty();
				}
				if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
					_entity.addEffect(new MobEffectInstance(SinsModMobEffects.VIS_EF_MED, 9999, 1, false, false));
				if (entity instanceof Player) {
					if (entity.level().isClientSide()) {
						CompoundTag data = entity.getPersistentData();
						data.putString("PlayerCurrentAnimation", "sins:medsit");
						data.putBoolean("OverrideCurrentAnimation", true);
						data.putBoolean("FirstPersonAnimation", true);
					} else {
						PacketDistributor.sendToPlayersInDimension((ServerLevel) entity.level(), new PlayPlayerAnimationMessage(entity.getId(), "sins:medsit", true, true));
					}
				}
				SinsMod.queueServerWork((int) 28.4, () -> {
					if (entity.getData(SinsModVariables.PLAYER_VARIABLES).MeditationPose == true) {
						{
							SinsModVariables.PlayerVariables _vars = entity.getData(SinsModVariables.PLAYER_VARIABLES);
							_vars.meditation = true;
							_vars.markSyncDirty();
						}
					}
				});
			} else {
				{
					SinsModVariables.PlayerVariables _vars = entity.getData(SinsModVariables.PLAYER_VARIABLES);
					_vars.meditation = true;
					_vars.markSyncDirty();
				}
			}
		}
	}
}