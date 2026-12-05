package net.minecraft.client.render.chunk;

import it.unimi.dsi.fastutil.ints.IntArrayFIFOQueue;
import it.unimi.dsi.fastutil.ints.IntPriorityQueue;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.util.Util;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import java.util.BitSet;
import java.util.EnumSet;
import java.util.Set;

public class ChunkOcclusionDataBuilder {
	private static int COORD_BITS;
	private static int CHUNK_SIZE;
	private static int COORD_MASK;
	private static int TOTAL_BLOCKS;
	private static int X_SHIFT;
	private static int Z_SHIFT;
	private static int Y_SHIFT;
	private static int STEP_X;
	private static int STEP_Z;
	private static int STEP_Y;
	private static int INVALID_POS;
	private static Direction[] DIRECTIONS;
	private BitSet closed;
	private static int[] EDGE_POINTS;
	private int openCount;
	public void markClosed(BlockPos pos) { throw new UnsupportedOperationException(); }
	private static int pack(BlockPos pos) { throw new UnsupportedOperationException(); }
	private static int pack(int x, int y, int z) { throw new UnsupportedOperationException(); }
	public ChunkOcclusionData build() { throw new UnsupportedOperationException(); }
	private Set<Direction> getOpenFaces(int pos) { throw new UnsupportedOperationException(); }
	private void addEdgeFaces(int pos, Set<Direction> openFaces) { throw new UnsupportedOperationException(); }
	private int offset(int pos, Direction direction) { throw new UnsupportedOperationException(); }
}
