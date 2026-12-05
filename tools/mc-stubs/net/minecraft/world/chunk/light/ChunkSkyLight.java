package net.minecraft.world.chunk.light;

import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.util.collection.PackedIntegerArray;
import net.minecraft.util.collection.PaletteStorage;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkSectionPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.util.shape.VoxelShapes;
import net.minecraft.world.BlockView;
import net.minecraft.world.HeightLimitView;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.world.chunk.ChunkSection;

public class ChunkSkyLight {
	private static int SECTION_SIZE;
	public static int NO_LIGHT_LEVEL;
	private int minY;
	private PaletteStorage palette;
	private BlockPos.Mutable reusableBlockPos1;
	private BlockPos.Mutable reusableBlockPos2;
	public ChunkSkyLight(HeightLimitView heightLimitView) { throw new UnsupportedOperationException(); }
	public void refreshSurfaceY(Chunk chunk) { throw new UnsupportedOperationException(); }
	private int calculateSurfaceY(Chunk chunk, int topSectionIndex, int localX, int localZ) { throw new UnsupportedOperationException(); }
	public boolean isSkyLightAccessible(BlockView blockView, int localX, int y, int localZ) { throw new UnsupportedOperationException(); }
	private boolean isSkyLightAccessible(BlockView blockView, int packedIndex, int surfaceY, BlockPos upperPos, BlockState upperState, BlockPos lowerPos, BlockState lowerState) { throw new UnsupportedOperationException(); }
	private int locateLightBlockingBlockBelow(BlockView blockView, BlockPos pos, BlockState blockState) { throw new UnsupportedOperationException(); }
	private static boolean faceBlocksLight(BlockState upper, BlockState lower) { throw new UnsupportedOperationException(); }
	public int get(int localX, int localZ) { throw new UnsupportedOperationException(); }
	public int getMaxSurfaceY() { throw new UnsupportedOperationException(); }
	private void fill(int y) { throw new UnsupportedOperationException(); }
	private void set(int index, int y) { throw new UnsupportedOperationException(); }
	private int get(int index) { throw new UnsupportedOperationException(); }
	private int convertMinY(int y) { throw new UnsupportedOperationException(); }
	private static int getPackedIndex(int localX, int localZ) { throw new UnsupportedOperationException(); }
	public ChunkSkyLight() {}
}
