package net.minecraft.block;

import com.mojang.serialization.MapCodec;

public class TintedGlassBlock extends TransparentBlock {
	public static MapCodec<TintedGlassBlock> CODEC;
	public MapCodec<TintedGlassBlock> getCodec() { throw new UnsupportedOperationException(); }
	public TintedGlassBlock(AbstractBlock.Settings settings) { throw new UnsupportedOperationException(); }
	protected boolean isTransparent(BlockState state) { throw new UnsupportedOperationException(); }
	protected int getOpacity(BlockState state) { throw new UnsupportedOperationException(); }
	public TintedGlassBlock() {}
}
