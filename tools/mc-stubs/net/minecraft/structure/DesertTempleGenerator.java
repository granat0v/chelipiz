package net.minecraft.structure;

import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.StairsBlock;
import net.minecraft.loot.LootTables;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.util.BlockRotation;
import net.minecraft.util.math.BlockBox;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.StructureWorldAccess;
import net.minecraft.world.gen.StructureAccessor;
import net.minecraft.world.gen.chunk.ChunkGenerator;
import java.util.ArrayList;
import java.util.List;

public class DesertTempleGenerator extends ShiftableStructurePiece {
	public static int WIDTH;
	public static int DEPTH;
	private boolean[] hasPlacedChest;
	private List<BlockPos> potentialSuspiciousSandPositions;
	private BlockPos basementMarkerPos;
	public DesertTempleGenerator(Random random, int x, int z) { throw new UnsupportedOperationException(); }
	public DesertTempleGenerator(NbtCompound nbt) { throw new UnsupportedOperationException(); }
	protected void writeNbt(StructureContext context, NbtCompound nbt) { throw new UnsupportedOperationException(); }
	public void generate(StructureWorldAccess world, StructureAccessor structureAccessor, ChunkGenerator chunkGenerator, Random random, BlockBox chunkBox, ChunkPos chunkPos, BlockPos pivot) { throw new UnsupportedOperationException(); }
	private void generateBasement(StructureWorldAccess world, BlockBox chunkBox) { throw new UnsupportedOperationException(); }
	private void generateBasementStairs(BlockPos pos, StructureWorldAccess world, BlockBox chunkBox) { throw new UnsupportedOperationException(); }
	private void generateSuspiciousSandRoom(BlockPos pos, StructureWorldAccess world, BlockBox chunkBox) { throw new UnsupportedOperationException(); }
	private void addPotentialSuspiciousSandPosition(int x, int y, int z) { throw new UnsupportedOperationException(); }
	private void addPotentialSuspiciousSandArea(int startX, int startY, int startZ, int endX, int endY, int endZ) { throw new UnsupportedOperationException(); }
	private void addSandOrSandstone(StructureWorldAccess world, int x, int y, int z, BlockBox chunkBox) { throw new UnsupportedOperationException(); }
	private void generateBasementRoof(StructureWorldAccess world, BlockBox chunkBox, int startX, int y, int startZ, int endX, int endZ) { throw new UnsupportedOperationException(); }
	public List<BlockPos> getPotentialSuspiciousSandPositions() { throw new UnsupportedOperationException(); }
	public BlockPos getBasementMarkerPos() { throw new UnsupportedOperationException(); }
	public DesertTempleGenerator() {}
}
