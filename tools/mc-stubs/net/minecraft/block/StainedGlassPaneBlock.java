package net.minecraft.block;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.util.DyeColor;

public class StainedGlassPaneBlock extends PaneBlock implements Stainable {
	public static MapCodec<StainedGlassPaneBlock> CODEC;
	private DyeColor color;
	public MapCodec<StainedGlassPaneBlock> getCodec() { throw new UnsupportedOperationException(); }
	public StainedGlassPaneBlock(DyeColor color, AbstractBlock.Settings settings) { throw new UnsupportedOperationException(); }
	public DyeColor getColor() { throw new UnsupportedOperationException(); }
	public StainedGlassPaneBlock() {}
}
