package net.minecraft.structure.pool;

import com.mojang.serialization.MapCodec;
import net.minecraft.structure.StructureLiquidSettings;
import net.minecraft.structure.StructureTemplate;
import net.minecraft.structure.StructureTemplateManager;
import net.minecraft.util.BlockRotation;
import net.minecraft.util.math.BlockBox;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3i;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.StructureWorldAccess;
import net.minecraft.world.gen.StructureAccessor;
import net.minecraft.world.gen.chunk.ChunkGenerator;
import java.util.Collections;
import java.util.List;

public class EmptyPoolElement extends StructurePoolElement {
	public static MapCodec<EmptyPoolElement> CODEC;
	public static EmptyPoolElement INSTANCE;
	public EmptyPoolElement() { throw new UnsupportedOperationException(); }
	public Vec3i getStart(StructureTemplateManager structureTemplateManager, BlockRotation rotation) { throw new UnsupportedOperationException(); }
	public List<StructureTemplate.JigsawBlockInfo> getStructureBlockInfos(StructureTemplateManager structureTemplateManager, BlockPos pos, BlockRotation rotation, Random random) { throw new UnsupportedOperationException(); }
	public BlockBox getBoundingBox(StructureTemplateManager structureTemplateManager, BlockPos pos, BlockRotation rotation) { throw new UnsupportedOperationException(); }
	public boolean generate(StructureTemplateManager structureTemplateManager, StructureWorldAccess world, StructureAccessor structureAccessor, ChunkGenerator chunkGenerator, BlockPos pos, BlockPos pivot, BlockRotation rotation, BlockBox box, Random random, StructureLiquidSettings liquidSettings, boolean keepJigsaws) { throw new UnsupportedOperationException(); }
	public StructurePoolElementType<?> getType() { throw new UnsupportedOperationException(); }
	public String toString() { throw new UnsupportedOperationException(); }
}
