package net.mcreator.sins.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.util.RandomSource;
import net.minecraft.util.Mth;

public class ChastiefolPriShchielchkiePKMPoSushchnostiProcedure {
	public static void execute(Entity entity, Entity sourceentity) {
		if (entity == null || sourceentity == null)
			return;
		entity.getPersistentData().putString("ChastiefolState", "Idle");
		entity.getPersistentData().putString("ChastiefolUUID", (sourceentity.getStringUUID()));
		entity.getPersistentData().putDouble("angle", (Mth.nextDouble(RandomSource.create(), 1, 3)));
	}
}