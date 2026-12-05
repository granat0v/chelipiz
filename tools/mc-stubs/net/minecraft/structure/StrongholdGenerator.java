package net.minecraft.structure;

import com.google.common.collect.Lists;
import com.mojang.serialization.Codec;
import net.minecraft.block.*;
import net.minecraft.block.entity.MobSpawnerBlockEntity;
import net.minecraft.block.enums.DoubleBlockHalf;
import net.minecraft.block.enums.SlabType;
import net.minecraft.entity.EntityType;
import net.minecraft.loot.LootTables;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.util.dynamic.Codecs;
import net.minecraft.util.math.BlockBox;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.StructureWorldAccess;
import net.minecraft.world.gen.StructureAccessor;
import net.minecraft.world.gen.chunk.ChunkGenerator;
import org.jspecify.annotations.Nullable;
import java.util.List;

public class StrongholdGenerator {
	private static int MIN_CHAIN_LENGTH;
	private static int MIN_PIECE_SIZE;
	private static int MAX_PIECE_COUNT;
	private static int MAX_CHAIN_DEPTH;
	private static boolean GENERATE_PORTAL_ROOM;
	public static int MAX_HEIGHT;
	private static StrongholdGenerator.PieceData[] ALL_PIECES;
	private static List<StrongholdGenerator.PieceData> possiblePieces;
	static Class<? extends StrongholdGenerator.Piece> activePieceType;
	private static int totalWeight;
	static StrongholdGenerator.StoneBrickRandomizer STONE_BRICK_RANDOMIZER;
	public static void init() { throw new UnsupportedOperationException(); }
	private static boolean checkRemainingPieces() { throw new UnsupportedOperationException(); }
	private static StrongholdGenerator.Piece createPiece(Class<? extends StrongholdGenerator.Piece> pieceType, StructurePiecesHolder holder, Random random, int x, int y, int z, Direction orientation, int chainLength) { throw new UnsupportedOperationException(); }
	private static StrongholdGenerator.Piece pickPiece(StrongholdGenerator.Start start, StructurePiecesHolder holder, Random random, int x, int y, int z, Direction orientation, int chainLength) { throw new UnsupportedOperationException(); }
	static StructurePiece pieceGenerator(StrongholdGenerator.Start start, StructurePiecesHolder holder, Random random, int x, int y, int z, Direction orientation, int chainLength) { throw new UnsupportedOperationException(); }
	public static class ChestCorridor extends StrongholdGenerator.Piece {
		private static int SIZE_X;
		private static int SIZE_Y;
		private static int SIZE_Z;
		private boolean chestGenerated;
		public ChestCorridor(int chainLength, Random random, BlockBox boundingBox, Direction orientation) { throw new UnsupportedOperationException(); }
		public ChestCorridor(NbtCompound nbt) { throw new UnsupportedOperationException(); }
		protected void writeNbt(StructureContext context, NbtCompound nbt) { throw new UnsupportedOperationException(); }
		public void fillOpenings(StructurePiece start, StructurePiecesHolder holder, Random random) { throw new UnsupportedOperationException(); }
		public static StrongholdGenerator.ChestCorridor create(StructurePiecesHolder holder, Random random, int x, int y, int z, Direction orientation, int chainlength) { throw new UnsupportedOperationException(); }
		public void generate(StructureWorldAccess world, StructureAccessor structureAccessor, ChunkGenerator chunkGenerator, Random random, BlockBox chunkBox, ChunkPos chunkPos, BlockPos pivot) { throw new UnsupportedOperationException(); }
		public ChestCorridor() {}
	}
	public static class Corridor extends StrongholdGenerator.Piece {
		private static int SIZE_X;
		private static int SIZE_Y;
		private static int SIZE_Z;
		private boolean leftExitExists;
		private boolean rightExitExists;
		public Corridor(int chainLength, Random random, BlockBox boundingBox, Direction orientation) { throw new UnsupportedOperationException(); }
		public Corridor(NbtCompound nbt) { throw new UnsupportedOperationException(); }
		protected void writeNbt(StructureContext context, NbtCompound nbt) { throw new UnsupportedOperationException(); }
		public void fillOpenings(StructurePiece start, StructurePiecesHolder holder, Random random) { throw new UnsupportedOperationException(); }
		public static StrongholdGenerator.Corridor create(StructurePiecesHolder holder, Random random, int x, int y, int z, Direction orientation, int chainLength) { throw new UnsupportedOperationException(); }
		public void generate(StructureWorldAccess world, StructureAccessor structureAccessor, ChunkGenerator chunkGenerator, Random random, BlockBox chunkBox, ChunkPos chunkPos, BlockPos pivot) { throw new UnsupportedOperationException(); }
		public Corridor() {}
	}
	public static class FiveWayCrossing extends StrongholdGenerator.Piece {
		protected static int SIZE_X;
		protected static int SIZE_Y;
		protected static int SIZE_Z;
		private boolean lowerLeftExists;
		private boolean upperLeftExists;
		private boolean lowerRightExists;
		private boolean upperRightExists;
		public FiveWayCrossing(int chainLength, Random random, BlockBox boundingBox, Direction orientation) { throw new UnsupportedOperationException(); }
		public FiveWayCrossing(NbtCompound nbt) { throw new UnsupportedOperationException(); }
		protected void writeNbt(StructureContext context, NbtCompound nbt) { throw new UnsupportedOperationException(); }
		public void fillOpenings(StructurePiece start, StructurePiecesHolder holder, Random random) { throw new UnsupportedOperationException(); }
		public static StrongholdGenerator.FiveWayCrossing create(StructurePiecesHolder holder, Random random, int x, int y, int z, Direction orientation, int chainLength) { throw new UnsupportedOperationException(); }
		public void generate(StructureWorldAccess world, StructureAccessor structureAccessor, ChunkGenerator chunkGenerator, Random random, BlockBox chunkBox, ChunkPos chunkPos, BlockPos pivot) { throw new UnsupportedOperationException(); }
		public FiveWayCrossing() {}
	}
	public static class LeftTurn extends StrongholdGenerator.Turn {
		public LeftTurn(int chainLength, Random random, BlockBox boundingBox, Direction orientation) { throw new UnsupportedOperationException(); }
		public LeftTurn(NbtCompound nbt) { throw new UnsupportedOperationException(); }
		public void fillOpenings(StructurePiece start, StructurePiecesHolder holder, Random random) { throw new UnsupportedOperationException(); }
		public static StrongholdGenerator.LeftTurn create(StructurePiecesHolder holder, Random random, int x, int y, int z, Direction orientation, int chainLength) { throw new UnsupportedOperationException(); }
		public void generate(StructureWorldAccess world, StructureAccessor structureAccessor, ChunkGenerator chunkGenerator, Random random, BlockBox chunkBox, ChunkPos chunkPos, BlockPos pivot) { throw new UnsupportedOperationException(); }
		public LeftTurn() {}
	}
	public static class Library extends StrongholdGenerator.Piece {
		protected static int SIZE_X;
		protected static int DOOR_COUNT;
		protected static int SIZE_Y;
		protected static int SIZE_Z;
		private boolean tall;
		public Library(int chainLength, Random random, BlockBox boundingBox, Direction orientation) { throw new UnsupportedOperationException(); }
		public Library(NbtCompound nbt) { throw new UnsupportedOperationException(); }
		protected void writeNbt(StructureContext context, NbtCompound nbt) { throw new UnsupportedOperationException(); }
		public static StrongholdGenerator.Library create(StructurePiecesHolder holder, Random random, int x, int y, int z, Direction orientation, int chainLength) { throw new UnsupportedOperationException(); }
		public void generate(StructureWorldAccess world, StructureAccessor structureAccessor, ChunkGenerator chunkGenerator, Random random, BlockBox chunkBox, ChunkPos chunkPos, BlockPos pivot) { throw new UnsupportedOperationException(); }
		public Library() {}
	}
	abstract static class Piece extends StructurePiece {
		protected StrongholdGenerator.Piece.EntranceType entryDoor;
		public Piece(StructurePieceType structurePieceType, int i, BlockBox blockBox) { throw new UnsupportedOperationException(); }
		public Piece(StructurePieceType structurePieceType, NbtCompound nbtCompound) { throw new UnsupportedOperationException(); }
		protected void writeNbt(StructureContext context, NbtCompound nbt) { throw new UnsupportedOperationException(); }
		protected void generateEntrance(StructureWorldAccess world, Random random, BlockBox boundingBox, StrongholdGenerator.Piece.EntranceType type, int x, int y, int z) { throw new UnsupportedOperationException(); }
		protected StrongholdGenerator.Piece.EntranceType getRandomEntrance(Random random) { throw new UnsupportedOperationException(); }
		protected StructurePiece fillForwardOpening(StrongholdGenerator.Start start, StructurePiecesHolder holder, Random random, int leftRightOffset, int heightOffset) { throw new UnsupportedOperationException(); }
		protected StructurePiece fillNWOpening(StrongholdGenerator.Start start, StructurePiecesHolder holder, Random random, int heightOffset, int leftRightOffset) { throw new UnsupportedOperationException(); }
		protected StructurePiece fillSEOpening(StrongholdGenerator.Start start, StructurePiecesHolder holder, Random random, int heightOffset, int leftRightOffset) { throw new UnsupportedOperationException(); }
		protected static boolean isInBounds(BlockBox boundingBox) { throw new UnsupportedOperationException(); }
		protected static enum EntranceType {
			OPENING, WOOD_DOOR, GRATES, IRON_DOOR;
			public static Codec<StrongholdGenerator.Piece.EntranceType> CODEC;
		}
		public Piece() {}
	}
	static class PieceData {
		public Class<? extends StrongholdGenerator.Piece> pieceType;
		public int weight;
		public int generatedCount;
		public int limit;
		public PieceData(Class<? extends StrongholdGenerator.Piece> pieceType, int weight, int limit) { throw new UnsupportedOperationException(); }
		public boolean canGenerate(int chainLength) { throw new UnsupportedOperationException(); }
		public boolean canGenerate() { throw new UnsupportedOperationException(); }
		public PieceData() {}
	}
	public static class PortalRoom extends StrongholdGenerator.Piece {
		protected static int SIZE_X;
		protected static int SIZE_Y;
		protected static int SIZE_Z;
		private boolean spawnerPlaced;
		public PortalRoom(int chainLength, BlockBox boundingBox, Direction orientation) { throw new UnsupportedOperationException(); }
		public PortalRoom(NbtCompound nbt) { throw new UnsupportedOperationException(); }
		protected void writeNbt(StructureContext context, NbtCompound nbt) { throw new UnsupportedOperationException(); }
		public void fillOpenings(StructurePiece start, StructurePiecesHolder holder, Random random) { throw new UnsupportedOperationException(); }
		public static StrongholdGenerator.PortalRoom create(StructurePiecesHolder holder, int x, int y, int z, Direction orientation, int chainLength) { throw new UnsupportedOperationException(); }
		public void generate(StructureWorldAccess world, StructureAccessor structureAccessor, ChunkGenerator chunkGenerator, Random random, BlockBox chunkBox, ChunkPos chunkPos, BlockPos pivot) { throw new UnsupportedOperationException(); }
		public PortalRoom() {}
	}
	public static class PrisonHall extends StrongholdGenerator.Piece {
		protected static int SIZE_X;
		protected static int SIZE_Y;
		protected static int SIZE_Z;
		public PrisonHall(int chainLength, Random random, BlockBox boundingBox, Direction orientation) { throw new UnsupportedOperationException(); }
		public PrisonHall(NbtCompound nbt) { throw new UnsupportedOperationException(); }
		public void fillOpenings(StructurePiece start, StructurePiecesHolder holder, Random random) { throw new UnsupportedOperationException(); }
		public static StrongholdGenerator.PrisonHall create(StructurePiecesHolder holder, Random random, int x, int y, int z, Direction orientation, int chainLength) { throw new UnsupportedOperationException(); }
		public void generate(StructureWorldAccess world, StructureAccessor structureAccessor, ChunkGenerator chunkGenerator, Random random, BlockBox chunkBox, ChunkPos chunkPos, BlockPos pivot) { throw new UnsupportedOperationException(); }
		public PrisonHall() {}
	}
	public static class RightTurn extends StrongholdGenerator.Turn {
		public RightTurn(int chainLength, Random random, BlockBox boundingBox, Direction orientation) { throw new UnsupportedOperationException(); }
		public RightTurn(NbtCompound nbt) { throw new UnsupportedOperationException(); }
		public void fillOpenings(StructurePiece start, StructurePiecesHolder holder, Random random) { throw new UnsupportedOperationException(); }
		public static StrongholdGenerator.RightTurn create(StructurePiecesHolder holder, Random random, int x, int y, int z, Direction orientation, int chainLength) { throw new UnsupportedOperationException(); }
		public void generate(StructureWorldAccess world, StructureAccessor structureAccessor, ChunkGenerator chunkGenerator, Random random, BlockBox chunkBox, ChunkPos chunkPos, BlockPos pivot) { throw new UnsupportedOperationException(); }
		public RightTurn() {}
	}
	public static class SmallCorridor extends StrongholdGenerator.Piece {
		private int length;
		public SmallCorridor(int chainLength, BlockBox boundingBox, Direction orientation) { throw new UnsupportedOperationException(); }
		public SmallCorridor(NbtCompound nbt) { throw new UnsupportedOperationException(); }
		protected void writeNbt(StructureContext context, NbtCompound nbt) { throw new UnsupportedOperationException(); }
		public static BlockBox create(StructurePiecesHolder holder, Random random, int x, int y, int z, Direction orientation) { throw new UnsupportedOperationException(); }
		public void generate(StructureWorldAccess world, StructureAccessor structureAccessor, ChunkGenerator chunkGenerator, Random random, BlockBox chunkBox, ChunkPos chunkPos, BlockPos pivot) { throw new UnsupportedOperationException(); }
		public SmallCorridor() {}
	}
	public static class SpiralStaircase extends StrongholdGenerator.Piece {
		private static int SIZE_X;
		private static int SIZE_Y;
		private static int SIZE_Z;
		private boolean isStructureStart;
		public SpiralStaircase(StructurePieceType structurePieceType, int chainLength, int x, int z, Direction orientation) { throw new UnsupportedOperationException(); }
		public SpiralStaircase(int chainLength, Random random, BlockBox boundingBox, Direction orientation) { throw new UnsupportedOperationException(); }
		public SpiralStaircase(StructurePieceType structurePieceType, NbtCompound nbtCompound) { throw new UnsupportedOperationException(); }
		public SpiralStaircase(NbtCompound nbt) { throw new UnsupportedOperationException(); }
		protected void writeNbt(StructureContext context, NbtCompound nbt) { throw new UnsupportedOperationException(); }
		public void fillOpenings(StructurePiece start, StructurePiecesHolder holder, Random random) { throw new UnsupportedOperationException(); }
		public static StrongholdGenerator.SpiralStaircase create(StructurePiecesHolder holder, Random random, int x, int y, int z, Direction orientation, int chainLength) { throw new UnsupportedOperationException(); }
		public void generate(StructureWorldAccess world, StructureAccessor structureAccessor, ChunkGenerator chunkGenerator, Random random, BlockBox chunkBox, ChunkPos chunkPos, BlockPos pivot) { throw new UnsupportedOperationException(); }
		public SpiralStaircase() {}
	}
	public static class SquareRoom extends StrongholdGenerator.Piece {
		protected static int SIZE_X;
		protected static int SIZE_Y;
		protected static int SIZE_Z;
		protected int roomType;
		public SquareRoom(int chainLength, Random random, BlockBox boundingBox, Direction orientation) { throw new UnsupportedOperationException(); }
		public SquareRoom(NbtCompound nbt) { throw new UnsupportedOperationException(); }
		protected void writeNbt(StructureContext context, NbtCompound nbt) { throw new UnsupportedOperationException(); }
		public void fillOpenings(StructurePiece start, StructurePiecesHolder holder, Random random) { throw new UnsupportedOperationException(); }
		public static StrongholdGenerator.SquareRoom create(StructurePiecesHolder holder, Random random, int x, int y, int z, Direction orientation, int chainLength) { throw new UnsupportedOperationException(); }
		public void generate(StructureWorldAccess world, StructureAccessor structureAccessor, ChunkGenerator chunkGenerator, Random random, BlockBox chunkBox, ChunkPos chunkPos, BlockPos pivot) { throw new UnsupportedOperationException(); }
		public SquareRoom() {}
	}
	public static class Stairs extends StrongholdGenerator.Piece {
		private static int SIZE_X;
		private static int SIZE_Y;
		private static int SIZE_Z;
		public Stairs(int chainLength, Random random, BlockBox boundingBox, Direction orientation) { throw new UnsupportedOperationException(); }
		public Stairs(NbtCompound nbt) { throw new UnsupportedOperationException(); }
		public void fillOpenings(StructurePiece start, StructurePiecesHolder holder, Random random) { throw new UnsupportedOperationException(); }
		public static StrongholdGenerator.Stairs create(StructurePiecesHolder holder, Random random, int x, int y, int z, Direction orientation, int chainLength) { throw new UnsupportedOperationException(); }
		public void generate(StructureWorldAccess world, StructureAccessor structureAccessor, ChunkGenerator chunkGenerator, Random random, BlockBox chunkBox, ChunkPos chunkPos, BlockPos pivot) { throw new UnsupportedOperationException(); }
		public Stairs() {}
	}
	public static class Start extends StrongholdGenerator.SpiralStaircase {
		public StrongholdGenerator.PieceData lastPiece;
		public StrongholdGenerator.PortalRoom portalRoom;
		public List<StructurePiece> pieces;
		public Start(Random random, int i, int j) { throw new UnsupportedOperationException(); }
		public Start(NbtCompound nbtCompound) { throw new UnsupportedOperationException(); }
		public BlockPos getCenter() { throw new UnsupportedOperationException(); }
		public Start() {}
	}
	static class StoneBrickRandomizer extends StructurePiece.BlockRandomizer {
		public void setBlock(Random random, int x, int y, int z, boolean placeBlock) { throw new UnsupportedOperationException(); }
	}
	public abstract static class Turn extends StrongholdGenerator.Piece {
		protected static int SIZE_X;
		protected static int SIZE_Y;
		protected static int SIZE_Z;
		public Turn(StructurePieceType structurePieceType, int i, BlockBox blockBox) { throw new UnsupportedOperationException(); }
		public Turn(StructurePieceType structurePieceType, NbtCompound nbtCompound) { throw new UnsupportedOperationException(); }
		public Turn() {}
	}
}
