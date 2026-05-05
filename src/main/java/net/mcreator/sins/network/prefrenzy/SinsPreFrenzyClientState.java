package net.mcreator.sins.client.prefrenzy;

import net.minecraft.util.Mth;

import net.mcreator.sins.network.prefrenzy.S2CPreFrenzyPromptPayload;

import java.util.Random;

public class SinsPreFrenzyClientState {
	private static final Random RNG = new Random();

	public static boolean active = false;
	public static boolean visible = false;

	public static int nonce = 0;
	public static byte expected = 0;

	public static int totalTicks = 0;
	public static int leftTicks = 0;

	public static long promptStartGameTime = -1;
	public static int promptStartLeftTicks = 0;
	public static int promptStartTotalTicks = 0;

	public static float posX = 0.5f;
	public static float posY = 0.5f;

	public static void on(S2CPreFrenzyPromptPayload msg) {
		// если уже идёт настоящий Frenzy - не включаем pre overlay
		try {
			if (net.mcreator.sins.network.frenzy.SinsFrenzyClientState.frenzyActive) {
				stop();
				return;
			}
		} catch (Throwable ignored) {
		}

		active = true;

		boolean newNonce = msg.nonce() != nonce;

		if (msg.nonce() < nonce && visible) return;

		nonce = msg.nonce();
		visible = msg.visible();

		expected = msg.expected();
		totalTicks = Math.max(0, msg.totalTicks());
		leftTicks = Math.max(0, msg.leftTicks());

		promptStartGameTime = -1;
		promptStartLeftTicks = leftTicks;
		promptStartTotalTicks = totalTicks;

		if (newNonce && visible && totalTicks > 0) {
			posX = 0.35f + RNG.nextFloat() * 0.30f;
			posY = 0.30f + RNG.nextFloat() * 0.40f;
		}

		if (!visible && totalTicks == 0 && leftTicks == 0) {
			// скрытый пакет можно использовать как stop signal
			stop();
		}
	}

	public static void stop() {
		active = false;
		visible = false;
		expected = 0;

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
		int aa = Mth.clamp((int)(a * 255.0f), 0, 255);
		return (aa << 24) | (rgb & 0x00FFFFFF);
	}
}