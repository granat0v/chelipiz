package net.minecraft.structure;

import com.google.common.collect.Lists;
import net.minecraft.block.*;
import net.minecraft.block.entity.MobSpawnerBlockEntity;
import net.minecraft.block.enums.RailShape;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.SpawnReason;
import net.minecraft.entity.vehicle.ChestMinecartEntity;
import net.minecraft.loot.LootTable;
import net.minecraft.loot.LootTables;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.tag.BiomeTags;
import net.minecraft.util.math.BlockBox;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.BlockView;
import net.minecraft.world.StructureWorldAccess;
import net.minecraft.world.WorldAccess;
import net.minecraft.world.WorldView;
import net.minecraft.world.gen.StructureAccessor;
import net.minecraft.world.gen.chunk.ChunkGenerator;
import net.minecraft.world.gen.structure.MineshaftStructure;
import org.jspecify.annotations.Nullable;
import java.util.List;

public class MineshaftGenerator {
	private static int MIN_CORRIDOR_LENGTH;
	private static int MIN_CORRIDOR_WIDTH;
	private static int MAX_CORRIDOR_LENGTH;
	private static int MAX_CHAIN_DEPTH;
	private static int MAX_PIECE_COUNT;
	private static int MAX_CORRIDOR_WIDTH;
	public static int MAX_SHAFT_LENGTH;
	private static MineshaftGenerator.MineshaftPart pickPiece(StructurePiecesHolder holder, Random random, int x, int y, int z, Direction orientation, int chainLength, MineshaftStructure.Type type) { throw new UnsupportedOperationException(); }
	static MineshaftGenerator.MineshaftPart pieceGenerator(StructurePiece start, StructurePiecesHolder holder, Random random, int x, int y, int z, Direction orientation, int chainLength) { throw new UnsupportedOperationException(); }
	public static class MineshaftCorridor extends MineshaftGenerator.MineshaftPart {
		private boolean hasRails;
		private boolean hasCobwebs;
		private boolean hasSpawner;
		private int length;
		public MineshaftCorridor(NbtCompound nbt) { throw new UnsupportedOperationException(); }
		protected void writeNbt(StructureContext context, NbtCompound nbt) { throw new UnsupportedOperationException(); }
		public MineshaftCorridor(int chainLength, Random random, BlockBox boundingBox, Direction orientation, MineshaftStructure.Type type) { throw new UnsupportedOperationException(); }
		public static BlockBox getBoundingBox(StructurePiecesHolder holder, Random random, int x, int y, int z, Direction orientation) { throw new UnsupportedOperationException(); }
		public void fillOpenings(StructurePiece start, StructurePiecesHolder holder, Random random) { throw new UnsupportedOperationException(); }
		protected boolean addChest(StructureWorldAccess world, BlockBox boundingBox, Random random, int x, int y, int z, RegistryKey<LootTable> lootTable) { throw new UnsupportedOperationException(); }
		public void generate(StructureWorldAccess world, StructureAccessor structureAccessor, ChunkGenerator chunkGenerator, Random random, BlockBox chunkBox, ChunkPos chunkPos, BlockPos pivot) { throw new UnsupportedOperationException(); }
		private void fillSupportBeam(StructureWorldAccess world, BlockBox box, int x, int y, int z) { throw new UnsupportedOperationException(); }
		protected void fillDownwards(StructureWorldAccess world, BlockState state, int x, int y, int z, BlockBox box) { throw new UnsupportedOperationException(); }
		protected void fillSupportBeam(StructureWorldAccess world, BlockState state, int x, int y, int z, BlockBox box) { throw new UnsupportedOperationException(); }
		private static void fillColumn(StructureWorldAccess world, BlockState state, BlockPos.Mutable pos, int startY, int endY) { throw new UnsupportedOperationException(); }
		private boolean isUpsideSolidFullSquare(WorldView world, BlockPos pos, BlockState state) { throw new UnsupportedOperationException(); }
		private boolean sideCoversSmallSquare(WorldView world, BlockPos pos, BlockState state) { throw new UnsupportedOperationException(); }
		private void generateSupports(StructureWorldAccess world, BlockBox boundingBox, int minX, int minY, int z, int maxY, int maxX, Random random) { throw new UnsupportedOperationException(); }
		private void addCobwebsUnderground(StructureWorldAccess world, BlockBox box, Random random, float threshold, int x, int y, int z) { throw new UnsupportedOperationException(); }
		private boolean hasSolidNeighborBlocks(StructureWorldAccess world, BlockBox box, int x, int y, int z, int count) { throw new UnsupportedOperationException(); }
		public MineshaftCorridor() {}
	}
	public static class MineshaftCrossing extends MineshaftGenerator.MineshaftPart {
		private Direction direction;
		private boolean twoFloors;
		public MineshaftCrossing(NbtCompound nbt) { throw new UnsupportedOperationException(); }
		protected void writeNbt(StructureContext context, NbtCompound nbt) { throw new UnsupportedOperationException(); }
		public MineshaftCrossing(int chainLength, BlockBox boundingBox, Direction orientation, MineshaftStructure.Type type) { throw new UnsupportedOperationException(); }
		public static BlockBox getBoundingBox(StructurePiecesHolder holder, Random random, int x, int y, int z, Direction orientation) { throw new UnsupportedOperationException(); }
		public void fillOpenings(StructurePiece start, StructurePiecesHolder holder, Random random) { throw new UnsupportedOperationException(); }
		public void generate(StructureWorldAccess world, StructureAccessor structureAccessor, ChunkGenerator chunkGenerator, Random random, BlockBox chunkBox, ChunkPos chunkPos, BlockPos pivot) { throw new UnsupportedOperationException(); }
		private void generateCrossingPillar(StructureWorldAccess world, BlockBox boundingBox, int x, int minY, int z, int maxY) { throw new UnsupportedOperationException(); }
		public MineshaftCrossing() {}
	}
	abstract static class MineshaftPart extends StructurePiece {
		protected MineshaftStructure.Type mineshaftType;
		public MineshaftPart(StructurePieceType structurePieceType, int chainLength, MineshaftStructure.Type type, BlockBox box) { throw new UnsupportedOperationException(); }
		public MineshaftPart(StructurePieceType structurePieceType, NbtCompound nbtCompound) { throw new UnsupportedOperationException(); }
		protected boolean canAddBlock(WorldView world, int x, int y, int z, BlockBox box) { throw new UnsupportedOperationException(); }
		protected void writeNbt(StructureContext context, NbtCompound nbt) { throw new UnsupportedOperationException(); }
		protected boolean isSolidCeiling(BlockView world, BlockBox boundingBox, int minX, int maxX, int y, int z) { throw new UnsupportedOperationException(); }
		protected boolean cannotGenerate(WorldAccess world, BlockBox box) { throw new UnsupportedOperationException(); }
		protected void tryPlaceFloor(StructureWorldAccess world, BlockBox box, BlockState state, int x, int y, int z) { throw new UnsupportedOperationException(); }
		public MineshaftPart() {}
	}
	public static class MineshaftRoom extends MineshaftGenerator.MineshaftPart {
		private List<BlockBox> entrances;
		public MineshaftRoom(int chainLength, Random random, int x, int z, MineshaftStructure.Type type) { throw new UnsupportedOperationException(); }
		public MineshaftRoom(NbtCompound nbt) { throw new UnsupportedOperationException(); }
		public void fillOpenings(StructurePiece start, StructurePiecesHolder holder, Random random) { throw new UnsupportedOperationException(); }
		public void generate(StructureWorldAccess world, StructureAccessor structureAccessor, ChunkGenerator chunkGenerator, Random random, BlockBox chunkBox, ChunkPos chunkPos, BlockPos pivot) { throw new UnsupportedOperationException(); }
		public void translate(int x, int y, int z) { throw new UnsupportedOperationException(); }
		protected void writeNbt(StructureContext context, NbtCompound nbt) { throw new UnsupportedOperationException(); }
		public MineshaftRoom() {}
	}
	public static class MineshaftStairs extends MineshaftGenerator.MineshaftPart {
		public MineshaftStairs(int chainLength, BlockBox boundingBox, Direction orientation, MineshaftStructure.Type type) { throw new UnsupportedOperationException(); }
		public MineshaftStairs(NbtCompound nbt) { throw new UnsupportedOperationException(); }
		public static BlockBox getBoundingBox(StructurePiecesHolder holder, Random random, int x, int y, int z, Direction orientation) { throw new UnsupportedOperationException(); }
		public void fillOpenings(StructurePiece start, StructurePiecesHolder holder, Random random) { throw new UnsupportedOperationException(); }
		public void generate(StructureWorldAccess world, StructureAccessor structureAccessor, ChunkGenerator chunkGenerator, Random random, BlockBox chunkBox, ChunkPos chunkPos, BlockPos pivot) { throw new UnsupportedOperationException(); }
		public MineshaftStairs() {}
	}
}
