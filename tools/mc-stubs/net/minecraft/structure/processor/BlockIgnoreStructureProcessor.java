package net.minecraft.structure.processor;

import com.google.common.collect.ImmutableList;
import com.mojang.serialization.MapCodec;
import net.minecraft.block.AbstractBlock;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.structure.StructurePlacementData;
import net.minecraft.structure.StructureTemplate;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.WorldView;
import org.jspecify.annotations.Nullable;
import java.util.List;

public class BlockIgnoreStructureProcessor extends StructureProcessor {
	public static MapCodec<BlockIgnoreStructureProcessor> CODEC;
	public static BlockIgnoreStructureProcessor IGNORE_STRUCTURE_BLOCKS;
	public static BlockIgnoreStructureProcessor IGNORE_AIR;
	public static BlockIgnoreStructureProcessor IGNORE_AIR_AND_STRUCTURE_BLOCKS;
	private ImmutableList<Block> blocks;
	public BlockIgnoreStructureProcessor(List<Block> blocks) { throw new UnsupportedOperationException(); }
	public StructureTemplate.StructureBlockInfo process(WorldView world, BlockPos pos, BlockPos pivot, StructureTemplate.StructureBlockInfo originalBlockInfo, StructureTemplate.StructureBlockInfo currentBlockInfo, StructurePlacementData data) { throw new UnsupportedOperationException(); }
	protected StructureProcessorType<?> getType() { throw new UnsupportedOperationException(); }
	public BlockIgnoreStructureProcessor() {}
}
