package net.mcreator.sins.procedures;

import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.entity.player.Player;
import net.minecraft.util.RandomSource;
import net.minecraft.util.Mth;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.core.BlockPos;

public class BlueDemon3UsloviieGienieratsiiSushchnostiProcedure {
	public static boolean execute(LevelAccessor world, double x, double y, double z) {
		if (world.getBiome(BlockPos.containing(x, y, z)).is(ResourceLocation.parse("sins:d_mbiom")) || world.getBiome(BlockPos.containing(x, y, z)).is(ResourceLocation.parse("sins:dmmoor"))) {
			if (Mth.nextInt(RandomSource.create(), 1, 5) == 1) {
				if (!world.getEntitiesOfClass(Player.class, new AABB(Vec3.ZERO, Vec3.ZERO).move(new Vec3(x, y, z)).inflate(120 / 2d), e -> true).isEmpty()) {
					return true;
				}
			}
		}
		return false;
	}
}