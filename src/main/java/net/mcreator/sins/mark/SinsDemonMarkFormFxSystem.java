package net.mcreator.sins.mark;

import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.tick.PlayerTickEvent;

import net.minecraft.commands.CommandSourceStack;
import net.minecraft.server.level.ServerPlayer;

import net.mcreator.sins.SinsMod;
import net.mcreator.sins.network.SinsModVariables;

@EventBusSubscriber(modid = SinsMod.MODID)
public class SinsDemonMarkFormFxSystem {

	private static final String K_LAST_STAGE = "sins_mark_fx_stage";
	private static final String K_PHOTON_DISABLED = "sins_mark_fx_photon_disabled";

	private static final String FX_ENTER_S1 = "photon:demon_form_enter_s1";
	private static final String FX_ENTER_S2 = "photon:demon_form_enter_s2";
	private static final String FX_ENTER_S3 = "photon:demon_form_enter_s3";
	private static final String FX_EXIT = "photon:demon_form_exit";

	@SubscribeEvent
	public static void onPlayerTick(PlayerTickEvent.Post event) {
		if (!(event.getEntity() instanceof ServerPlayer sp)) return;

		SinsModVariables.PlayerVariables vars = sp.getData(SinsModVariables.PLAYER_VARIABLES);

		int newStage = calcVisualStage(sp, vars);
		int oldStage = sp.getPersistentData().getInt(K_LAST_STAGE);

		if (newStage == oldStage) return;

		sp.getPersistentData().putInt(K_LAST_STAGE, newStage);

		if (oldStage > 0 && newStage == 0) {
			runPhotonFx(sp, FX_EXIT);
			return;
		}

		if (newStage == 1) {
			runPhotonFx(sp, FX_ENTER_S1);
		} else if (newStage == 2) {
			runPhotonFx(sp, FX_ENTER_S2);
		} else if (newStage == 3) {
			runPhotonFx(sp, FX_ENTER_S3);
		}
	}

	private static int calcVisualStage(ServerPlayer sp, SinsModVariables.PlayerVariables vars) {
		if ((int) vars.Demon != 1) return 0;
		if (vars.DmStage <= 0) return 0;
		if (vars.DmCd > 0) return 0;

		// ordinary visual disabled in Frenzy
		if (sp.getPersistentData().getBoolean("sins_frenzy")) return 0;

		double p = vars.DemonMark;

		if (p < 75.0) return 0;
		if (p < 112.5) return 1;
		if (p < 150.0) return 2;
		return 3; // 150+ => stage3 face visual (stage4 face same as stage3)
	}

	private static void runPhotonFx(ServerPlayer sp, String fxId) {
		if (sp.getPersistentData().getBoolean(K_PHOTON_DISABLED)) return;
		if (sp.getServer() == null) return;

		var dispatcher = sp.getServer().getCommands().getDispatcher();
		if (dispatcher.getRoot().getChild("photon") == null) {
			sp.getPersistentData().putBoolean(K_PHOTON_DISABLED, true);
			return;
		}

		String cmd = "photon fx " + fxId + " entity @s 0 0 0 0 0 0 1 1 1 0 false true xrot";

		try {
			CommandSourceStack src = sp.createCommandSourceStack().withSuppressedOutput().withPermission(4);
			sp.getServer().getCommands().performPrefixedCommand(src, cmd);
		} catch (Throwable t) {
			sp.getPersistentData().putBoolean(K_PHOTON_DISABLED, true);
		}
	}
}