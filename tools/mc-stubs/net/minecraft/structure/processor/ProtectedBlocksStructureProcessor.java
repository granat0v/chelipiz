package net.minecraft.structure.processor;

import com.mojang.serialization.MapCodec;
import net.minecraft.block.Block;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.structure.StructurePlacementData;
import net.minecraft.structure.StructureTemplate;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.WorldView;
import net.minecraft.world.gen.feature.Feature;
import org.jspecify.annotations.Nullable;

public class ProtectedBlocksStructureProcessor extends StructureProcessor {
	public static MapCodec<ProtectedBlocksStructureProcessor> CODEC;
	public TagKey<Block> protectedBlocksTag;
	public ProtectedBlocksStructureProcessor(TagKey<Block> protectedBlocksTag) { throw new UnsupportedOperationException(); }
	public StructureTemplate.StructureBlockInfo process(WorldView world, BlockPos pos, BlockPos pivot, StructureTemplate.StructureBlockInfo originalBlockInfo, StructureTemplate.StructureBlockInfo currentBlockInfo, StructurePlacementData data) { throw new UnsupportedOperationException(); }
	protected StructureProcessorType<?> getType() { throw new UnsupportedOperationException(); }
	public ProtectedBlocksStructureProcessor() {}
}
