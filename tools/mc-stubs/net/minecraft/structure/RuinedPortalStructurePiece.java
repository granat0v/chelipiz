package net.minecraft.structure;

import com.google.common.collect.Lists;
import com.mojang.serialization.Codec;
import com.mojang.serialization.Dynamic;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.block.*;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.nbt.NbtOps;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.state.property.BooleanProperty;
import net.minecraft.structure.processor.*;
import net.minecraft.structure.rule.AlwaysTrueRuleTest;
import net.minecraft.structure.rule.BlockMatchRuleTest;
import net.minecraft.structure.rule.RandomBlockMatchRuleTest;
import net.minecraft.util.BlockMirror;
import net.minecraft.util.BlockRotation;
import net.minecraft.util.Identifier;
import net.minecraft.util.StringIdentifiable;
import net.minecraft.util.math.BlockBox;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.Heightmap;
import net.minecraft.world.ServerWorldAccess;
import net.minecraft.world.StructureWorldAccess;
import net.minecraft.world.WorldAccess;
import net.minecraft.world.gen.StructureAccessor;
import net.minecraft.world.gen.chunk.ChunkGenerator;
import java.util.List;

public class RuinedPortalStructurePiece extends SimpleStructurePiece {
	private static float GOLD_BLOCK_REPLACEMENT_CHANCE;
	private static float NETHERRACK_MAGMA_CHANCE;
	private static float LAVA_MAGMA_CHANCE;
	private RuinedPortalStructurePiece.VerticalPlacement verticalPlacement;
	private RuinedPortalStructurePiece.Properties properties;
	public RuinedPortalStructurePiece(StructureTemplateManager manager, BlockPos pos, RuinedPortalStructurePiece.VerticalPlacement verticalPlacement, RuinedPortalStructurePiece.Properties properties, Identifier id, StructureTemplate template, BlockRotation rotation, BlockMirror mirror, BlockPos blockPos) { throw new UnsupportedOperationException(); }
	public RuinedPortalStructurePiece(StructureTemplateManager manager, NbtCompound nbt) { throw new UnsupportedOperationException(); }
	protected void writeNbt(StructureContext context, NbtCompound nbt) { throw new UnsupportedOperationException(); }
	private static StructurePlacementData createPlacementData(StructureTemplateManager manager, NbtCompound nbt, Identifier id) { throw new UnsupportedOperationException(); }
	private static StructurePlacementData createPlacementData(BlockMirror mirror, BlockRotation rotation, RuinedPortalStructurePiece.VerticalPlacement verticalPlacement, BlockPos pos, RuinedPortalStructurePiece.Properties properties) { throw new UnsupportedOperationException(); }
	private static StructureProcessorRule createLavaReplacementRule(RuinedPortalStructurePiece.VerticalPlacement verticalPlacement, RuinedPortalStructurePiece.Properties properties) { throw new UnsupportedOperationException(); }
	public void generate(StructureWorldAccess world, StructureAccessor structureAccessor, ChunkGenerator chunkGenerator, Random random, BlockBox chunkBox, ChunkPos chunkPos, BlockPos pivot) { throw new UnsupportedOperationException(); }
	protected void handleMetadata(String metadata, BlockPos pos, ServerWorldAccess world, Random random, BlockBox boundingBox) { throw new UnsupportedOperationException(); }
	private void generateVines(Random random, WorldAccess world, BlockPos pos) { throw new UnsupportedOperationException(); }
	private void generateOvergrownLeaves(Random random, WorldAccess world, BlockPos pos) { throw new UnsupportedOperationException(); }
	private void updateNetherracksInBound(Random random, WorldAccess world) { throw new UnsupportedOperationException(); }
	private void updateNetherracks(Random random, WorldAccess world, BlockPos pos) { throw new UnsupportedOperationException(); }
	private void placeNetherrackBase(Random random, WorldAccess world) { throw new UnsupportedOperationException(); }
	private boolean canFillNetherrack(WorldAccess world, BlockPos pos) { throw new UnsupportedOperationException(); }
	private void placeNetherrackBottom(Random random, WorldAccess world, BlockPos pos) { throw new UnsupportedOperationException(); }
	private static int getBaseHeight(WorldAccess world, int x, int y, RuinedPortalStructurePiece.VerticalPlacement verticalPlacement) { throw new UnsupportedOperationException(); }
	public static Heightmap.Type getHeightmapType(RuinedPortalStructurePiece.VerticalPlacement verticalPlacement) { throw new UnsupportedOperationException(); }
	private static StructureProcessorRule createReplacementRule(Block old, float chance, Block updated) { throw new UnsupportedOperationException(); }
	private static StructureProcessorRule createReplacementRule(Block old, Block updated) { throw new UnsupportedOperationException(); }
	public static class Properties {
		public static Codec<RuinedPortalStructurePiece.Properties> CODEC;
		public boolean cold;
		public float mossiness;
		public boolean airPocket;
		public boolean overgrown;
		public boolean vines;
		public boolean replaceWithBlackstone;
		public Properties() { throw new UnsupportedOperationException(); }
		public Properties(boolean cold, float mossiness, boolean airPocket, boolean overgrown, boolean vines, boolean replaceWithBlackstone) { throw new UnsupportedOperationException(); }
	}
	public static enum VerticalPlacement implements StringIdentifiable {
		ON_LAND_SURFACE, PARTLY_BURIED, ON_OCEAN_FLOOR, IN_MOUNTAIN, UNDERGROUND, IN_NETHER;
		VerticalPlacement() {}
		public static Codec<RuinedPortalStructurePiece.VerticalPlacement> CODEC;
		private String id;
		VerticalPlacement(String id) { throw new UnsupportedOperationException(); }
		public String getId() { throw new UnsupportedOperationException(); }
		public String asString() { throw new UnsupportedOperationException(); }
	}
	public RuinedPortalStructurePiece() {}
}
