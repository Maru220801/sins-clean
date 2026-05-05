package net.mcreator.sins.network.frenzy;

import net.minecraft.util.Mth;

import java.util.Random;

public class SinsFrenzyClientState {
	private static final Random RNG = new Random();

	public static boolean frenzyActive = false;

	public static int nonce = 0;
	public static boolean visible = false;

	public static byte expected = 0;
	public static int rage = 0;
	public static int streak = 0;

	public static int totalTicks = 0;
	public static int leftTicks = 0;

	public static long promptStartGameTime = -1;
	public static int promptStartLeftTicks = 0;
	public static int promptStartTotalTicks = 0;

	public static float posX = 0.5f;
	public static float posY = 0.5f;

	public static void onPrompt(S2CQtePromptPayload msg) {
		frenzyActive = true;

		// При входе в настоящий Frenzy всегда рубим PreFrenzy визуал
		try {
			net.mcreator.sins.client.prefrenzy.SinsPreFrenzyClientState.stop();
		} catch (Throwable ignored) {
		}

		boolean newNonce = msg.nonce() != nonce;

		// Не игнорим пакет из-за меньшего nonce, если это единственный стартовый пакет.
		// Но если nonce реально старее и уже идёт другой prompt, оставим защиту.
		if (msg.nonce() < nonce && visible) return;

		nonce = msg.nonce();
		visible = msg.visible();

		expected = msg.expected();
		rage = msg.rage();
		streak = msg.streak();

		totalTicks = Math.max(0, msg.totalTicks());
		leftTicks = Math.max(0, msg.leftTicks());

		promptStartGameTime = -1;
		promptStartLeftTicks = leftTicks;
		promptStartTotalTicks = totalTicks;

		if (newNonce && visible && totalTicks > 0) {
			posX = 0.35f + RNG.nextFloat() * 0.30f;
			posY = 0.30f + RNG.nextFloat() * 0.40f;
		}
	}

	public static void onFrenzyEnd(S2CFrenzyEndPayload msg) {
		frenzyActive = false;
		visible = false;

		// ВАЖНО: полный сброс визуального состояния
		expected = 0;
		rage = 0;
		streak = 0;

		totalTicks = 0;
		leftTicks = 0;

		promptStartGameTime = -1;
		promptStartLeftTicks = 0;
		promptStartTotalTicks = 0;
	}

	public static char expectedChar(byte idx) {
		return switch (idx) {
			case 0 -> 'W';
			case 1 -> 'A';
			case 2 -> 'S';
			default -> 'D';
		};
	}

	public static int alphaARGB(float a, int rgb) {
		int aa = Mth.clamp((int) (a * 255.0f), 0, 255);
		return (aa << 24) | (rgb & 0x00FFFFFF);
	}
}