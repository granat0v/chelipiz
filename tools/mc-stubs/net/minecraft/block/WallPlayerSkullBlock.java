package net.minecraft.block;

import com.mojang.serialization.MapCodec;

public class WallPlayerSkullBlock extends WallSkullBlock {
	public static MapCodec<WallPlayerSkullBlock> CODEC;
	public MapCodec<WallPlayerSkullBlock> getCodec() { throw new UnsupportedOperationException(); }
	public WallPlayerSkullBlock(AbstractBlock.Settings settings) { throw new UnsupportedOperationException(); }
	public WallPlayerSkullBlock() {}
}
