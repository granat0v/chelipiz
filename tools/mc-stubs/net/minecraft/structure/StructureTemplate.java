package net.minecraft.structure;

import com.google.common.annotations.VisibleForTesting;
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.mojang.datafixers.util.Pair;
import com.mojang.logging.LogUtils;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import net.minecraft.SharedConstants;
import net.minecraft.block.*;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.block.entity.JigsawBlockEntity;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.SpawnReason;
import net.minecraft.entity.decoration.painting.PaintingEntity;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.fluid.FluidState;
import net.minecraft.inventory.LootableInventory;
import net.minecraft.nbt.*;
import net.minecraft.registry.RegistryEntryLookup;
import net.minecraft.registry.RegistryKey;
import net.minecraft.storage.NbtReadView;
import net.minecraft.storage.NbtWriteView;
import net.minecraft.structure.pool.StructurePool;
import net.minecraft.structure.pool.StructurePools;
import net.minecraft.structure.processor.StructureProcessor;
import net.minecraft.util.BlockMirror;
import net.minecraft.util.BlockRotation;
import net.minecraft.util.ErrorReporter;
import net.minecraft.util.Identifier;
import net.minecraft.util.collection.IdList;
import net.minecraft.util.math.*;
import net.minecraft.util.math.random.Random;
import net.minecraft.util.shape.BitSetVoxelSet;
import net.minecraft.util.shape.VoxelSet;
import net.minecraft.world.EmptyBlockView;
import net.minecraft.world.ServerWorldAccess;
import net.minecraft.world.World;
import net.minecraft.world.WorldAccess;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import java.util.*;
import java.util.stream.Collectors;

public class StructureTemplate {
	private static Logger LOGGER;
	public static String PALETTE_KEY;
	public static String PALETTES_KEY;
	public static String ENTITIES_KEY;
	public static String BLOCKS_KEY;
	public static String BLOCKS_POS_KEY;
	public static String BLOCKS_STATE_KEY;
	public static String BLOCKS_NBT_KEY;
	public static String ENTITIES_POS_KEY;
	public static String ENTITIES_BLOCK_POS_KEY;
	public static String ENTITIES_NBT_KEY;
	public static String SIZE_KEY;
	private List<StructureTemplate.PalettedBlockInfoList> blockInfoLists;
	private List<StructureTemplate.StructureEntityInfo> entities;
	private Vec3i size;
	private String author;
	public Vec3i getSize() { throw new UnsupportedOperationException(); }
	public void setAuthor(String author) { throw new UnsupportedOperationException(); }
	public String getAuthor() { throw new UnsupportedOperationException(); }
	public void saveFromWorld(World world, BlockPos start, Vec3i dimensions, boolean includeEntities, List<Block> ignoredBlocks) { throw new UnsupportedOperationException(); }
	private static void categorize(StructureTemplate.StructureBlockInfo blockInfo, List<StructureTemplate.StructureBlockInfo> fullBlocks, List<StructureTemplate.StructureBlockInfo> blocksWithNbt, List<StructureTemplate.StructureBlockInfo> otherBlocks) { throw new UnsupportedOperationException(); }
	private static List<StructureTemplate.StructureBlockInfo> combineSorted(List<StructureTemplate.StructureBlockInfo> fullBlocks, List<StructureTemplate.StructureBlockInfo> blocksWithNbt, List<StructureTemplate.StructureBlockInfo> otherBlocks) { throw new UnsupportedOperationException(); }
	private void addEntitiesFromWorld(World world, BlockPos firstCorner, BlockPos secondCorner, ErrorReporter errorReporter) { throw new UnsupportedOperationException(); }
	public List<StructureTemplate.StructureBlockInfo> getInfosForBlock(BlockPos pos, StructurePlacementData placementData, Block block) { throw new UnsupportedOperationException(); }
	public List<StructureTemplate.JigsawBlockInfo> getJigsawInfos(BlockPos pos, BlockRotation rotation) { throw new UnsupportedOperationException(); }
	public ObjectArrayList<StructureTemplate.StructureBlockInfo> getInfosForBlock(BlockPos pos, StructurePlacementData placementData, Block block, boolean transformed) { throw new UnsupportedOperationException(); }
	public BlockPos transformBox(StructurePlacementData placementData1, BlockPos pos1, StructurePlacementData placementData2, BlockPos pos2) { throw new UnsupportedOperationException(); }
	public static BlockPos transform(StructurePlacementData placementData, BlockPos pos) { throw new UnsupportedOperationException(); }
	public boolean place(ServerWorldAccess world, BlockPos pos, BlockPos pivot, StructurePlacementData placementData, Random random, int flags) { throw new UnsupportedOperationException(); }
	public static void updateCorner(WorldAccess world, int flags, VoxelSet set, BlockPos startPos) { throw new UnsupportedOperationException(); }
	public static void updateCorner(WorldAccess world, int flags, VoxelSet set, int startX, int startY, int startZ) { throw new UnsupportedOperationException(); }
	public static List<StructureTemplate.StructureBlockInfo> process(ServerWorldAccess world, BlockPos pos, BlockPos pivot, StructurePlacementData placementData, List<StructureTemplate.StructureBlockInfo> infos) { throw new UnsupportedOperationException(); }
	private void spawnEntities(ServerWorldAccess world, BlockPos pos, BlockMirror mirror, BlockRotation rotation, BlockPos pivot, BlockBox area, boolean initializeMobs, ErrorReporter errorReporter) { throw new UnsupportedOperationException(); }
	private static Optional<Entity> getEntity(ErrorReporter errorReporter, ServerWorldAccess world, NbtCompound nbt) { throw new UnsupportedOperationException(); }
	public Vec3i getRotatedSize(BlockRotation rotation) { throw new UnsupportedOperationException(); }
	public static BlockPos transformAround(BlockPos pos, BlockMirror mirror, BlockRotation rotation, BlockPos pivot) { throw new UnsupportedOperationException(); }
	public static Vec3d transformAround(Vec3d point, BlockMirror mirror, BlockRotation rotation, BlockPos pivot) { throw new UnsupportedOperationException(); }
	public BlockPos offsetByTransformedSize(BlockPos pos, BlockMirror mirror, BlockRotation rotation) { throw new UnsupportedOperationException(); }
	public static BlockPos applyTransformedOffset(BlockPos pos, BlockMirror mirror, BlockRotation rotation, int offsetX, int offsetZ) { throw new UnsupportedOperationException(); }
	public BlockBox calculateBoundingBox(StructurePlacementData placementData, BlockPos pos) { throw new UnsupportedOperationException(); }
	public BlockBox calculateBoundingBox(BlockPos pos, BlockRotation rotation, BlockPos pivot, BlockMirror mirror) { throw new UnsupportedOperationException(); }
	protected static BlockBox createBox(BlockPos pos, BlockRotation rotation, BlockPos pivot, BlockMirror mirror, Vec3i dimensions) { throw new UnsupportedOperationException(); }
	public NbtCompound writeNbt(NbtCompound nbt) { throw new UnsupportedOperationException(); }
	public void readNbt(RegistryEntryLookup<Block> blockLookup, NbtCompound nbt) { throw new UnsupportedOperationException(); }
	private void loadPalettedBlockInfo(RegistryEntryLookup<Block> blockLookup, NbtList paletteList, NbtList blocks) { throw new UnsupportedOperationException(); }
	private NbtList createNbtIntList(int... ints) { throw new UnsupportedOperationException(); }
	private NbtList createNbtDoubleList(double... doubles) { throw new UnsupportedOperationException(); }
	public static JigsawBlockEntity.Joint readJoint(NbtCompound nbt, BlockState state) { throw new UnsupportedOperationException(); }
	public static JigsawBlockEntity.Joint getJointFromFacing(BlockState state) { throw new UnsupportedOperationException(); }
	public record JigsawBlockInfo(StructureTemplate.StructureBlockInfo info, JigsawBlockEntity.Joint jointType, Identifier name, RegistryKey<StructurePool> pool, Identifier target, int placementPriority, int selectionPriority) {
		public static StructureTemplate.JigsawBlockInfo of(StructureTemplate.StructureBlockInfo structureBlockInfo) { throw new UnsupportedOperationException(); }
		public String toString() { throw new UnsupportedOperationException(); }
		public StructureTemplate.JigsawBlockInfo withInfo(StructureTemplate.StructureBlockInfo structureBlockInfo) { throw new UnsupportedOperationException(); }
	}
	static class Palette implements Iterable<BlockState> {
		public static BlockState AIR;
		private IdList<BlockState> ids;
		private int currentIndex;
		public int getId(BlockState state) { throw new UnsupportedOperationException(); }
		public BlockState getState(int id) { throw new UnsupportedOperationException(); }
		public Iterator<BlockState> iterator() { throw new UnsupportedOperationException(); }
		public void set(BlockState state, int id) { throw new UnsupportedOperationException(); }
	}
	public static final class PalettedBlockInfoList {
		private List<StructureTemplate.StructureBlockInfo> infos;
		private Map<Block, List<StructureTemplate.StructureBlockInfo>> blockToInfos;
		private List<StructureTemplate.JigsawBlockInfo> jigsawBlockInfos;
		public PalettedBlockInfoList(List<StructureTemplate.StructureBlockInfo> infos) { throw new UnsupportedOperationException(); }
		public List<StructureTemplate.JigsawBlockInfo> getOrCreateJigsawBlockInfos() { throw new UnsupportedOperationException(); }
		public List<StructureTemplate.StructureBlockInfo> getAll() { throw new UnsupportedOperationException(); }
		public List<StructureTemplate.StructureBlockInfo> getAllOf(Block block) { throw new UnsupportedOperationException(); }
		public PalettedBlockInfoList() {}
	}
	public record StructureBlockInfo(BlockPos pos, BlockState state, NbtCompound nbt) {
		public String toString() { throw new UnsupportedOperationException(); }
	}
	public static class StructureEntityInfo {
		public Vec3d pos;
		public BlockPos blockPos;
		public NbtCompound nbt;
		public StructureEntityInfo(Vec3d entityPos, BlockPos entityBlockPos, NbtCompound entityNbt) { throw new UnsupportedOperationException(); }
		public StructureEntityInfo() {}
	}
}
