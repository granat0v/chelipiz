package net.minecraft.block;

import com.mojang.serialization.MapCodec;

public class PlayerSkullBlock extends SkullBlock {
	public static MapCodec<PlayerSkullBlock> CODEC;
	public MapCodec<PlayerSkullBlock> getCodec() { throw new UnsupportedOperationException(); }
	public PlayerSkullBlock(AbstractBlock.Settings settings) { throw new UnsupportedOperationException(); }
	public PlayerSkullBlock() {}
}
