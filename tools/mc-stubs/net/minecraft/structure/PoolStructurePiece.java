package net.minecraft.structure;

import com.google.common.collect.Lists;
import com.mojang.serialization.Dynamic;
import com.mojang.serialization.DynamicOps;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.nbt.NbtElement;
import net.minecraft.nbt.NbtList;
import net.minecraft.nbt.NbtOps;
import net.minecraft.structure.pool.StructurePoolElement;
import net.minecraft.util.BlockRotation;
import net.minecraft.util.math.BlockBox;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.StructureWorldAccess;
import net.minecraft.world.gen.StructureAccessor;
import net.minecraft.world.gen.chunk.ChunkGenerator;
import net.minecraft.world.gen.structure.JigsawStructure;
import java.util.Collections;
import java.util.List;
import java.util.Locale;

public class PoolStructurePiece extends StructurePiece {
	protected StructurePoolElement poolElement;
	protected BlockPos pos;
	private int groundLevelDelta;
	protected BlockRotation rotation;
	private List<JigsawJunction> junctions;
	private StructureTemplateManager structureTemplateManager;
	private StructureLiquidSettings liquidSettings;
	public PoolStructurePiece(StructureTemplateManager structureTemplateManager, StructurePoolElement poolElement, BlockPos pos, int groundLevelDelta, BlockRotation rotation, BlockBox boundingBox, StructureLiquidSettings liquidSettings) { throw new UnsupportedOperationException(); }
	public PoolStructurePiece(StructureContext context, NbtCompound nbt) { throw new UnsupportedOperationException(); }
	protected void writeNbt(StructureContext context, NbtCompound nbt) { throw new UnsupportedOperationException(); }
	public void generate(StructureWorldAccess world, StructureAccessor structureAccessor, ChunkGenerator chunkGenerator, Random random, BlockBox chunkBox, ChunkPos chunkPos, BlockPos pivot) { throw new UnsupportedOperationException(); }
	public void generate(StructureWorldAccess world, StructureAccessor structureAccessor, ChunkGenerator chunkGenerator, Random random, BlockBox boundingBox, BlockPos pivot, boolean keepJigsaws) { throw new UnsupportedOperationException(); }
	public void translate(int x, int y, int z) { throw new UnsupportedOperationException(); }
	public BlockRotation getRotation() { throw new UnsupportedOperationException(); }
	public String toString() { throw new UnsupportedOperationException(); }
	public StructurePoolElement getPoolElement() { throw new UnsupportedOperationException(); }
	public BlockPos getPos() { throw new UnsupportedOperationException(); }
	public int getGroundLevelDelta() { throw new UnsupportedOperationException(); }
	public void addJunction(JigsawJunction junction) { throw new UnsupportedOperationException(); }
	public List<JigsawJunction> getJunctions() { throw new UnsupportedOperationException(); }
	public PoolStructurePiece() {}
}
