package net.minecraft.block;

import net.minecraft.block.entity.SculkSpreadManager;
import net.minecraft.fluid.Fluids;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.WorldAccess;
import org.jspecify.annotations.Nullable;
import java.util.Collection;

public interface SculkSpreadable {
	public static final SculkSpreadable VEIN_ONLY_SPREADER = null;
	default byte getUpdate() { throw new UnsupportedOperationException(); }
	default void spreadAtSamePosition(WorldAccess world, BlockState state, BlockPos pos, Random random) { throw new UnsupportedOperationException(); }
	default boolean canSpreadAtSamePosition(WorldAccess world, BlockPos pos, Random random) { throw new UnsupportedOperationException(); }
	default boolean spread(WorldAccess world, BlockPos pos, BlockState state, Collection<Direction> directions, boolean markForPostProcessing) { throw new UnsupportedOperationException(); }
	default boolean shouldConvertToSpreadable() { throw new UnsupportedOperationException(); }
	default int getDecay(int oldDecay) { throw new UnsupportedOperationException(); }
	int spread(SculkSpreadManager.Cursor cursor, WorldAccess world, BlockPos catalystPos, Random random, SculkSpreadManager spreadManager, boolean shouldConvertToBlock);
}
