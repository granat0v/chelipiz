package net.minecraft.structure;

import net.minecraft.block.Blocks;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.structure.processor.BlockIgnoreStructureProcessor;
import net.minecraft.util.BlockMirror;
import net.minecraft.util.BlockRotation;
import net.minecraft.util.Identifier;
import net.minecraft.util.Util;
import net.minecraft.util.math.BlockBox;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.ServerWorldAccess;
import net.minecraft.world.StructureWorldAccess;
import net.minecraft.world.gen.StructureAccessor;
import net.minecraft.world.gen.chunk.ChunkGenerator;

public class NetherFossilGenerator {
	private static Identifier[] FOSSILS;
	public static void addPieces(StructureTemplateManager manager, StructurePiecesHolder holder, Random random, BlockPos pos) { throw new UnsupportedOperationException(); }
	public static class Piece extends SimpleStructurePiece {
		public Piece(StructureTemplateManager manager, Identifier template, BlockPos pos, BlockRotation rotation) { throw new UnsupportedOperationException(); }
		public Piece(StructureTemplateManager manager, NbtCompound nbt) { throw new UnsupportedOperationException(); }
		private static StructurePlacementData createPlacementData(BlockRotation rotation) { throw new UnsupportedOperationException(); }
		protected void writeNbt(StructureContext context, NbtCompound nbt) { throw new UnsupportedOperationException(); }
		protected void handleMetadata(String metadata, BlockPos pos, ServerWorldAccess world, Random random, BlockBox boundingBox) { throw new UnsupportedOperationException(); }
		public void generate(StructureWorldAccess world, StructureAccessor structureAccessor, ChunkGenerator chunkGenerator, Random random, BlockBox chunkBox, ChunkPos chunkPos, BlockPos pivot) { throw new UnsupportedOperationException(); }
		private void generateDriedGhast(StructureWorldAccess world, Random random, BlockBox box, BlockBox chunkBox) { throw new UnsupportedOperationException(); }
		public Piece() {}
	}
}
