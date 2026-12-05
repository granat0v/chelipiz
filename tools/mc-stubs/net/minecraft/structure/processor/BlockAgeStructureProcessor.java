package net.minecraft.structure.processor;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.StairsBlock;
import net.minecraft.block.enums.BlockHalf;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.structure.StructurePlacementData;
import net.minecraft.structure.StructureTemplate;
import net.minecraft.util.Util;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.WorldView;
import org.jspecify.annotations.Nullable;

public class BlockAgeStructureProcessor extends StructureProcessor {
	public static MapCodec<BlockAgeStructureProcessor> CODEC;
	private static float BLOCK_REPLACE_THRESHOLD;
	private static float OBSIDIAN_REPLACE_THRESHOLD;
	private static BlockState[] AGEABLE_SLABS;
	private float mossiness;
	public BlockAgeStructureProcessor(float mossiness) { throw new UnsupportedOperationException(); }
	public StructureTemplate.StructureBlockInfo process(WorldView world, BlockPos pos, BlockPos pivot, StructureTemplate.StructureBlockInfo originalBlockInfo, StructureTemplate.StructureBlockInfo currentBlockInfo, StructurePlacementData data) { throw new UnsupportedOperationException(); }
	private BlockState computeAgedState(BlockState blockState, Random random) { throw new UnsupportedOperationException(); }
	private BlockState processBlocks(Random random) { throw new UnsupportedOperationException(); }
	private BlockState processStairs(BlockState blockState, Random random) { throw new UnsupportedOperationException(); }
	private BlockState processSlabs(BlockState blockState, Random random) { throw new UnsupportedOperationException(); }
	private BlockState processWalls(BlockState blockState, Random random) { throw new UnsupportedOperationException(); }
	private BlockState processObsidian(Random random) { throw new UnsupportedOperationException(); }
	private static BlockState randomStairProperties(Random random, Block stairs) { throw new UnsupportedOperationException(); }
	private BlockState selectByMossiness(Random random, BlockState[] regularStates, BlockState[] mossyStates) { throw new UnsupportedOperationException(); }
	private static BlockState randomState(Random random, BlockState[] states) { throw new UnsupportedOperationException(); }
	protected StructureProcessorType<?> getType() { throw new UnsupportedOperationException(); }
	public BlockAgeStructureProcessor() {}
}
