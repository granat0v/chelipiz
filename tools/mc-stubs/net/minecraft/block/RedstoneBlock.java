package net.minecraft.block;

import com.mojang.serialization.MapCodec;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.world.BlockView;

public class RedstoneBlock extends Block {
	public static MapCodec<RedstoneBlock> CODEC;
	public MapCodec<RedstoneBlock> getCodec() { throw new UnsupportedOperationException(); }
	public RedstoneBlock(AbstractBlock.Settings settings) { throw new UnsupportedOperationException(); }
	protected boolean emitsRedstonePower(BlockState state) { throw new UnsupportedOperationException(); }
	protected int getWeakRedstonePower(BlockState state, BlockView world, BlockPos pos, Direction direction) { throw new UnsupportedOperationException(); }
	public RedstoneBlock() {}
}
