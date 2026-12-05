package net.minecraft.block;

import com.mojang.serialization.MapCodec;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.WorldView;
import net.minecraft.world.tick.ScheduledTickView;

public class SoulFireBlock extends AbstractFireBlock {
	public static MapCodec<SoulFireBlock> CODEC;
	public MapCodec<SoulFireBlock> getCodec() { throw new UnsupportedOperationException(); }
	public SoulFireBlock(AbstractBlock.Settings settings) { throw new UnsupportedOperationException(); }
	protected BlockState getStateForNeighborUpdate(BlockState state, WorldView world, ScheduledTickView tickView, BlockPos pos, Direction direction, BlockPos neighborPos, BlockState neighborState, Random random) { throw new UnsupportedOperationException(); }
	protected boolean canPlaceAt(BlockState state, WorldView world, BlockPos pos) { throw new UnsupportedOperationException(); }
	public static boolean isSoulBase(BlockState state) { throw new UnsupportedOperationException(); }
	protected boolean isFlammable(BlockState state) { throw new UnsupportedOperationException(); }
	public SoulFireBlock() {}
}
