package net.minecraft.block;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.util.DyeColor;

public class StainedGlassBlock extends TransparentBlock implements Stainable {
	public static MapCodec<StainedGlassBlock> CODEC;
	private DyeColor color;
	public MapCodec<StainedGlassBlock> getCodec() { throw new UnsupportedOperationException(); }
	public StainedGlassBlock(DyeColor color, AbstractBlock.Settings settings) { throw new UnsupportedOperationException(); }
	public DyeColor getColor() { throw new UnsupportedOperationException(); }
	public StainedGlassBlock() {}
}
