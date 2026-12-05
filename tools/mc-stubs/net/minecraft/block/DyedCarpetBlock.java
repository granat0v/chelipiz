package net.minecraft.block;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.util.DyeColor;

public class DyedCarpetBlock extends CarpetBlock {
	public static MapCodec<DyedCarpetBlock> CODEC;
	private DyeColor dyeColor;
	public MapCodec<DyedCarpetBlock> getCodec() { throw new UnsupportedOperationException(); }
	public DyedCarpetBlock(DyeColor dyeColor, AbstractBlock.Settings settings) { throw new UnsupportedOperationException(); }
	public DyeColor getDyeColor() { throw new UnsupportedOperationException(); }
	public DyedCarpetBlock() {}
}
