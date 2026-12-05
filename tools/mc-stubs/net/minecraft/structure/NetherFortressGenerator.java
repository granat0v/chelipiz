package net.minecraft.structure;

import com.google.common.collect.Lists;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.FenceBlock;
import net.minecraft.block.StairsBlock;
import net.minecraft.block.entity.MobSpawnerBlockEntity;
import net.minecraft.entity.EntityType;
import net.minecraft.fluid.Fluids;
import net.minecraft.loot.LootTables;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.util.math.BlockBox;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.StructureWorldAccess;
import net.minecraft.world.gen.StructureAccessor;
import net.minecraft.world.gen.chunk.ChunkGenerator;
import org.jspecify.annotations.Nullable;
import java.util.ArrayList;
import java.util.List;

public class NetherFortressGenerator {
	private static int MAX_BRIDGE_CHAIN_LENGTH;
	private static int MAX_CORRIDOR_CHAIN_LENGTH;
	public static int MAX_PIECE_DISTANCE;
	static NetherFortressGenerator.PieceData[] ALL_BRIDGE_PIECES;
	static NetherFortressGenerator.PieceData[] ALL_CORRIDOR_PIECES;
	static NetherFortressGenerator.Piece createPiece(NetherFortressGenerator.PieceData pieceData, StructurePiecesHolder holder, Random random, int x, int y, int z, Direction orientation, int chainLength) { throw new UnsupportedOperationException(); }
	public static class Bridge extends NetherFortressGenerator.Piece {
		private static int SIZE_X;
		private static int SIZE_Y;
		private static int SIZE_Z;
		public Bridge(int chainLength, Random random, BlockBox boundingBox, Direction orientation) { throw new UnsupportedOperationException(); }
		public Bridge(NbtCompound nbt) { throw new UnsupportedOperationException(); }
		public void fillOpenings(StructurePiece start, StructurePiecesHolder holder, Random random) { throw new UnsupportedOperationException(); }
		public static NetherFortressGenerator.Bridge create(StructurePiecesHolder holder, Random random, int x, int y, int z, Direction orientation, int chainLength) { throw new UnsupportedOperationException(); }
		public void generate(StructureWorldAccess world, StructureAccessor structureAccessor, ChunkGenerator chunkGenerator, Random random, BlockBox chunkBox, ChunkPos chunkPos, BlockPos pivot) { throw new UnsupportedOperationException(); }
		public Bridge() {}
	}
	public static class BridgeCrossing extends NetherFortressGenerator.Piece {
		private static int SIZE_X;
		private static int SIZE_Y;
		private static int SIZE_Z;
		public BridgeCrossing(int chainLength, BlockBox boundingBox, Direction orientation) { throw new UnsupportedOperationException(); }
		public BridgeCrossing(int x, int z, Direction orientation) { throw new UnsupportedOperationException(); }
		public BridgeCrossing(StructurePieceType structurePieceType, NbtCompound nbtCompound) { throw new UnsupportedOperationException(); }
		public BridgeCrossing(NbtCompound nbt) { throw new UnsupportedOperationException(); }
		public void fillOpenings(StructurePiece start, StructurePiecesHolder holder, Random random) { throw new UnsupportedOperationException(); }
		public static NetherFortressGenerator.BridgeCrossing create(StructurePiecesHolder holder, int x, int y, int z, Direction orientation, int chainLength) { throw new UnsupportedOperationException(); }
		public void generate(StructureWorldAccess world, StructureAccessor structureAccessor, ChunkGenerator chunkGenerator, Random random, BlockBox chunkBox, ChunkPos chunkPos, BlockPos pivot) { throw new UnsupportedOperationException(); }
		public BridgeCrossing() {}
	}
	public static class BridgeEnd extends NetherFortressGenerator.Piece {
		private static int SIZE_X;
		private static int SIZE_Y;
		private static int SIZE_Z;
		private int seed;
		public BridgeEnd(int chainLength, Random random, BlockBox boundingBox, Direction orientation) { throw new UnsupportedOperationException(); }
		public BridgeEnd(NbtCompound nbt) { throw new UnsupportedOperationException(); }
		public static NetherFortressGenerator.BridgeEnd create(StructurePiecesHolder holder, Random random, int x, int y, int z, Direction orientation, int chainLength) { throw new UnsupportedOperationException(); }
		protected void writeNbt(StructureContext context, NbtCompound nbt) { throw new UnsupportedOperationException(); }
		public void generate(StructureWorldAccess world, StructureAccessor structureAccessor, ChunkGenerator chunkGenerator, Random random, BlockBox chunkBox, ChunkPos chunkPos, BlockPos pivot) { throw new UnsupportedOperationException(); }
		public BridgeEnd() {}
	}
	public static class BridgePlatform extends NetherFortressGenerator.Piece {
		private static int SIZE_X;
		private static int SIZE_Y;
		private static int SIZE_Z;
		private boolean hasBlazeSpawner;
		public BridgePlatform(int chainLength, BlockBox boundingBox, Direction orientation) { throw new UnsupportedOperationException(); }
		public BridgePlatform(NbtCompound nbt) { throw new UnsupportedOperationException(); }
		protected void writeNbt(StructureContext context, NbtCompound nbt) { throw new UnsupportedOperationException(); }
		public static NetherFortressGenerator.BridgePlatform create(StructurePiecesHolder holder, int x, int y, int z, int chainLength, Direction orientation) { throw new UnsupportedOperationException(); }
		public void generate(StructureWorldAccess world, StructureAccessor structureAccessor, ChunkGenerator chunkGenerator, Random random, BlockBox chunkBox, ChunkPos chunkPos, BlockPos pivot) { throw new UnsupportedOperationException(); }
		public BridgePlatform() {}
	}
	public static class BridgeSmallCrossing extends NetherFortressGenerator.Piece {
		private static int SIZE_X;
		private static int SIZE_Y;
		private static int SIZE_Z;
		public BridgeSmallCrossing(int chainLength, BlockBox boundingBox, Direction orientation) { throw new UnsupportedOperationException(); }
		public BridgeSmallCrossing(NbtCompound nbt) { throw new UnsupportedOperationException(); }
		public void fillOpenings(StructurePiece start, StructurePiecesHolder holder, Random random) { throw new UnsupportedOperationException(); }
		public static NetherFortressGenerator.BridgeSmallCrossing create(StructurePiecesHolder holder, int x, int y, int z, Direction orientation, int chainLength) { throw new UnsupportedOperationException(); }
		public void generate(StructureWorldAccess world, StructureAccessor structureAccessor, ChunkGenerator chunkGenerator, Random random, BlockBox chunkBox, ChunkPos chunkPos, BlockPos pivot) { throw new UnsupportedOperationException(); }
		public BridgeSmallCrossing() {}
	}
	public static class BridgeStairs extends NetherFortressGenerator.Piece {
		private static int SIZE_X;
		private static int SIZE_Y;
		private static int SIZE_Z;
		public BridgeStairs(int chainLength, BlockBox boundingBox, Direction orientation) { throw new UnsupportedOperationException(); }
		public BridgeStairs(NbtCompound nbt) { throw new UnsupportedOperationException(); }
		public void fillOpenings(StructurePiece start, StructurePiecesHolder holder, Random random) { throw new UnsupportedOperationException(); }
		public static NetherFortressGenerator.BridgeStairs create(StructurePiecesHolder holder, int x, int y, int z, int chainlength, Direction orientation) { throw new UnsupportedOperationException(); }
		public void generate(StructureWorldAccess world, StructureAccessor structureAccessor, ChunkGenerator chunkGenerator, Random random, BlockBox chunkBox, ChunkPos chunkPos, BlockPos pivot) { throw new UnsupportedOperationException(); }
		public BridgeStairs() {}
	}
	public static class CorridorBalcony extends NetherFortressGenerator.Piece {
		private static int SIZE_X;
		private static int SIZE_Y;
		private static int SIZE_Z;
		public CorridorBalcony(int chainLength, BlockBox boundingBox, Direction orientation) { throw new UnsupportedOperationException(); }
		public CorridorBalcony(NbtCompound nbt) { throw new UnsupportedOperationException(); }
		public void fillOpenings(StructurePiece start, StructurePiecesHolder holder, Random random) { throw new UnsupportedOperationException(); }
		public static NetherFortressGenerator.CorridorBalcony create(StructurePiecesHolder holder, int x, int y, int z, Direction orientation, int chainLength) { throw new UnsupportedOperationException(); }
		public void generate(StructureWorldAccess world, StructureAccessor structureAccessor, ChunkGenerator chunkGenerator, Random random, BlockBox chunkBox, ChunkPos chunkPos, BlockPos pivot) { throw new UnsupportedOperationException(); }
		public CorridorBalcony() {}
	}
	public static class CorridorCrossing extends NetherFortressGenerator.Piece {
		private static int SIZE_X;
		private static int SIZE_Y;
		private static int SIZE_Z;
		public CorridorCrossing(int chainLength, BlockBox boundingBox, Direction orientation) { throw new UnsupportedOperationException(); }
		public CorridorCrossing(NbtCompound nbt) { throw new UnsupportedOperationException(); }
		public void fillOpenings(StructurePiece start, StructurePiecesHolder holder, Random random) { throw new UnsupportedOperationException(); }
		public static NetherFortressGenerator.CorridorCrossing create(StructurePiecesHolder holder, int x, int y, int z, Direction orientation, int chainLength) { throw new UnsupportedOperationException(); }
		public void generate(StructureWorldAccess world, StructureAccessor structureAccessor, ChunkGenerator chunkGenerator, Random random, BlockBox chunkBox, ChunkPos chunkPos, BlockPos pivot) { throw new UnsupportedOperationException(); }
		public CorridorCrossing() {}
	}
	public static class CorridorExit extends NetherFortressGenerator.Piece {
		private static int SIZE_X;
		private static int SIZE_Y;
		private static int SIZE_Z;
		public CorridorExit(int chainLength, Random random, BlockBox boundingBox, Direction orientation) { throw new UnsupportedOperationException(); }
		public CorridorExit(NbtCompound nbt) { throw new UnsupportedOperationException(); }
		public void fillOpenings(StructurePiece start, StructurePiecesHolder holder, Random random) { throw new UnsupportedOperationException(); }
		public static NetherFortressGenerator.CorridorExit create(StructurePiecesHolder holder, Random random, int x, int y, int z, Direction orientation, int chainLength) { throw new UnsupportedOperationException(); }
		public void generate(StructureWorldAccess world, StructureAccessor structureAccessor, ChunkGenerator chunkGenerator, Random random, BlockBox chunkBox, ChunkPos chunkPos, BlockPos pivot) { throw new UnsupportedOperationException(); }
		public CorridorExit() {}
	}
	public static class CorridorLeftTurn extends NetherFortressGenerator.Piece {
		private static int SIZE_X;
		private static int SIZE_Y;
		private static int SIZE_Z;
		private boolean containsChest;
		public CorridorLeftTurn(int chainLength, Random random, BlockBox boundingBox, Direction orientation) { throw new UnsupportedOperationException(); }
		public CorridorLeftTurn(NbtCompound nbt) { throw new UnsupportedOperationException(); }
		protected void writeNbt(StructureContext context, NbtCompound nbt) { throw new UnsupportedOperationException(); }
		public void fillOpenings(StructurePiece start, StructurePiecesHolder holder, Random random) { throw new UnsupportedOperationException(); }
		public static NetherFortressGenerator.CorridorLeftTurn create(StructurePiecesHolder holder, Random random, int x, int y, int z, Direction orientation, int chainLength) { throw new UnsupportedOperationException(); }
		public void generate(StructureWorldAccess world, StructureAccessor structureAccessor, ChunkGenerator chunkGenerator, Random random, BlockBox chunkBox, ChunkPos chunkPos, BlockPos pivot) { throw new UnsupportedOperationException(); }
		public CorridorLeftTurn() {}
	}
	public static class CorridorNetherWartsRoom extends NetherFortressGenerator.Piece {
		private static int SIZE_X;
		private static int SIZE_Y;
		private static int SIZE_Z;
		public CorridorNetherWartsRoom(int chainLength, BlockBox boundingBox, Direction orientation) { throw new UnsupportedOperationException(); }
		public CorridorNetherWartsRoom(NbtCompound nbt) { throw new UnsupportedOperationException(); }
		public void fillOpenings(StructurePiece start, StructurePiecesHolder holder, Random random) { throw new UnsupportedOperationException(); }
		public static NetherFortressGenerator.CorridorNetherWartsRoom create(StructurePiecesHolder holder, int x, int y, int z, Direction orientation, int chainlength) { throw new UnsupportedOperationException(); }
		public void generate(StructureWorldAccess world, StructureAccessor structureAccessor, ChunkGenerator chunkGenerator, Random random, BlockBox chunkBox, ChunkPos chunkPos, BlockPos pivot) { throw new UnsupportedOperationException(); }
		public CorridorNetherWartsRoom() {}
	}
	public static class CorridorRightTurn extends NetherFortressGenerator.Piece {
		private static int SIZE_X;
		private static int SIZE_Y;
		private static int SIZE_Z;
		private boolean containsChest;
		public CorridorRightTurn(int chainLength, Random random, BlockBox boundingBox, Direction orientation) { throw new UnsupportedOperationException(); }
		public CorridorRightTurn(NbtCompound nbt) { throw new UnsupportedOperationException(); }
		protected void writeNbt(StructureContext context, NbtCompound nbt) { throw new UnsupportedOperationException(); }
		public void fillOpenings(StructurePiece start, StructurePiecesHolder holder, Random random) { throw new UnsupportedOperationException(); }
		public static NetherFortressGenerator.CorridorRightTurn create(StructurePiecesHolder holder, Random random, int x, int y, int z, Direction orientation, int chainLength) { throw new UnsupportedOperationException(); }
		public void generate(StructureWorldAccess world, StructureAccessor structureAccessor, ChunkGenerator chunkGenerator, Random random, BlockBox chunkBox, ChunkPos chunkPos, BlockPos pivot) { throw new UnsupportedOperationException(); }
		public CorridorRightTurn() {}
	}
	public static class CorridorStairs extends NetherFortressGenerator.Piece {
		private static int SIZE_X;
		private static int SIZE_Y;
		private static int SIZE_Z;
		public CorridorStairs(int chainLength, BlockBox boundingBox, Direction orientation) { throw new UnsupportedOperationException(); }
		public CorridorStairs(NbtCompound nbt) { throw new UnsupportedOperationException(); }
		public void fillOpenings(StructurePiece start, StructurePiecesHolder holder, Random random) { throw new UnsupportedOperationException(); }
		public static NetherFortressGenerator.CorridorStairs create(StructurePiecesHolder holder, int x, int y, int z, Direction orientation, int chainLength) { throw new UnsupportedOperationException(); }
		public void generate(StructureWorldAccess world, StructureAccessor structureAccessor, ChunkGenerator chunkGenerator, Random random, BlockBox chunkBox, ChunkPos chunkPos, BlockPos pivot) { throw new UnsupportedOperationException(); }
		public CorridorStairs() {}
	}
	abstract static class Piece extends StructurePiece {
		public Piece(StructurePieceType structurePieceType, int i, BlockBox blockBox) { throw new UnsupportedOperationException(); }
		public Piece(StructurePieceType structurePieceType, NbtCompound nbtCompound) { throw new UnsupportedOperationException(); }
		protected void writeNbt(StructureContext context, NbtCompound nbt) { throw new UnsupportedOperationException(); }
		private int checkRemainingPieces(List<NetherFortressGenerator.PieceData> possiblePieces) { throw new UnsupportedOperationException(); }
		private NetherFortressGenerator.Piece pickPiece(NetherFortressGenerator.Start start, List<NetherFortressGenerator.PieceData> possiblePieces, StructurePiecesHolder holder, Random random, int x, int y, int z, Direction orientation, int chainLength) { throw new UnsupportedOperationException(); }
		private StructurePiece pieceGenerator(NetherFortressGenerator.Start start, StructurePiecesHolder holder, Random random, int x, int y, int z, Direction orientation, int chainLength, boolean inside) { throw new UnsupportedOperationException(); }
		protected StructurePiece fillForwardOpening(NetherFortressGenerator.Start start, StructurePiecesHolder holder, Random random, int leftRightOffset, int heightOffset, boolean inside) { throw new UnsupportedOperationException(); }
		protected StructurePiece fillNWOpening(NetherFortressGenerator.Start start, StructurePiecesHolder holder, Random random, int heightOffset, int leftRightOffset, boolean inside) { throw new UnsupportedOperationException(); }
		protected StructurePiece fillSEOpening(NetherFortressGenerator.Start start, StructurePiecesHolder holder, Random random, int heightOffset, int leftRightOffset, boolean inside) { throw new UnsupportedOperationException(); }
		protected static boolean isInBounds(BlockBox boundingBox) { throw new UnsupportedOperationException(); }
		public Piece() {}
	}
	static class PieceData {
		public Class<? extends NetherFortressGenerator.Piece> pieceType;
		public int weight;
		public int generatedCount;
		public int limit;
		public boolean repeatable;
		public PieceData(Class<? extends NetherFortressGenerator.Piece> pieceType, int weight, int limit, boolean repeatable) { throw new UnsupportedOperationException(); }
		public PieceData(Class<? extends NetherFortressGenerator.Piece> pieceType, int weight, int limit) { throw new UnsupportedOperationException(); }
		public boolean canGenerate(int chainLength) { throw new UnsupportedOperationException(); }
		public boolean canGenerate() { throw new UnsupportedOperationException(); }
		public PieceData() {}
	}
	public static class SmallCorridor extends NetherFortressGenerator.Piece {
		private static int SIZE_X;
		private static int SIZE_Y;
		private static int SIZE_Z;
		public SmallCorridor(int chainLength, BlockBox boundingBox, Direction orientation) { throw new UnsupportedOperationException(); }
		public SmallCorridor(NbtCompound nbt) { throw new UnsupportedOperationException(); }
		public void fillOpenings(StructurePiece start, StructurePiecesHolder holder, Random random) { throw new UnsupportedOperationException(); }
		public static NetherFortressGenerator.SmallCorridor create(StructurePiecesHolder holder, int x, int y, int z, Direction orientation, int chainLength) { throw new UnsupportedOperationException(); }
		public void generate(StructureWorldAccess world, StructureAccessor structureAccessor, ChunkGenerator chunkGenerator, Random random, BlockBox chunkBox, ChunkPos chunkPos, BlockPos pivot) { throw new UnsupportedOperationException(); }
		public SmallCorridor() {}
	}
	public static class Start extends NetherFortressGenerator.BridgeCrossing {
		public NetherFortressGenerator.PieceData lastPiece;
		public List<NetherFortressGenerator.PieceData> bridgePieces;
		public List<NetherFortressGenerator.PieceData> corridorPieces;
		public List<StructurePiece> pieces;
		public Start(Random random, int x, int z) { throw new UnsupportedOperationException(); }
		public Start(NbtCompound nbtCompound) { throw new UnsupportedOperationException(); }
		public Start() {}
	}
}
