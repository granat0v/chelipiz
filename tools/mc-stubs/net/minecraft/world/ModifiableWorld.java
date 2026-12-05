package net.minecraft.world;

import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.BlockPos;
import org.jspecify.annotations.Nullable;

public interface ModifiableWorld {
	boolean setBlockState(BlockPos pos, BlockState state, int flags, int maxUpdateDepth);
	default boolean setBlockState(BlockPos pos, BlockState state, int flags) { throw new UnsupportedOperationException(); }
	boolean removeBlock(BlockPos pos, boolean move);
	default boolean breakBlock(BlockPos pos, boolean drop) { throw new UnsupportedOperationException(); }
	default boolean breakBlock(BlockPos pos, boolean drop, Entity breakingEntity) { throw new UnsupportedOperationException(); }
	boolean breakBlock(BlockPos pos, boolean drop, Entity breakingEntity, int maxUpdateDepth);
	default boolean spawnEntity(Entity entity) { throw new UnsupportedOperationException(); }
}
