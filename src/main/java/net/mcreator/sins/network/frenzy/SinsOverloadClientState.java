package net.mcreator.sins.network.frenzy;

public class SinsOverloadClientState {
	public static boolean active = false;
	public static float intensity = 0.0f;
	public static long lastBeatGameTime = -1;
	public static long lastTinnitusGameTime = -1;

	public static void on(S2COverloadWarningPayload msg) {
		active = msg.active();
		intensity = msg.intensity();

		if (!active) {
			intensity = 0.0f;
			lastBeatGameTime = -1;
			lastTinnitusGameTime = -1;
		}
	}
}