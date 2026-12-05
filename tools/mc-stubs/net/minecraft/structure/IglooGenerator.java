package net.minecraft.structure;

import com.google.common.collect.ImmutableMap;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.block.entity.ChestBlockEntity;
import net.minecraft.loot.LootTables;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.structure.processor.BlockIgnoreStructureProcessor;
import net.minecraft.util.BlockMirror;
import net.minecraft.util.BlockRotation;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.BlockBox;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.Heightmap;
import net.minecraft.world.ServerWorldAccess;
import net.minecraft.world.StructureWorldAccess;
import net.minecraft.world.gen.StructureAccessor;
import net.minecraft.world.gen.chunk.ChunkGenerator;
import java.util.Map;

public class IglooGenerator {
	public static int OFFSET_Y;
	static Identifier TOP_TEMPLATE;
	private static Identifier MIDDLE_TEMPLATE;
	private static Identifier BOTTOM_TEMPLATE;
	static Map<Identifier, BlockPos> OFFSETS;
	static Map<Identifier, BlockPos> OFFSETS_FROM_TOP;
	public static void addPieces(StructureTemplateManager manager, BlockPos pos, BlockRotation rotation, StructurePiecesHolder holder, Random random) { throw new UnsupportedOperationException(); }
	public static class Piece extends SimpleStructurePiece {
		public Piece(StructureTemplateManager manager, Identifier identifier, BlockPos pos, BlockRotation rotation, int yOffset) { throw new UnsupportedOperationException(); }
		public Piece(StructureTemplateManager manager, NbtCompound nbt) { throw new UnsupportedOperationException(); }
		private static StructurePlacementData createPlacementData(BlockRotation rotation, Identifier identifier) { throw new UnsupportedOperationException(); }
		private static BlockPos getPosOffset(Identifier identifier, BlockPos pos, int yOffset) { throw new UnsupportedOperationException(); }
		protected void writeNbt(StructureContext context, NbtCompound nbt) { throw new UnsupportedOperationException(); }
		protected void handleMetadata(String metadata, BlockPos pos, ServerWorldAccess world, Random random, BlockBox boundingBox) { throw new UnsupportedOperationException(); }
		public void generate(StructureWorldAccess world, StructureAccessor structureAccessor, ChunkGenerator chunkGenerator, Random random, BlockBox chunkBox, ChunkPos chunkPos, BlockPos pivot) { throw new UnsupportedOperationException(); }
		public Piece() {}
	}
}
