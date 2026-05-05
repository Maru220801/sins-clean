package net.mcreator.sins.mark;

import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.living.LivingDeathEvent;
import net.neoforged.neoforge.event.entity.player.PlayerEvent;

import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.monster.Enemy;
import net.minecraft.world.entity.player.Player;

import net.mcreator.sins.SinsMod;
import net.mcreator.sins.network.SinsModVariables;

@EventBusSubscriber(modid = SinsMod.MODID)
public class SinsMarkUnlockSystem {

	// persistent keys (на игроке)
	public static final String K_AWAKENED = "sins_mark_awakened";
	public static final String K_KILL_UNLOCKED = "sins_mark_kill_unlocked";
	public static final String K_PEACE = "sins_mark_peace_kills";
	public static final String K_HOSTILE = "sins_mark_hostile_kills";

	// чтобы не спамить сообщениями
	private static final String K_MSG_CD = "sins_mark_msg_cd";

	private static final int NEED_PEACE = 100;
	private static final int NEED_HOSTILE = 100;

	@SubscribeEvent
	public static void onClone(PlayerEvent.Clone event) {
		// ВАЖНО: persistentData может не переноситься на нового игрока после смерти, поэтому копируем вручную
		if (!(event.getEntity() instanceof ServerPlayer clone)) return;
		if (!(event.getOriginal() instanceof ServerPlayer original)) return;

		var o = original.getPersistentData();
		var c = clone.getPersistentData();

		c.putBoolean(K_AWAKENED, o.getBoolean(K_AWAKENED));
		c.putBoolean(K_KILL_UNLOCKED, o.getBoolean(K_KILL_UNLOCKED));
		c.putInt(K_PEACE, o.getInt(K_PEACE));
		c.putInt(K_HOSTILE, o.getInt(K_HOSTILE));
		c.putInt(K_MSG_CD, o.getInt(K_MSG_CD));
	}

	public static boolean isAwakened(ServerPlayer sp) {
		return sp.getPersistentData().getBoolean(K_AWAKENED);
	}

	public static int peaceKills(ServerPlayer sp) {
		return sp.getPersistentData().getInt(K_PEACE);
	}

	public static int hostileKills(ServerPlayer sp) {
		return sp.getPersistentData().getInt(K_HOSTILE);
	}

	public static void resetProgress(ServerPlayer sp) {
		sp.getPersistentData().putBoolean(K_AWAKENED, false);
		sp.getPersistentData().putBoolean(K_KILL_UNLOCKED, false);
		sp.getPersistentData().putInt(K_PEACE, 0);
		sp.getPersistentData().putInt(K_HOSTILE, 0);
		sp.getPersistentData().putInt(K_MSG_CD, 0);
	}

	public static void forceAwaken(ServerPlayer sp) {
		sp.getPersistentData().putBoolean(K_AWAKENED, true);
		sp.getPersistentData().putBoolean(K_KILL_UNLOCKED, true);
	}

	@SubscribeEvent
	public static void onPlayerTick(net.neoforged.neoforge.event.tick.PlayerTickEvent.Post event) {
		if (!(event.getEntity() instanceof ServerPlayer sp)) return;

		SinsModVariables.PlayerVariables vars = sp.getData(SinsModVariables.PLAYER_VARIABLES);
		if ((int) vars.Demon != 1) return;

		// msg cooldown tick
		int cd = sp.getPersistentData().getInt(K_MSG_CD);
		if (cd > 0) sp.getPersistentData().putInt(K_MSG_CD, cd - 1);

		boolean awakened = sp.getPersistentData().getBoolean(K_AWAKENED);
		if (awakened) return;

		boolean killUnlocked = sp.getPersistentData().getBoolean(K_KILL_UNLOCKED);

		// включаем счётчик только после Meditation >= 5
		if (!killUnlocked && vars.Meditation >= 5) {
			sp.getPersistentData().putBoolean(K_KILL_UNLOCKED, true);
			sp.getPersistentData().putInt(K_PEACE, 0);
			sp.getPersistentData().putInt(K_HOSTILE, 0);
			sp.displayClientMessage(Component.literal("Demon Mark: kill counter unlocked (need 100 peaceful + 100 hostile)."), false);
		}
	}

	@SubscribeEvent
	public static void onKill(LivingDeathEvent event) {
		LivingEntity dead = event.getEntity();
		DamageSource src = event.getSource();
		Entity killer = src.getEntity();
		if (!(killer instanceof ServerPlayer sp)) return;

		SinsModVariables.PlayerVariables vars = sp.getData(SinsModVariables.PLAYER_VARIABLES);
		if ((int) vars.Demon != 1) return;

		// не считаем убийства игроков
		if (dead instanceof Player) return;

		// если уже awakened — не надо считать
		if (sp.getPersistentData().getBoolean(K_AWAKENED)) return;

		// считать только после unlock (Meditation>=5)
		if (!sp.getPersistentData().getBoolean(K_KILL_UNLOCKED)) return;

		boolean hostile = dead instanceof Enemy;
		boolean peaceful = !hostile;

		if (hostile) {
			sp.getPersistentData().putInt(K_HOSTILE, sp.getPersistentData().getInt(K_HOSTILE) + 1);
		} else if (peaceful) {
			sp.getPersistentData().putInt(K_PEACE, sp.getPersistentData().getInt(K_PEACE) + 1);
		}

		int p = sp.getPersistentData().getInt(K_PEACE);
		int h = sp.getPersistentData().getInt(K_HOSTILE);

		// прогресс (actionbar, но не каждый тик — только по убийствам, терпимо)
		sp.displayClientMessage(Component.literal("Demon Mark progress: Peaceful " + p + "/" + NEED_PEACE + " | Hostile " + h + "/" + NEED_HOSTILE), true);

		if (p >= NEED_PEACE && h >= NEED_HOSTILE) {
			sp.getPersistentData().putBoolean(K_AWAKENED, true);
			sp.displayClientMessage(Component.literal("Demon Mark AWAKENED!"), false);
		}
	}

	// чтобы сервер мог мягко объяснить "метка ещё не открыта"
	public static void tellLocked(ServerPlayer sp) {
		int cd = sp.getPersistentData().getInt(K_MSG_CD);
		if (cd > 0) return;
		sp.getPersistentData().putInt(K_MSG_CD, 40); // раз в 2 секунды
		sp.displayClientMessage(Component.literal("Demon Mark is locked. Need Meditation>=5 then 100 peaceful + 100 hostile kills."), true);
	}
}