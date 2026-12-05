package net.minecraft.world.gen;

import com.google.common.annotations.VisibleForTesting;
import net.minecraft.structure.JigsawJunction;
import net.minecraft.structure.PoolStructurePiece;
import net.minecraft.structure.StructurePiece;
import net.minecraft.structure.StructureStart;
import net.minecraft.structure.pool.StructurePool;
import net.minecraft.util.Util;
import net.minecraft.util.math.BlockBox;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.world.gen.densityfunction.DensityFunction;
import net.minecraft.world.gen.densityfunction.DensityFunctionTypes;
import org.jspecify.annotations.Nullable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class StructureWeightSampler implements DensityFunctionTypes.Beardifying {
	public static int INDEX_OFFSET;
	private static int EDGE_LENGTH;
	private static double MAGNITUDE_WEIGHT_MAX_DIST;
	private static double JUNCTION_WEIGHT_FACTOR;
	private static double PIECE_WEIGHT_FACTOR;
	private static float[] STRUCTURE_WEIGHT_TABLE;
	public static StructureWeightSampler EMPTY;
	private List<Piece> pieces;
	private List<JigsawJunction> junctions;
	private BlockBox boundingBox;
	public static StructureWeightSampler createStructureWeightSampler(StructureAccessor structureAccessor, ChunkPos chunkPos) { throw new UnsupportedOperationException(); }
	private static BlockBox expandOrCreate(BlockBox existing, BlockBox addition) { throw new UnsupportedOperationException(); }
	public StructureWeightSampler(List<Piece> pieces, List<JigsawJunction> junctions, BlockBox boundingBox) { throw new UnsupportedOperationException(); }
	public void fill(double[] densities, DensityFunction.EachApplier applier) { throw new UnsupportedOperationException(); }
	public double sample(DensityFunction.NoisePos pos) { throw new UnsupportedOperationException(); }
	public double minValue() { throw new UnsupportedOperationException(); }
	public double maxValue() { throw new UnsupportedOperationException(); }
	private static double getMagnitudeWeight(double x, double y, double z) { throw new UnsupportedOperationException(); }
	private static double getStructureWeight(int x, int y, int z, int rawY) { throw new UnsupportedOperationException(); }
	private static boolean indexInBounds(int index) { throw new UnsupportedOperationException(); }
	private static double calculateStructureWeight(int x, int y, int z) { throw new UnsupportedOperationException(); }
	private static double structureWeight(int x, double y, int z) { throw new UnsupportedOperationException(); }
	public record Piece(BlockBox box, StructureTerrainAdaptation terrainAdjustment, int groundLevelDelta) {
	}
	public StructureWeightSampler() {}
}
