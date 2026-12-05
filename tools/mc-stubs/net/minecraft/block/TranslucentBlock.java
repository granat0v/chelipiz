package net.minecraft.block;

import com.mojang.serialization.MapCodec;
import net.minecraft.util.math.Direction;

public class TranslucentBlock extends Block {
	public static MapCodec<TranslucentBlock> CODEC;
	protected MapCodec<? extends TranslucentBlock> getCodec() { throw new UnsupportedOperationException(); }
	public TranslucentBlock(AbstractBlock.Settings settings) { throw new UnsupportedOperationException(); }
	protected boolean isSideInvisible(BlockState state, BlockState stateFrom, Direction direction) { throw new UnsupportedOperationException(); }
	public TranslucentBlock() {}
}
