package net.minecraft.structure;

import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.loot.LootTables;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.util.math.BlockBox;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.Heightmap;
import net.minecraft.world.StructureWorldAccess;
import net.minecraft.world.gen.StructureAccessor;
import net.minecraft.world.gen.chunk.ChunkGenerator;

public class BuriedTreasureGenerator {
	public static class Piece extends StructurePiece {
		private static int BLOCK_UPDATE_FLAGS;
		public Piece(BlockPos pos) { throw new UnsupportedOperationException(); }
		public Piece(NbtCompound nbt) { throw new UnsupportedOperationException(); }
		protected void writeNbt(StructureContext context, NbtCompound nbt) { throw new UnsupportedOperationException(); }
		public void generate(StructureWorldAccess world, StructureAccessor structureAccessor, ChunkGenerator chunkGenerator, Random random, BlockBox chunkBox, ChunkPos chunkPos, BlockPos pivot) { throw new UnsupportedOperationException(); }
		private static boolean isSuitableBase(BlockState state) { throw new UnsupportedOperationException(); }
		private static boolean isLiquid(BlockState state) { throw new UnsupportedOperationException(); }
		public Piece() {}
	}
}
