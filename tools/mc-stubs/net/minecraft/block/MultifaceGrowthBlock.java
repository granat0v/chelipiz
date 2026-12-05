package net.minecraft.block;

import com.mojang.serialization.MapCodec;

public abstract class MultifaceGrowthBlock extends MultifaceBlock {
	public MultifaceGrowthBlock(AbstractBlock.Settings settings) { throw new UnsupportedOperationException(); }
	public abstract MapCodec<? extends MultifaceGrowthBlock> getCodec();
	public abstract MultifaceGrower getGrower();
	public MultifaceGrowthBlock() {}
}
