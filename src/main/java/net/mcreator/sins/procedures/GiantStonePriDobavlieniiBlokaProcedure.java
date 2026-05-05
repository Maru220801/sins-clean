package net.mcreator.sins.procedures;

import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.core.BlockPos;

import net.mcreator.sins.init.SinsModParticleTypes;
import net.mcreator.sins.SinsMod;

public class GiantStonePriDobavlieniiBlokaProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z) {
		SinsMod.queueServerWork(60, () -> {
			world.setBlock(BlockPos.containing(x, y, z), Blocks.AIR.defaultBlockState(), 3);
		});
		if (world instanceof ServerLevel _level)
			_level.sendParticles((SimpleParticleType) (SinsModParticleTypes.EARTH.get()), x, y, z, 500, 3, 10, 3, 1);
		{
			int _value = 0;
			BlockPos _pos = BlockPos.containing(x, y + 1, z);
			BlockState _bs = world.getBlockState(_pos);
			if (_bs.getBlock().getStateDefinition().getProperty("animation") instanceof IntegerProperty _integerProp && _integerProp.getPossibleValues().contains(_value))
				world.setBlock(_pos, _bs.setValue(_integerProp, _value), 3);
		}
	}
}