package net.mcreator.sins.fairyforest;

import net.minecraft.commands.CommandSourceStack;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.phys.Vec3;

import java.util.Locale;

/**
 * Реальные вызовы Photon через серверную команду.
 * Большой купол всегда спавнится ОТ ИСТОЧНИКА леса, а не от края радиуса.
 */
public class FairyForestBarrierPhotonHooks {

	private FairyForestBarrierPhotonHooks() {}

	public static void spawnBarrierShellOpen(ServerLevel level, Vec3 sourcePos) {
		removePhoton(level, "fairy_barrier_shell_closed", sourcePos);
		removePhoton(level, "fairy_barrier_shell_open", sourcePos);
		runPhotonBarrierShell(level, "fairy_barrier_shell_open", sourcePos, 640.0, 640.0, 640.0);
	}

	public static void spawnBarrierShellClosed(ServerLevel level, Vec3 sourcePos) {
		removePhoton(level, "fairy_barrier_shell_open", sourcePos);
		removePhoton(level, "fairy_barrier_shell_closed", sourcePos);
		runPhotonBarrierShell(level, "fairy_barrier_shell_closed", sourcePos, 640.0, 640.0, 640.0);
	}

	public static void spawnBarrierImpact(ServerLevel level, Vec3 pos, FairyForestSavedData d) {
		runPhotonFull(level, "fairy_barrier_hit", pos, 1.0, 1.0, 1.0);
	}

	public static void spawnBarrierPush(ServerLevel level, Vec3 pos, FairyForestSavedData d) {
		runPhotonFull(level, "fairy_barrier_push", pos, 1.0, 1.0, 1.0);
	}

	public static void spawnBarrierCollapse(ServerLevel level, Vec3 sourcePos, FairyForestSavedData d) {
		removePhoton(level, "fairy_barrier_shell_open", sourcePos);
		removePhoton(level, "fairy_barrier_shell_closed", sourcePos);
		runPhotonFull(level, "fairy_barrier_break", sourcePos, 640.0, 640.0, 640.0);
	}

	public static void spawnSourceShieldOn(ServerLevel level, Vec3 sourcePos) {
		Vec3 below = sourcePos.add(0.0, -1.0, 0.0);
		removePhoton(level, "fairy_source_shield_off", below);
		removePhoton(level, "fairy_source_shield_on", below);
		runPhotonLocal(level, "fairy_source_shield_on", below, 1.0, 1.0, 1.0);
	}

	public static void spawnSourceShieldOff(ServerLevel level, Vec3 sourcePos) {
		Vec3 below = sourcePos.add(0.0, -1.0, 0.0);
		removePhoton(level, "fairy_source_shield_on", below);
		removePhoton(level, "fairy_source_shield_off", below);
		runPhotonLocal(level, "fairy_source_shield_off", below, 1.0, 1.0, 1.0);
	}

	public static void spawnSanctuarySeal(ServerLevel level, Vec3 pos) {
		runPhotonFull(level, "fairy_sanctuary_seal", pos, 1.0, 1.0, 1.0);
	}

	public static void spawnSanctuaryUnseal(ServerLevel level, Vec3 pos) {
		runPhotonLocal(level, "fairy_sanctuary_unseal", pos, 1.0, 1.0, 1.0);
	}

	private static void runPhotonBarrierShell(ServerLevel level, String effectName, Vec3 pos, double sx, double sy, double sz) {
		runPhoton(level, effectName, pos, sx, sy, sz, false, false, true);
	}

	private static void runPhotonLocal(ServerLevel level, String effectName, Vec3 pos, double sx, double sy, double sz) {
		runPhoton(level, effectName, pos, sx, sy, sz, false, false, true);
	}

	private static void runPhotonFull(ServerLevel level, String effectName, Vec3 pos, double sx, double sy, double sz) {
		runPhoton(level, effectName, pos, sx, sy, sz, false, false, true);
	}

	private static void runPhoton(ServerLevel level, String effectName, Vec3 pos, double sx, double sy, double sz, boolean b1, boolean b2, boolean b3) {
		if (level == null || level.getServer() == null || effectName == null || effectName.isEmpty() || pos == null) return;

		BlockPos blockPos = BlockPos.containing(pos);

		CommandSourceStack source = level.getServer()
			.createCommandSourceStack()
			.withLevel(level)
			.withPosition(Vec3.atCenterOf(blockPos))
			.withPermission(4)
			.withSuppressedOutput();

		String cmd = String.format(
			Locale.ROOT,
			"photon fx photon:%s block %d %d %d 0 0 0 0 0 0 %.2f %.2f %.2f 0 %s %s %s",
			effectName,
			blockPos.getX(),
			blockPos.getY(),
			blockPos.getZ(),
			sx,
			sy,
			sz,
			Boolean.toString(b1),
			Boolean.toString(b2),
			Boolean.toString(b3)
		);

		level.getServer().getCommands().performPrefixedCommand(source, cmd);
	}

	private static void removePhoton(ServerLevel level, String effectName, Vec3 pos) {
		if (level == null || level.getServer() == null || effectName == null || effectName.isEmpty() || pos == null) return;

		BlockPos blockPos = BlockPos.containing(pos);

		CommandSourceStack source = level.getServer()
			.createCommandSourceStack()
			.withLevel(level)
			.withPosition(Vec3.atCenterOf(blockPos))
			.withPermission(4)
			.withSuppressedOutput();

		String cmd = String.format(
			Locale.ROOT,
			"photon fx remove block %d %d %d true photon:%s",
			blockPos.getX(),
			blockPos.getY(),
			blockPos.getZ(),
			effectName
		);

		level.getServer().getCommands().performPrefixedCommand(source, cmd);
	}
}
