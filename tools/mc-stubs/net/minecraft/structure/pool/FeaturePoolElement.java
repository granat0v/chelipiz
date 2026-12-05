package net.minecraft.structure.pool;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.block.Blocks;
import net.minecraft.block.JigsawBlock;
import net.minecraft.block.entity.JigsawBlockEntity;
import net.minecraft.block.enums.Orientation;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.structure.StructureLiquidSettings;
import net.minecraft.structure.StructureTemplate;
import net.minecraft.structure.StructureTemplateManager;
import net.minecraft.util.BlockRotation;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.BlockBox;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3i;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.StructureWorldAccess;
import net.minecraft.world.gen.StructureAccessor;
import net.minecraft.world.gen.chunk.ChunkGenerator;
import net.minecraft.world.gen.feature.PlacedFeature;
import java.util.List;

public class FeaturePoolElement extends StructurePoolElement {
	private static Identifier DEFAULT_JIGSAW_NAME;
	public static MapCodec<FeaturePoolElement> CODEC;
	private RegistryEntry<PlacedFeature> feature;
	private NbtCompound jigsawNbt;
	public FeaturePoolElement(RegistryEntry<PlacedFeature> feature, StructurePool.Projection projection) { throw new UnsupportedOperationException(); }
	private NbtCompound createDefaultJigsawNbt() { throw new UnsupportedOperationException(); }
	public Vec3i getStart(StructureTemplateManager structureTemplateManager, BlockRotation rotation) { throw new UnsupportedOperationException(); }
	public List<StructureTemplate.JigsawBlockInfo> getStructureBlockInfos(StructureTemplateManager structureTemplateManager, BlockPos pos, BlockRotation rotation, Random random) { throw new UnsupportedOperationException(); }
	public BlockBox getBoundingBox(StructureTemplateManager structureTemplateManager, BlockPos pos, BlockRotation rotation) { throw new UnsupportedOperationException(); }
	public boolean generate(StructureTemplateManager structureTemplateManager, StructureWorldAccess world, StructureAccessor structureAccessor, ChunkGenerator chunkGenerator, BlockPos pos, BlockPos pivot, BlockRotation rotation, BlockBox box, Random random, StructureLiquidSettings liquidSettings, boolean keepJigsaws) { throw new UnsupportedOperationException(); }
	public StructurePoolElementType<?> getType() { throw new UnsupportedOperationException(); }
	public String toString() { throw new UnsupportedOperationException(); }
	public FeaturePoolElement() {}
}
