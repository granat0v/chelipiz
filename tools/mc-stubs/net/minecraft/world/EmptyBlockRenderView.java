package net.minecraft.world;

import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.fluid.FluidState;
import net.minecraft.fluid.Fluids;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.world.biome.ColorResolver;
import net.minecraft.world.chunk.light.LightingProvider;
import org.jspecify.annotations.Nullable;

public enum EmptyBlockRenderView implements BlockRenderView {
	INSTANCE;
	public float getBrightness(Direction direction, boolean shaded) { throw new UnsupportedOperationException(); }
	public LightingProvider getLightingProvider() { throw new UnsupportedOperationException(); }
	public int getColor(BlockPos pos, ColorResolver colorResolver) { throw new UnsupportedOperationException(); }
	public BlockEntity getBlockEntity(BlockPos pos) { throw new UnsupportedOperationException(); }
	public BlockState getBlockState(BlockPos pos) { throw new UnsupportedOperationException(); }
	public FluidState getFluidState(BlockPos pos) { throw new UnsupportedOperationException(); }
	public int getHeight() { throw new UnsupportedOperationException(); }
	public int getBottomY() { throw new UnsupportedOperationException(); }
}
