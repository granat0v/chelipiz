package net.minecraft.structure.pool;

import com.mojang.datafixers.util.Either;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.registry.Registries;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.structure.StructureLiquidSettings;
import net.minecraft.structure.StructureTemplate;
import net.minecraft.structure.StructureTemplateManager;
import net.minecraft.structure.processor.StructureProcessorList;
import net.minecraft.util.BlockRotation;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.BlockBox;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3i;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.StructureWorldAccess;
import net.minecraft.world.WorldAccess;
import net.minecraft.world.gen.StructureAccessor;
import net.minecraft.world.gen.chunk.ChunkGenerator;
import net.minecraft.world.gen.feature.PlacedFeature;
import org.jspecify.annotations.Nullable;
import java.util.List;
import java.util.Optional;
import java.util.function.Function;
import java.util.stream.Collectors;

public abstract class StructurePoolElement {
	public static Codec<StructurePoolElement> CODEC;
	private static RegistryEntry<StructureProcessorList> EMPTY_PROCESSORS;
	private StructurePool.Projection projection;
	protected static <E extends StructurePoolElement>RecordCodecBuilder<E, StructurePool.Projection> projectionGetter() { throw new UnsupportedOperationException(); }
	public StructurePoolElement(StructurePool.Projection projection) { throw new UnsupportedOperationException(); }
	public abstract Vec3i getStart(StructureTemplateManager structureTemplateManager, BlockRotation rotation);
	public abstract List<StructureTemplate.JigsawBlockInfo> getStructureBlockInfos(StructureTemplateManager structureTemplateManager, BlockPos pos, BlockRotation rotation, Random random);
	public abstract BlockBox getBoundingBox(StructureTemplateManager structureTemplateManager, BlockPos pos, BlockRotation rotation);
	public abstract boolean generate(StructureTemplateManager structureTemplateManager, StructureWorldAccess world, StructureAccessor structureAccessor, ChunkGenerator chunkGenerator, BlockPos pos, BlockPos pivot, BlockRotation rotation, BlockBox box, Random random, StructureLiquidSettings liquidSettings, boolean keepJigsaws);
	public abstract StructurePoolElementType<?> getType();
	public void handleJigsawBlock(WorldAccess world, StructureTemplate.StructureBlockInfo structureBlockInfo, BlockPos pos, BlockRotation rotation, Random random, BlockBox box) { throw new UnsupportedOperationException(); }
	public StructurePoolElement setProjection(StructurePool.Projection projection) { throw new UnsupportedOperationException(); }
	public StructurePool.Projection getProjection() { throw new UnsupportedOperationException(); }
	public int getGroundLevelDelta() { throw new UnsupportedOperationException(); }
	public static Function<StructurePool.Projection, EmptyPoolElement> ofEmpty() { throw new UnsupportedOperationException(); }
	public static Function<StructurePool.Projection, LegacySinglePoolElement> ofLegacySingle(String id) { throw new UnsupportedOperationException(); }
	public static Function<StructurePool.Projection, LegacySinglePoolElement> ofProcessedLegacySingle(String id, RegistryEntry<StructureProcessorList> processorListEntry) { throw new UnsupportedOperationException(); }
	public static Function<StructurePool.Projection, SinglePoolElement> ofSingle(String id) { throw new UnsupportedOperationException(); }
	public static Function<StructurePool.Projection, SinglePoolElement> ofProcessedSingle(String id, RegistryEntry<StructureProcessorList> processorListEntry) { throw new UnsupportedOperationException(); }
	public static Function<StructurePool.Projection, SinglePoolElement> ofSingle(String id, StructureLiquidSettings liquidSettings) { throw new UnsupportedOperationException(); }
	public static Function<StructurePool.Projection, SinglePoolElement> ofProcessedSingle(String id, RegistryEntry<StructureProcessorList> processorListEntry, StructureLiquidSettings liquidSettings) { throw new UnsupportedOperationException(); }
	public static Function<StructurePool.Projection, FeaturePoolElement> ofFeature(RegistryEntry<PlacedFeature> placedFeatureEntry) { throw new UnsupportedOperationException(); }
	public static Function<StructurePool.Projection, ListPoolElement> ofList(List<Function<StructurePool.Projection, ? extends StructurePoolElement>> elementGetters) { throw new UnsupportedOperationException(); }
	public StructurePoolElement() {}
}
