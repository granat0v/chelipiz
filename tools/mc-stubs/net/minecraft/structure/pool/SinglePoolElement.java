package net.minecraft.structure.pool;

import com.google.common.annotations.VisibleForTesting;
import com.google.common.collect.Lists;
import com.mojang.datafixers.util.Either;
import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.DynamicOps;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.block.Blocks;
import net.minecraft.block.enums.StructureBlockMode;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.structure.StructureLiquidSettings;
import net.minecraft.structure.StructurePlacementData;
import net.minecraft.structure.StructureTemplate;
import net.minecraft.structure.StructureTemplateManager;
import net.minecraft.structure.processor.BlockIgnoreStructureProcessor;
import net.minecraft.structure.processor.JigsawReplacementStructureProcessor;
import net.minecraft.structure.processor.StructureProcessorList;
import net.minecraft.structure.processor.StructureProcessorType;
import net.minecraft.util.BlockRotation;
import net.minecraft.util.Identifier;
import net.minecraft.util.Util;
import net.minecraft.util.math.BlockBox;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3i;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.StructureWorldAccess;
import net.minecraft.world.gen.StructureAccessor;
import net.minecraft.world.gen.chunk.ChunkGenerator;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.function.Function;

public class SinglePoolElement extends StructurePoolElement {
	private static Comparator<StructureTemplate.JigsawBlockInfo> JIGSAW_BLOCK_INFO_COMPARATOR;
	private static Codec<Either<Identifier, StructureTemplate>> LOCATION_CODEC;
	public static MapCodec<SinglePoolElement> CODEC;
	protected Either<Identifier, StructureTemplate> location;
	protected RegistryEntry<StructureProcessorList> processors;
	protected Optional<StructureLiquidSettings> overrideLiquidSettings;
	private static <T>DataResult<T> encodeLocation(Either<Identifier, StructureTemplate> location, DynamicOps<T> ops, T prefix) { throw new UnsupportedOperationException(); }
	protected static <E extends SinglePoolElement>RecordCodecBuilder<E, RegistryEntry<StructureProcessorList>> processorsGetter() { throw new UnsupportedOperationException(); }
	protected static <E extends SinglePoolElement>RecordCodecBuilder<E, Optional<StructureLiquidSettings>> overrideLiquidSettingsGetter() { throw new UnsupportedOperationException(); }
	protected static <E extends SinglePoolElement>RecordCodecBuilder<E, Either<Identifier, StructureTemplate>> locationGetter() { throw new UnsupportedOperationException(); }
	public SinglePoolElement(Either<Identifier, StructureTemplate> location, RegistryEntry<StructureProcessorList> processors, StructurePool.Projection projection, Optional<StructureLiquidSettings> overrideLiquidSettings) { throw new UnsupportedOperationException(); }
	public Vec3i getStart(StructureTemplateManager structureTemplateManager, BlockRotation rotation) { throw new UnsupportedOperationException(); }
	private StructureTemplate getStructure(StructureTemplateManager structureTemplateManager) { throw new UnsupportedOperationException(); }
	public List<StructureTemplate.StructureBlockInfo> getDataStructureBlocks(StructureTemplateManager structureTemplateManager, BlockPos pos, BlockRotation rotation, boolean mirroredAndRotated) { throw new UnsupportedOperationException(); }
	public List<StructureTemplate.JigsawBlockInfo> getStructureBlockInfos(StructureTemplateManager structureTemplateManager, BlockPos pos, BlockRotation rotation, Random random) { throw new UnsupportedOperationException(); }
	static void sort(List<StructureTemplate.JigsawBlockInfo> blocks) { throw new UnsupportedOperationException(); }
	public BlockBox getBoundingBox(StructureTemplateManager structureTemplateManager, BlockPos pos, BlockRotation rotation) { throw new UnsupportedOperationException(); }
	public boolean generate(StructureTemplateManager structureTemplateManager, StructureWorldAccess world, StructureAccessor structureAccessor, ChunkGenerator chunkGenerator, BlockPos pos, BlockPos pivot, BlockRotation rotation, BlockBox box, Random random, StructureLiquidSettings liquidSettings, boolean keepJigsaws) { throw new UnsupportedOperationException(); }
	protected StructurePlacementData createPlacementData(BlockRotation rotation, BlockBox box, StructureLiquidSettings liquidSettings, boolean keepJigsaws) { throw new UnsupportedOperationException(); }
	public StructurePoolElementType<?> getType() { throw new UnsupportedOperationException(); }
	public String toString() { throw new UnsupportedOperationException(); }
	public Identifier getIdOrThrow() { throw new UnsupportedOperationException(); }
	public SinglePoolElement() {}
}
