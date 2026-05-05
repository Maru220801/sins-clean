package net.mcreator.sins.procedures;

import net.neoforged.neoforge.network.PacketDistributor;
import net.neoforged.neoforge.event.tick.EntityTickEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.bus.api.Event;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.network.chat.Component;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.CommandSource;

import net.mcreator.sins.network.SinsModVariables;
import net.mcreator.sins.network.PlayPlayerAnimationMessage;
import net.mcreator.sins.init.SinsModMobEffects;
import net.mcreator.sins.SinsMod;

import javax.annotation.Nullable;

@EventBusSubscriber
public class MedSitTickProcedure {
	@SubscribeEvent
	public static void onEntityTick(EntityTickEvent.Pre event) {
		execute(event, event.getEntity().level(), event.getEntity().getX(), event.getEntity().getY(), event.getEntity().getZ(), event.getEntity());
	}

	public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
		execute(null, world, x, y, z, entity);
	}

	private static void execute(@Nullable Event event, LevelAccessor world, double x, double y, double z, Entity entity) {
		if (entity == null)
			return;
		if (entity.getData(SinsModVariables.PLAYER_VARIABLES).meditation == true) {
			if (entity.getData(SinsModVariables.PLAYER_VARIABLES).EXPLEVELUP > entity.getData(SinsModVariables.PLAYER_VARIABLES).EXP) {
				{
					Entity _ent = entity;
					_ent.teleportTo(x, y, z);
					if (_ent instanceof ServerPlayer _serverPlayer)
						_serverPlayer.connection.teleport(x, y, z, _ent.getYRot(), _ent.getXRot());
				}
				SinsMod.queueServerWork(1, () -> {
					{
						Entity _ent = entity;
						_ent.teleportTo(x, y, z);
						if (_ent instanceof ServerPlayer _serverPlayer)
							_serverPlayer.connection.teleport(x, y, z, _ent.getYRot(), _ent.getXRot());
					}
				});
				if (entity.getData(SinsModVariables.PLAYER_VARIABLES).MeditationCurrent >= entity.getData(SinsModVariables.PLAYER_VARIABLES).meditationneed + 20 * entity.getData(SinsModVariables.PLAYER_VARIABLES).Meditation) {
					{
						SinsModVariables.PlayerVariables _vars = entity.getData(SinsModVariables.PLAYER_VARIABLES);
						_vars.spirit = entity.getData(SinsModVariables.PLAYER_VARIABLES).spirit + 1;
						_vars.Meditation = entity.getData(SinsModVariables.PLAYER_VARIABLES).Meditation + 1;
						_vars.MeditationCurrent = 0;
						_vars.markSyncDirty();
					}
				}
				if (entity.getPersistentData().getDouble("Tick") >= 20) {
					{
						SinsModVariables.PlayerVariables _vars = entity.getData(SinsModVariables.PLAYER_VARIABLES);
						_vars.MeditationCurrent = entity.getData(SinsModVariables.PLAYER_VARIABLES).MeditationCurrent + 1;
						_vars.markSyncDirty();
					}
					entity.getPersistentData().putDouble("Tick", 0);
					if (entity.getData(SinsModVariables.PLAYER_VARIABLES).ManaBurst + 25 <= entity.getData(SinsModVariables.PLAYER_VARIABLES).max_mana) {
						{
							SinsModVariables.PlayerVariables _vars = entity.getData(SinsModVariables.PLAYER_VARIABLES);
							_vars.ManaBurst = entity.getData(SinsModVariables.PLAYER_VARIABLES).ManaBurst + 25;
							_vars.markSyncDirty();
						}
					}
				}
				if (!(entity instanceof LivingEntity _livEnt5 && _livEnt5.hasEffect(SinsModMobEffects.ED_MEDITATION))) {
					if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
						_entity.addEffect(new MobEffectInstance(SinsModMobEffects.ED_MEDITATION, 45, 1));
				}
				entity.getPersistentData().putDouble("Tick", (entity.getPersistentData().getDouble("Tick") + 1));
			} else if (entity.getData(SinsModVariables.PLAYER_VARIABLES).EXPLEVELUP <= entity.getData(SinsModVariables.PLAYER_VARIABLES).EXP) {
				if (entity.getPersistentData().getDouble("ticklevelup") < 100) {
					entity.getPersistentData().putDouble("ticklevelup", (entity.getPersistentData().getDouble("ticklevelup") + 1));
					if (entity instanceof Player) {
						if (entity.level().isClientSide()) {
							CompoundTag data = entity.getPersistentData();
							data.putString("PlayerCurrentAnimation", "sins:levelup");
							data.putBoolean("OverrideCurrentAnimation", false);
							data.putBoolean("FirstPersonAnimation", true);
						} else {
							PacketDistributor.sendToPlayersInDimension((ServerLevel) entity.level(), new PlayPlayerAnimationMessage(entity.getId(), "sins:levelup", false, true));
						}
					}
					{
						Entity _ent = entity;
						if (!_ent.level().isClientSide() && _ent.getServer() != null) {
							_ent.getServer().getCommands().performPrefixedCommand(new CommandSourceStack(CommandSource.NULL, _ent.position(), _ent.getRotationVector(), _ent.level() instanceof ServerLevel ? (ServerLevel) _ent.level() : null, 4,
									_ent.getName().getString(), _ent.getDisplayName(), _ent.level().getServer(), _ent), "/photon fx photon:levelupproc entity @s 0 -2 0 0 0 0 2 2 2 0 true true");
						}
					}
				} else {
					if (entity instanceof Player) {
						if (entity.level().isClientSide()) {
							CompoundTag data = entity.getPersistentData();
							data.putString("PlayerCurrentAnimation", "sins:medbreath");
							data.putBoolean("OverrideCurrentAnimation", true);
							data.putBoolean("FirstPersonAnimation", true);
						} else {
							PacketDistributor.sendToPlayersInDimension((ServerLevel) entity.level(), new PlayPlayerAnimationMessage(entity.getId(), "sins:medbreath", true, true));
						}
					}
					entity.getPersistentData().putDouble("ticklevelup", 0);
					{
						SinsModVariables.PlayerVariables _vars = entity.getData(SinsModVariables.PLAYER_VARIABLES);
						_vars.meditation = false;
						_vars.Level = entity.getData(SinsModVariables.PLAYER_VARIABLES).Level + 1;
						_vars.markSyncDirty();
					}
					if (entity instanceof Player _player && !_player.level().isClientSide())
						_player.displayClientMessage(Component.literal("LEVEL UP!"), true);
					{
						SinsModVariables.PlayerVariables _vars = entity.getData(SinsModVariables.PLAYER_VARIABLES);
						_vars.EXP = 0;
						_vars.EXPLEVELUP = entity.getData(SinsModVariables.PLAYER_VARIABLES).EXPLEVELUP + entity.getData(SinsModVariables.PLAYER_VARIABLES).Level;
						_vars.markSyncDirty();
					}
					SinsMod.queueServerWork((int) 0.1, () -> {
						{
							Entity _ent = entity;
							_ent.teleportTo(x, y, z);
							if (_ent instanceof ServerPlayer _serverPlayer)
								_serverPlayer.connection.teleport(x, y, z, _ent.getYRot(), _ent.getXRot());
						}
					});
					if (entity.getData(SinsModVariables.PLAYER_VARIABLES).Giant == 1) {
						{
							Entity _ent = entity;
							if (!_ent.level().isClientSide() && _ent.getServer() != null) {
								_ent.getServer().getCommands().performPrefixedCommand(new CommandSourceStack(CommandSource.NULL, _ent.position(), _ent.getRotationVector(), _ent.level() instanceof ServerLevel ? (ServerLevel) _ent.level() : null, 4,
										_ent.getName().getString(), _ent.getDisplayName(), _ent.level().getServer(), _ent), "/photon fx photon:levelup entity @s 0 -2 0 0 0 0 2 2 2 0 true true");
							}
						}
					} else {
						{
							Entity _ent = entity;
							if (!_ent.level().isClientSide() && _ent.getServer() != null) {
								_ent.getServer().getCommands().performPrefixedCommand(new CommandSourceStack(CommandSource.NULL, _ent.position(), _ent.getRotationVector(), _ent.level() instanceof ServerLevel ? (ServerLevel) _ent.level() : null, 4,
										_ent.getName().getString(), _ent.getDisplayName(), _ent.level().getServer(), _ent), "/photon fx photon:levelup entity @s 0 -2 0 0 0 0 0.7 0.7 0.7 0 true true");
							}
						}
					}
				}
			}
		} else {
			entity.getPersistentData().putDouble("Tick", 0);
		}
	}
}