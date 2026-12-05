package net.minecraft.world.gen.structure;

import com.mojang.serialization.MapCodec;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import net.minecraft.block.Blocks;
import net.minecraft.block.entity.BlockEntityType;
import net.minecraft.loot.LootTables;
import net.minecraft.structure.DesertTempleGenerator;
import net.minecraft.structure.StructurePiece;
import net.minecraft.structure.StructurePiecesList;
import net.minecraft.util.Util;
import net.minecraft.util.collection.SortedArraySet;
import net.minecraft.util.math.BlockBox;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.math.Vec3i;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.StructureWorldAccess;
import net.minecraft.world.gen.StructureAccessor;
import net.minecraft.world.gen.chunk.ChunkGenerator;
import java.util.Set;

public class DesertPyramidStructure extends BasicTempleStructure {
	public static MapCodec<DesertPyramidStructure> CODEC;
	public DesertPyramidStructure(Structure.Config config) { throw new UnsupportedOperationException(); }
	public void postPlace(StructureWorldAccess world, StructureAccessor structureAccessor, ChunkGenerator chunkGenerator, Random random, BlockBox box, ChunkPos chunkPos, StructurePiecesList pieces) { throw new UnsupportedOperationException(); }
	private static void placeSuspiciousSand(BlockBox box, StructureWorldAccess world, BlockPos pos) { throw new UnsupportedOperationException(); }
	public StructureType<?> getType() { throw new UnsupportedOperationException(); }
	public DesertPyramidStructure() {}
}
