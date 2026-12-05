package net.minecraft.structure;

import com.google.common.collect.ImmutableSet;
import net.minecraft.block.*;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.block.entity.ChestBlockEntity;
import net.minecraft.block.entity.DispenserBlockEntity;
import net.minecraft.fluid.FluidState;
import net.minecraft.loot.LootTable;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.registry.Registries;
import net.minecraft.registry.RegistryKey;
import net.minecraft.util.BlockMirror;
import net.minecraft.util.BlockRotation;
import net.minecraft.util.math.BlockBox;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.*;
import net.minecraft.world.gen.StructureAccessor;
import net.minecraft.world.gen.chunk.ChunkGenerator;
import org.jspecify.annotations.Nullable;
import java.util.List;
import java.util.Set;
import java.util.stream.Stream;

public abstract class StructurePiece {
	private static Set<Block> BLOCKS_NEEDING_POST_PROCESSING;
	protected static BlockState AIR;
	private static int CHUNK_SIZE;
	private static int NO_ORIENTATION;
	protected BlockBox boundingBox;
	private Direction facing;
	private BlockMirror mirror;
	private BlockRotation rotation;
	protected int chainLength;
	private StructurePieceType type;
	public StructurePiece(StructurePieceType type, int length, BlockBox boundingBox) { throw new UnsupportedOperationException(); }
	public StructurePiece(StructurePieceType type, NbtCompound nbt) { throw new UnsupportedOperationException(); }
	protected static BlockBox createBox(int x, int y, int z, Direction orientation, int width, int height, int depth) { throw new UnsupportedOperationException(); }
	protected static Direction getRandomHorizontalDirection(Random random) { throw new UnsupportedOperationException(); }
	public final NbtCompound toNbt(StructureContext context) { throw new UnsupportedOperationException(); }
	protected abstract void writeNbt(StructureContext context, NbtCompound nbt);
	public void fillOpenings(StructurePiece start, StructurePiecesHolder holder, Random random) { throw new UnsupportedOperationException(); }
	public abstract void generate(StructureWorldAccess world, StructureAccessor structureAccessor, ChunkGenerator chunkGenerator, Random random, BlockBox chunkBox, ChunkPos chunkPos, BlockPos pivot);
	public BlockBox getBoundingBox() { throw new UnsupportedOperationException(); }
	public int getChainLength() { throw new UnsupportedOperationException(); }
	public void setChainLength(int chainLength) { throw new UnsupportedOperationException(); }
	public boolean intersectsChunk(ChunkPos pos, int offset) { throw new UnsupportedOperationException(); }
	public BlockPos getCenter() { throw new UnsupportedOperationException(); }
	protected BlockPos.Mutable offsetPos(int x, int y, int z) { throw new UnsupportedOperationException(); }
	protected int applyXTransform(int x, int z) { throw new UnsupportedOperationException(); }
	protected int applyYTransform(int y) { throw new UnsupportedOperationException(); }
	protected int applyZTransform(int x, int z) { throw new UnsupportedOperationException(); }
	protected void addBlock(StructureWorldAccess world, BlockState block, int x, int y, int z, BlockBox box) { throw new UnsupportedOperationException(); }
	protected boolean canAddBlock(WorldView world, int x, int y, int z, BlockBox box) { throw new UnsupportedOperationException(); }
	protected BlockState getBlockAt(BlockView world, int x, int y, int z, BlockBox box) { throw new UnsupportedOperationException(); }
	protected boolean isUnderSeaLevel(WorldView world, int x, int z, int y, BlockBox box) { throw new UnsupportedOperationException(); }
	protected void fill(StructureWorldAccess world, BlockBox bounds, int minX, int minY, int minZ, int maxX, int maxY, int maxZ) { throw new UnsupportedOperationException(); }
	protected void fillWithOutline(StructureWorldAccess world, BlockBox box, int minX, int minY, int minZ, int maxX, int maxY, int maxZ, BlockState outline, BlockState inside, boolean cantReplaceAir) { throw new UnsupportedOperationException(); }
	protected void fillWithOutline(StructureWorldAccess world, BlockBox box, BlockBox fillBox, BlockState outline, BlockState inside, boolean cantReplaceAir) { throw new UnsupportedOperationException(); }
	protected void fillWithOutline(StructureWorldAccess world, BlockBox box, int minX, int minY, int minZ, int maxX, int maxY, int maxZ, boolean cantReplaceAir, Random random, StructurePiece.BlockRandomizer randomizer) { throw new UnsupportedOperationException(); }
	protected void fillWithOutline(StructureWorldAccess world, BlockBox box, BlockBox fillBox, boolean cantReplaceAir, Random random, StructurePiece.BlockRandomizer randomizer) { throw new UnsupportedOperationException(); }
	protected void fillWithOutlineUnderSeaLevel(StructureWorldAccess world, BlockBox box, Random random, float blockChance, int minX, int minY, int minZ, int maxX, int maxY, int maxZ, BlockState outline, BlockState inside, boolean cantReplaceAir, boolean stayBelowSeaLevel) { throw new UnsupportedOperationException(); }
	protected void addBlockWithRandomThreshold(StructureWorldAccess world, BlockBox bounds, Random random, float threshold, int x, int y, int z, BlockState state) { throw new UnsupportedOperationException(); }
	protected void fillHalfEllipsoid(StructureWorldAccess world, BlockBox bounds, int minX, int minY, int minZ, int maxX, int maxY, int maxZ, BlockState block, boolean cantReplaceAir) { throw new UnsupportedOperationException(); }
	protected void fillDownwards(StructureWorldAccess world, BlockState state, int x, int y, int z, BlockBox box) { throw new UnsupportedOperationException(); }
	protected boolean canReplace(BlockState state) { throw new UnsupportedOperationException(); }
	protected boolean addChest(StructureWorldAccess world, BlockBox boundingBox, Random random, int x, int y, int z, RegistryKey<LootTable> lootTable) { throw new UnsupportedOperationException(); }
	public static BlockState orientateChest(BlockView world, BlockPos pos, BlockState state) { throw new UnsupportedOperationException(); }
	protected boolean addChest(ServerWorldAccess world, BlockBox boundingBox, Random random, BlockPos pos, RegistryKey<LootTable> lootTable, BlockState block) { throw new UnsupportedOperationException(); }
	protected boolean addDispenser(StructureWorldAccess world, BlockBox boundingBox, Random random, int x, int y, int z, Direction facing, RegistryKey<LootTable> lootTable) { throw new UnsupportedOperationException(); }
	public void translate(int x, int y, int z) { throw new UnsupportedOperationException(); }
	public static BlockBox boundingBox(Stream<StructurePiece> pieces) { throw new UnsupportedOperationException(); }
	public static StructurePiece firstIntersecting(List<StructurePiece> pieces, BlockBox box) { throw new UnsupportedOperationException(); }
	public Direction getFacing() { throw new UnsupportedOperationException(); }
	public void setOrientation(Direction orientation) { throw new UnsupportedOperationException(); }
	public BlockRotation getRotation() { throw new UnsupportedOperationException(); }
	public BlockMirror getMirror() { throw new UnsupportedOperationException(); }
	public StructurePieceType getType() { throw new UnsupportedOperationException(); }
	public abstract static class BlockRandomizer {
		protected BlockState block;
		public abstract void setBlock(Random random, int x, int y, int z, boolean placeBlock);
		public BlockState getBlock() { throw new UnsupportedOperationException(); }
	}
	public StructurePiece() {}
}
