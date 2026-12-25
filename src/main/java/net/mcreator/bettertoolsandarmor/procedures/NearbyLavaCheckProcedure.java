package net.mcreator.bettertoolsandarmor.procedures;

import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.core.BlockPos;

public class NearbyLavaCheckProcedure {
	public static boolean execute(LevelAccessor world, double x, double y, double z) {
		double x_iterator = 0;
		double y_iterator = 0;
		double z_iterator = 0;
		boolean found = false;
		x_iterator = x - 2;
		y_iterator = y - 2;
		z_iterator = z - 2;
		for (int _i1 = 0; _i1 < 5; _i1++) {
			for (int _i2 = 0; _i2 < 5; _i2++) {
				for (int _i3 = 0; _i3 < 5; _i3++) {
					if ((world.getBlockState(BlockPos.containing(x_iterator, y_iterator, z_iterator))).getBlock() == Blocks.LAVA || (world.getBlockState(BlockPos.containing(x_iterator, y_iterator, z_iterator))).getBlock() == Blocks.AIR) {
						found = true;
					}
					x_iterator = x_iterator + 1;
					if (found) {
						break;
					}
				}
				y_iterator = y_iterator + 1;
				if (found) {
					break;
				}
			}
			z_iterator = z_iterator + 1;
			if (found) {
				break;
			}
		}
		return found;
	}
}