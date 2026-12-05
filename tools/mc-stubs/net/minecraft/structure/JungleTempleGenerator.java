package net.minecraft.structure;

import net.minecraft.block.*;
import net.minecraft.block.enums.BlockFace;
import net.minecraft.block.enums.WireConnection;
import net.minecraft.loot.LootTables;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.util.math.BlockBox;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.StructureWorldAccess;
import net.minecraft.world.gen.StructureAccessor;
import net.minecraft.world.gen.chunk.ChunkGenerator;

public class JungleTempleGenerator extends ShiftableStructurePiece {
	public static int TEMPLE_SIZE;
	public static int DEPTH;
	private boolean placedMainChest;
	private boolean placedHiddenChest;
	private boolean placedTrap1;
	private boolean placedTrap2;
	private static JungleTempleGenerator.CobblestoneRandomizer COBBLESTONE_RANDOMIZER;
	public JungleTempleGenerator(Random random, int x, int z) { throw new UnsupportedOperationException(); }
	public JungleTempleGenerator(NbtCompound nbt) { throw new UnsupportedOperationException(); }
	protected void writeNbt(StructureContext context, NbtCompound nbt) { throw new UnsupportedOperationException(); }
	public void generate(StructureWorldAccess world, StructureAccessor structureAccessor, ChunkGenerator chunkGenerator, Random random, BlockBox chunkBox, ChunkPos chunkPos, BlockPos pivot) { throw new UnsupportedOperationException(); }
	static class CobblestoneRandomizer extends StructurePiece.BlockRandomizer {
		public void setBlock(Random random, int x, int y, int z, boolean placeBlock) { throw new UnsupportedOperationException(); }
	}
	public JungleTempleGenerator() {}
}
