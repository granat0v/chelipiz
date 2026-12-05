package net.minecraft.structure;

import com.google.common.collect.Lists;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.ChestBlock;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.block.entity.ChestBlockEntity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.SpawnReason;
import net.minecraft.entity.mob.DrownedEntity;
import net.minecraft.fluid.FluidState;
import net.minecraft.loot.LootTable;
import net.minecraft.loot.LootTables;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.registry.tag.FluidTags;
import net.minecraft.structure.processor.*;
import net.minecraft.structure.rule.AlwaysTruePosRuleTest;
import net.minecraft.structure.rule.AlwaysTrueRuleTest;
import net.minecraft.structure.rule.BlockMatchRuleTest;
import net.minecraft.structure.rule.blockentity.AppendLootRuleBlockEntityModifier;
import net.minecraft.util.BlockMirror;
import net.minecraft.util.BlockRotation;
import net.minecraft.util.Identifier;
import net.minecraft.util.Util;
import net.minecraft.util.math.BlockBox;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.intprovider.ConstantIntProvider;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.BlockView;
import net.minecraft.world.Heightmap;
import net.minecraft.world.ServerWorldAccess;
import net.minecraft.world.StructureWorldAccess;
import net.minecraft.world.gen.StructureAccessor;
import net.minecraft.world.gen.chunk.ChunkGenerator;
import net.minecraft.world.gen.structure.OceanRuinStructure;
import java.util.List;

public class OceanRuinGenerator {
	static StructureProcessor SUSPICIOUS_SAND_PROCESSOR;
	static StructureProcessor SUSPICIOUS_GRAVEL_PROCESSOR;
	private static Identifier[] WARM_RUINS;
	private static Identifier[] BRICK_RUINS;
	private static Identifier[] CRACKED_RUINS;
	private static Identifier[] MOSSY_RUINS;
	private static Identifier[] BIG_BRICK_RUINS;
	private static Identifier[] BIG_MOSSY_RUINS;
	private static Identifier[] BIG_CRACKED_RUINS;
	private static Identifier[] BIG_WARM_RUINS;
	private static StructureProcessor createArchaeologyStructureProcessor(Block baseBlock, Block suspiciousBlock, RegistryKey<LootTable> lootTable) { throw new UnsupportedOperationException(); }
	private static Identifier getRandomWarmRuin(Random random) { throw new UnsupportedOperationException(); }
	private static Identifier getRandomBigWarmRuin(Random random) { throw new UnsupportedOperationException(); }
	public static void addPieces(StructureTemplateManager manager, BlockPos pos, BlockRotation rotation, StructurePiecesHolder holder, Random random, OceanRuinStructure structure) { throw new UnsupportedOperationException(); }
	private static void addCluster(StructureTemplateManager manager, Random random, BlockRotation rotation, BlockPos pos, OceanRuinStructure structure, StructurePiecesHolder pieces) { throw new UnsupportedOperationException(); }
	private static List<BlockPos> getRoomPositions(Random random, BlockPos pos) { throw new UnsupportedOperationException(); }
	private static void addPieces(StructureTemplateManager manager, BlockPos pos, BlockRotation rotation, StructurePiecesHolder holder, Random random, OceanRuinStructure structure, boolean large, float integrity) { throw new UnsupportedOperationException(); }
	public static class Piece extends SimpleStructurePiece {
		private OceanRuinStructure.BiomeTemperature biomeType;
		private float integrity;
		private boolean large;
		public Piece(StructureTemplateManager structureTemplateManager, Identifier template, BlockPos pos, BlockRotation rotation, float integrity, OceanRuinStructure.BiomeTemperature biomeType, boolean large) { throw new UnsupportedOperationException(); }
		public Piece(StructureTemplateManager holder, NbtCompound nbt, BlockRotation rotation, float integrity, OceanRuinStructure.BiomeTemperature biomeType, boolean large) { throw new UnsupportedOperationException(); }
		private static StructurePlacementData createPlacementData(BlockRotation rotation, float integrity, OceanRuinStructure.BiomeTemperature temperature) { throw new UnsupportedOperationException(); }
		public static OceanRuinGenerator.Piece fromNbt(StructureTemplateManager structureTemplateManager, NbtCompound nbt) { throw new UnsupportedOperationException(); }
		protected void writeNbt(StructureContext context, NbtCompound nbt) { throw new UnsupportedOperationException(); }
		protected void handleMetadata(String metadata, BlockPos pos, ServerWorldAccess world, Random random, BlockBox boundingBox) { throw new UnsupportedOperationException(); }
		public void generate(StructureWorldAccess world, StructureAccessor structureAccessor, ChunkGenerator chunkGenerator, Random random, BlockBox chunkBox, ChunkPos chunkPos, BlockPos pivot) { throw new UnsupportedOperationException(); }
		private int getGenerationY(BlockPos start, BlockView world, BlockPos end) { throw new UnsupportedOperationException(); }
		public Piece() {}
	}
}
