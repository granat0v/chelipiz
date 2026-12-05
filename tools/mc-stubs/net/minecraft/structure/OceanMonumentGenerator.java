package net.minecraft.structure;

import com.google.common.collect.ImmutableSet;
import com.google.common.collect.Lists;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import it.unimi.dsi.fastutil.objects.ObjectListIterator;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.SpawnReason;
import net.minecraft.entity.mob.ElderGuardianEntity;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.util.Util;
import net.minecraft.util.math.BlockBox;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.StructureWorldAccess;
import net.minecraft.world.gen.StructureAccessor;
import net.minecraft.world.gen.chunk.ChunkGenerator;
import java.util.List;
import java.util.Set;

public class OceanMonumentGenerator {
	public OceanMonumentGenerator() { throw new UnsupportedOperationException(); }
	public static class Base extends OceanMonumentGenerator.Piece {
		private static int SIZE_X;
		private static int SIZE_Y;
		private static int SIZE_Z;
		public static int BIOME_CHECK_RADIUS;
		private static int MONUMENT_SIZE;
		private OceanMonumentGenerator.PieceSetting entryPieceSetting;
		private OceanMonumentGenerator.PieceSetting coreRoomPieceSetting;
		private List<OceanMonumentGenerator.Piece> children;
		public Base(Random random, int x, int z, Direction orientation) { throw new UnsupportedOperationException(); }
		public Base(NbtCompound nbt) { throw new UnsupportedOperationException(); }
		private List<OceanMonumentGenerator.PieceSetting> setupPieces(Random random) { throw new UnsupportedOperationException(); }
		public void generate(StructureWorldAccess world, StructureAccessor structureAccessor, ChunkGenerator chunkGenerator, Random random, BlockBox chunkBox, ChunkPos chunkPos, BlockPos pivot) { throw new UnsupportedOperationException(); }
		private void generateWing(boolean side, int start, StructureWorldAccess world, Random random, BlockBox box) { throw new UnsupportedOperationException(); }
		private void generateEntranceArches(StructureWorldAccess world, Random random, BlockBox box) { throw new UnsupportedOperationException(); }
		private void generateEntranceWall(StructureWorldAccess world, Random random, BlockBox box) { throw new UnsupportedOperationException(); }
		private void generateRoof(StructureWorldAccess world, Random random, BlockBox box) { throw new UnsupportedOperationException(); }
		private void generateLevelOne(StructureWorldAccess world, Random random, BlockBox box) { throw new UnsupportedOperationException(); }
		private void generateLevelTwo(StructureWorldAccess world, Random random, BlockBox box) { throw new UnsupportedOperationException(); }
		private void generateLevelThree(StructureWorldAccess world, Random random, BlockBox box) { throw new UnsupportedOperationException(); }
		public Base() {}
	}
	public static class CoreRoom extends OceanMonumentGenerator.Piece {
		public CoreRoom(Direction orientation, OceanMonumentGenerator.PieceSetting setting) { throw new UnsupportedOperationException(); }
		public CoreRoom(NbtCompound nbt) { throw new UnsupportedOperationException(); }
		public void generate(StructureWorldAccess world, StructureAccessor structureAccessor, ChunkGenerator chunkGenerator, Random random, BlockBox chunkBox, ChunkPos chunkPos, BlockPos pivot) { throw new UnsupportedOperationException(); }
		public CoreRoom() {}
	}
	public static class DoubleXRoom extends OceanMonumentGenerator.Piece {
		public DoubleXRoom(Direction orientation, OceanMonumentGenerator.PieceSetting setting) { throw new UnsupportedOperationException(); }
		public DoubleXRoom(NbtCompound nbt) { throw new UnsupportedOperationException(); }
		public void generate(StructureWorldAccess world, StructureAccessor structureAccessor, ChunkGenerator chunkGenerator, Random random, BlockBox chunkBox, ChunkPos chunkPos, BlockPos pivot) { throw new UnsupportedOperationException(); }
		public DoubleXRoom() {}
	}
	static class DoubleXRoomFactory implements OceanMonumentGenerator.PieceFactory {
		public boolean canGenerate(OceanMonumentGenerator.PieceSetting setting) { throw new UnsupportedOperationException(); }
		public OceanMonumentGenerator.Piece generate(Direction direction, OceanMonumentGenerator.PieceSetting setting, Random random) { throw new UnsupportedOperationException(); }
	}
	public static class DoubleXYRoom extends OceanMonumentGenerator.Piece {
		public DoubleXYRoom(Direction orientation, OceanMonumentGenerator.PieceSetting setting) { throw new UnsupportedOperationException(); }
		public DoubleXYRoom(NbtCompound nbt) { throw new UnsupportedOperationException(); }
		public void generate(StructureWorldAccess world, StructureAccessor structureAccessor, ChunkGenerator chunkGenerator, Random random, BlockBox chunkBox, ChunkPos chunkPos, BlockPos pivot) { throw new UnsupportedOperationException(); }
		public DoubleXYRoom() {}
	}
	static class DoubleXYRoomFactory implements OceanMonumentGenerator.PieceFactory {
		public boolean canGenerate(OceanMonumentGenerator.PieceSetting setting) { throw new UnsupportedOperationException(); }
		public OceanMonumentGenerator.Piece generate(Direction direction, OceanMonumentGenerator.PieceSetting setting, Random random) { throw new UnsupportedOperationException(); }
	}
	public static class DoubleYRoom extends OceanMonumentGenerator.Piece {
		public DoubleYRoom(Direction orientation, OceanMonumentGenerator.PieceSetting setting) { throw new UnsupportedOperationException(); }
		public DoubleYRoom(NbtCompound nbt) { throw new UnsupportedOperationException(); }
		public void generate(StructureWorldAccess world, StructureAccessor structureAccessor, ChunkGenerator chunkGenerator, Random random, BlockBox chunkBox, ChunkPos chunkPos, BlockPos pivot) { throw new UnsupportedOperationException(); }
		public DoubleYRoom() {}
	}
	static class DoubleYRoomFactory implements OceanMonumentGenerator.PieceFactory {
		public boolean canGenerate(OceanMonumentGenerator.PieceSetting setting) { throw new UnsupportedOperationException(); }
		public OceanMonumentGenerator.Piece generate(Direction direction, OceanMonumentGenerator.PieceSetting setting, Random random) { throw new UnsupportedOperationException(); }
	}
	public static class DoubleYZRoom extends OceanMonumentGenerator.Piece {
		public DoubleYZRoom(Direction orientation, OceanMonumentGenerator.PieceSetting setting) { throw new UnsupportedOperationException(); }
		public DoubleYZRoom(NbtCompound nbt) { throw new UnsupportedOperationException(); }
		public void generate(StructureWorldAccess world, StructureAccessor structureAccessor, ChunkGenerator chunkGenerator, Random random, BlockBox chunkBox, ChunkPos chunkPos, BlockPos pivot) { throw new UnsupportedOperationException(); }
		public DoubleYZRoom() {}
	}
	static class DoubleYZRoomFactory implements OceanMonumentGenerator.PieceFactory {
		public boolean canGenerate(OceanMonumentGenerator.PieceSetting setting) { throw new UnsupportedOperationException(); }
		public OceanMonumentGenerator.Piece generate(Direction direction, OceanMonumentGenerator.PieceSetting setting, Random random) { throw new UnsupportedOperationException(); }
	}
	public static class DoubleZRoom extends OceanMonumentGenerator.Piece {
		public DoubleZRoom(Direction orientation, OceanMonumentGenerator.PieceSetting setting) { throw new UnsupportedOperationException(); }
		public DoubleZRoom(NbtCompound nbt) { throw new UnsupportedOperationException(); }
		public void generate(StructureWorldAccess world, StructureAccessor structureAccessor, ChunkGenerator chunkGenerator, Random random, BlockBox chunkBox, ChunkPos chunkPos, BlockPos pivot) { throw new UnsupportedOperationException(); }
		public DoubleZRoom() {}
	}
	static class DoubleZRoomFactory implements OceanMonumentGenerator.PieceFactory {
		public boolean canGenerate(OceanMonumentGenerator.PieceSetting setting) { throw new UnsupportedOperationException(); }
		public OceanMonumentGenerator.Piece generate(Direction direction, OceanMonumentGenerator.PieceSetting setting, Random random) { throw new UnsupportedOperationException(); }
	}
	public static class Entry extends OceanMonumentGenerator.Piece {
		public Entry(Direction orientation, OceanMonumentGenerator.PieceSetting setting) { throw new UnsupportedOperationException(); }
		public Entry(NbtCompound nbt) { throw new UnsupportedOperationException(); }
		public void generate(StructureWorldAccess world, StructureAccessor structureAccessor, ChunkGenerator chunkGenerator, Random random, BlockBox chunkBox, ChunkPos chunkPos, BlockPos pivot) { throw new UnsupportedOperationException(); }
		public Entry() {}
	}
	public static class Penthouse extends OceanMonumentGenerator.Piece {
		public Penthouse(Direction orientation, BlockBox box) { throw new UnsupportedOperationException(); }
		public Penthouse(NbtCompound nbt) { throw new UnsupportedOperationException(); }
		public void generate(StructureWorldAccess world, StructureAccessor structureAccessor, ChunkGenerator chunkGenerator, Random random, BlockBox chunkBox, ChunkPos chunkPos, BlockPos pivot) { throw new UnsupportedOperationException(); }
		public Penthouse() {}
	}
	protected abstract static class Piece extends StructurePiece {
		protected static BlockState PRISMARINE;
		protected static BlockState PRISMARINE_BRICKS;
		protected static BlockState DARK_PRISMARINE;
		protected static BlockState ALSO_PRISMARINE_BRICKS;
		protected static BlockState SEA_LANTERN;
		protected static boolean DEFAULT_FILL_AIR;
		protected static BlockState WATER;
		protected static Set<Block> ICE_BLOCKS;
		protected static int BASE_SIZE_X;
		protected static int BASE_SIZE_Z;
		protected static int BASE_SIZE_Y;
		protected static int PIECE_GRID_SIZE_X;
		protected static int PIECE_GRID_SIZE_Z;
		protected static int PIECE_GRID_SIZE_Y;
		protected static int LEVEL_TWO_INDEX_BOUND;
		protected static int LEVEL_THREE_INDEX_BOUND;
		protected static int TWO_ZERO_ZERO_INDEX;
		protected static int TWO_TWO_ZERO_INDEX;
		protected static int ZERO_ONE_ZERO_INDEX;
		protected static int FOUR_ONE_ZERO_INDEX;
		protected static int WING_ROOM_A;
		protected static int WING_ROOM_B;
		protected static int CORE_ROOM;
		protected OceanMonumentGenerator.PieceSetting setting;
		protected static int getIndex(int x, int y, int z) { throw new UnsupportedOperationException(); }
		public Piece(StructurePieceType type, Direction orientation, int length, BlockBox box) { throw new UnsupportedOperationException(); }
		public Piece(StructurePieceType type, int length, Direction orientation, OceanMonumentGenerator.PieceSetting setting, int x, int y, int z) { throw new UnsupportedOperationException(); }
		private static BlockBox createBox(Direction orientation, OceanMonumentGenerator.PieceSetting setting, int x, int y, int z) { throw new UnsupportedOperationException(); }
		public Piece(StructurePieceType structurePieceType, NbtCompound nbtCompound) { throw new UnsupportedOperationException(); }
		protected void writeNbt(StructureContext context, NbtCompound nbt) { throw new UnsupportedOperationException(); }
		protected void setAirAndWater(StructureWorldAccess world, BlockBox box, int x, int y, int z, int width, int height, int depth) { throw new UnsupportedOperationException(); }
		protected void generateVerticalConnection(StructureWorldAccess world, BlockBox box, int x, int z, boolean neighbor) { throw new UnsupportedOperationException(); }
		protected void fillArea(StructureWorldAccess world, BlockBox box, int x, int y, int z, int width, int height, int depth, BlockState state) { throw new UnsupportedOperationException(); }
		protected boolean boxIntersects(BlockBox box, int x1, int z1, int x2, int z2) { throw new UnsupportedOperationException(); }
		protected void spawnElderGuardian(StructureWorldAccess world, BlockBox box, int x, int y, int z) { throw new UnsupportedOperationException(); }
		public Piece() {}
	}
	interface PieceFactory {
		boolean canGenerate(OceanMonumentGenerator.PieceSetting setting);
		OceanMonumentGenerator.Piece generate(Direction direction, OceanMonumentGenerator.PieceSetting setting, Random random);
	}
	static class PieceSetting {
		public int roomIndex;
		public OceanMonumentGenerator.PieceSetting[] neighbors;
		public boolean[] neighborPresences;
		public boolean used;
		public boolean entrance;
		private int entranceDistance;
		public PieceSetting(int index) { throw new UnsupportedOperationException(); }
		public void setNeighbor(Direction orientation, OceanMonumentGenerator.PieceSetting setting) { throw new UnsupportedOperationException(); }
		public void checkNeighborStates() { throw new UnsupportedOperationException(); }
		public boolean hasEntranceConnection(int distance) { throw new UnsupportedOperationException(); }
		public boolean isAboveLevelThree() { throw new UnsupportedOperationException(); }
		public int countNeighbors() { throw new UnsupportedOperationException(); }
		public PieceSetting() {}
	}
	public static class SimpleRoom extends OceanMonumentGenerator.Piece {
		private int roomType;
		public SimpleRoom(Direction orientation, OceanMonumentGenerator.PieceSetting setting, Random random) { throw new UnsupportedOperationException(); }
		public SimpleRoom(NbtCompound nbt) { throw new UnsupportedOperationException(); }
		public void generate(StructureWorldAccess world, StructureAccessor structureAccessor, ChunkGenerator chunkGenerator, Random random, BlockBox chunkBox, ChunkPos chunkPos, BlockPos pivot) { throw new UnsupportedOperationException(); }
		public SimpleRoom() {}
	}
	static class SimpleRoomFactory implements OceanMonumentGenerator.PieceFactory {
		public boolean canGenerate(OceanMonumentGenerator.PieceSetting setting) { throw new UnsupportedOperationException(); }
		public OceanMonumentGenerator.Piece generate(Direction direction, OceanMonumentGenerator.PieceSetting setting, Random random) { throw new UnsupportedOperationException(); }
	}
	public static class SimpleRoomTop extends OceanMonumentGenerator.Piece {
		public SimpleRoomTop(Direction orientation, OceanMonumentGenerator.PieceSetting setting) { throw new UnsupportedOperationException(); }
		public SimpleRoomTop(NbtCompound nbt) { throw new UnsupportedOperationException(); }
		public void generate(StructureWorldAccess world, StructureAccessor structureAccessor, ChunkGenerator chunkGenerator, Random random, BlockBox chunkBox, ChunkPos chunkPos, BlockPos pivot) { throw new UnsupportedOperationException(); }
		public SimpleRoomTop() {}
	}
	static class SimpleRoomTopFactory implements OceanMonumentGenerator.PieceFactory {
		public boolean canGenerate(OceanMonumentGenerator.PieceSetting setting) { throw new UnsupportedOperationException(); }
		public OceanMonumentGenerator.Piece generate(Direction direction, OceanMonumentGenerator.PieceSetting setting, Random random) { throw new UnsupportedOperationException(); }
	}
	public static class WingRoom extends OceanMonumentGenerator.Piece {
		private int roomType;
		public WingRoom(Direction orientation, BlockBox box, int wing) { throw new UnsupportedOperationException(); }
		public WingRoom(NbtCompound nbt) { throw new UnsupportedOperationException(); }
		public void generate(StructureWorldAccess world, StructureAccessor structureAccessor, ChunkGenerator chunkGenerator, Random random, BlockBox chunkBox, ChunkPos chunkPos, BlockPos pivot) { throw new UnsupportedOperationException(); }
		public WingRoom() {}
	}
}
