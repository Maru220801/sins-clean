package net.mcreator.sins.procedures;

import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.Level;
import net.minecraft.core.BlockPos;

public class SunStrikeKoghdaSnariadPopadaietVBlokProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z) {
		if (world instanceof Level _level && !_level.isClientSide())
			_level.explode(null, x, y, z, 2, Level.ExplosionInteraction.TNT);
		world.setBlock(BlockPos.containing(x, y + 1, z), Blocks.FIRE.defaultBlockState(), 3);
		world.setBlock(BlockPos.containing(x, y + 1, z + 2), Blocks.FIRE.defaultBlockState(), 3);
		world.setBlock(BlockPos.containing(x, y + 1, z + 1), Blocks.FIRE.defaultBlockState(), 3);
		world.setBlock(BlockPos.containing(x, y + 1, z + 3), Blocks.FIRE.defaultBlockState(), 3);
		world.setBlock(BlockPos.containing(x, y + 1, z + -1), Blocks.FIRE.defaultBlockState(), 3);
		world.setBlock(BlockPos.containing(x, y + 1, z + -2), Blocks.FIRE.defaultBlockState(), 3);
		world.setBlock(BlockPos.containing(x + 2, y + 1, z), Blocks.FIRE.defaultBlockState(), 3);
		world.setBlock(BlockPos.containing(x + -1, y + 1, z), Blocks.FIRE.defaultBlockState(), 3);
		world.setBlock(BlockPos.containing(x + -2, y + 1, z), Blocks.FIRE.defaultBlockState(), 3);
		world.setBlock(BlockPos.containing(x + 3, y + 1, z), Blocks.FIRE.defaultBlockState(), 3);
		world.setBlock(BlockPos.containing(x + 3, y + 1, z + -2), Blocks.FIRE.defaultBlockState(), 3);
		world.setBlock(BlockPos.containing(x + 3, y + 1, z + -1), Blocks.FIRE.defaultBlockState(), 3);
	}
}