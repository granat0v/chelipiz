package net.minecraft.structure.processor;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.structure.StructurePlacementData;
import net.minecraft.structure.StructureTemplate;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.Heightmap;
import net.minecraft.world.WorldView;
import org.jspecify.annotations.Nullable;

public class GravityStructureProcessor extends StructureProcessor {
	public static MapCodec<GravityStructureProcessor> CODEC;
	private Heightmap.Type heightmap;
	private int offset;
	public GravityStructureProcessor(Heightmap.Type heightmap, int offset) { throw new UnsupportedOperationException(); }
	public StructureTemplate.StructureBlockInfo process(WorldView world, BlockPos pos, BlockPos pivot, StructureTemplate.StructureBlockInfo originalBlockInfo, StructureTemplate.StructureBlockInfo currentBlockInfo, StructurePlacementData data) { throw new UnsupportedOperationException(); }
	private Heightmap.Type resolveHeightmapType(WorldView world) { throw new UnsupportedOperationException(); }
	protected StructureProcessorType<?> getType() { throw new UnsupportedOperationException(); }
	public GravityStructureProcessor() {}
}
