package net.mcreator.sins.procedures;

import net.neoforged.neoforge.network.PacketDistributor;
import net.neoforged.neoforge.event.entity.living.LivingIncomingDamageEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.bus.api.ICancellableEvent;
import net.neoforged.bus.api.Event;

import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.util.RandomSource;
import net.minecraft.util.Mth;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.CommandSource;

import net.mcreator.sins.network.SinsModVariables;
import net.mcreator.sins.network.PlayPlayerAnimationMessage;
import net.mcreator.sins.init.SinsModMobEffects;

import javax.annotation.Nullable;

@EventBusSubscriber
public class PlayerEscapeHitProcedure {
	@SubscribeEvent
	public static void onEntityAttacked(LivingIncomingDamageEvent event) {
		if (event.getEntity() != null) {
			execute(event, event.getEntity(), event.getSource().getDirectEntity(), event.getSource().getEntity());
		}
	}

	public static void execute(Entity entity, Entity immediatesourceentity, Entity sourceentity) {
		execute(null, entity, immediatesourceentity, sourceentity);
	}

	private static void execute(@Nullable Event event, Entity entity, Entity immediatesourceentity, Entity sourceentity) {
		if (entity == null || immediatesourceentity == null || sourceentity == null)
			return;

		// Только игрок
		if (!(entity instanceof Player player))
			return;

		// Только ближние (как у тебя было): directEntity == sourceEntity
		if (immediatesourceentity != sourceentity)
			return;

		SinsModVariables.PlayerVariables vars = entity.getData(SinsModVariables.PLAYER_VARIABLES);

		double RandomEscape = 0;

		// ===========================
		// 1) Расчёт шанса уклонения
		// ===========================
		if (vars.INDplayerescape < 0)
			return;

		// Для Giant: если эффект уже есть - не даём повторно прокнуть (как у тебя)
		if (vars.Giant == 1) {
			if (entity instanceof LivingEntity le && le.hasEffect(SinsModMobEffects.GIANT_EF))
				return;
		}

		RandomEscape = Mth.nextInt(RandomSource.create(), 0, 100);

		if (RandomEscape > vars.INDplayerescape)
			return;

		// ===========================
		// 2) Уклонение сработало -> отменяем урон
		// ===========================
		if (event instanceof ICancellableEvent _cancellable) {
			_cancellable.setCanceled(true);
		}

		// ===========================
		// 3) Визуал/эффекты (как у тебя)
		// ===========================
		if (vars.Giant == 1) {
			// Giant: металл-эффект
			if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
				_entity.addEffect(new MobEffectInstance(SinsModMobEffects.GIANT_EF, 20, 1, true, false));
		} else if (vars.Giant == 0) {
			// Обычный: трейл + анимация
			if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
				_entity.addEffect(new MobEffectInstance(SinsModMobEffects.DASHTRAIL, 10, 1));

			if (Mth.nextInt(RandomSource.create(), 0, 1) == 1) {
				if (entity.level().isClientSide()) {
					CompoundTag data = entity.getPersistentData();
					data.putString("PlayerCurrentAnimation", "sins:playerescapeattackright");
					data.putBoolean("OverrideCurrentAnimation", true);
					data.putBoolean("FirstPersonAnimation", true);
				} else {
					PacketDistributor.sendToPlayersInDimension((ServerLevel) entity.level(),
							new PlayPlayerAnimationMessage(entity.getId(), "sins:playerescapeattackright", true, true));
				}
			} else {
				if (entity.level().isClientSide()) {
					CompoundTag data = entity.getPersistentData();
					data.putString("PlayerCurrentAnimation", "sins:playerescapeattackleft");
					data.putBoolean("OverrideCurrentAnimation", true);
					data.putBoolean("FirstPersonAnimation", true);
				} else {
					PacketDistributor.sendToPlayersInDimension((ServerLevel) entity.level(),
							new PlayPlayerAnimationMessage(entity.getId(), "sins:playerescapeattackleft", true, true));
				}
			}
		}

		// ===========================
		// 4) Reversal Arts (контратака после уклонения)
		// Активен один стиль: vars.ReversalStyle
		// И чтобы работало - нужно, чтобы соответствующий IND... был 1 (выучено)
		// ===========================
		// Работает только если атакующий - живой (есть кого бить/толкать/дебаффать)
		if (sourceentity instanceof LivingEntity attacker) {
			int style = (int) vars.ReversalStyle;

			// 1) Shadow Step: после уклонения +30% скорости на 2 сек
			if (style == 1 && vars.INDShadowStep >= 1) {
				// Таймер обработается отдельным тиковым хендлером (StyleCombatHandler),
				// либо можешь потом сам сделать.
				player.getPersistentData().putInt("sins_shadow_step_ticks", 40);
			}
			// 2) Rebound Strike: после уклонения удар + сильный отталкивание
			else if (style == 2 && vars.INDReboundStrike >= 1) {
				if (!player.level().isClientSide()) {
					attacker.hurt(player.damageSources().playerAttack(player), 4.0f);

					double dx = attacker.getX() - player.getX();
					double dz = attacker.getZ() - player.getZ();
					attacker.knockback(1.8f, dx, dz);
				}
			}
			// 3) Solar Plexus: после уклонения удар + "стан" ~0.5 сек (имитация)
			else if (style == 3 && vars.INDSolarPlexus >= 1) {
				if (!player.level().isClientSide()) {
					attacker.hurt(player.damageSources().playerAttack(player), 2.0f);

					// Имитация стана: сильный slowdown/weakness/blindness на 10 тиков (~0.5 сек)
					attacker.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 10, 10, false, false));
					attacker.addEffect(new MobEffectInstance(MobEffects.WEAKNESS, 10, 10, false, false));
					attacker.addEffect(new MobEffectInstance(MobEffects.BLINDNESS, 10, 0, false, false));
				}
			}
		}

	}
}