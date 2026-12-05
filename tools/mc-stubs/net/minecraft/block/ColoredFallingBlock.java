package net.minecraft.block;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.util.ColorCode;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.BlockView;

public class ColoredFallingBlock extends FallingBlock {
	public static MapCodec<ColoredFallingBlock> CODEC;
	protected ColorCode color;
	public MapCodec<? extends ColoredFallingBlock> getCodec() { throw new UnsupportedOperationException(); }
	public ColoredFallingBlock(ColorCode color, AbstractBlock.Settings settings) { throw new UnsupportedOperationException(); }
	public int getColor(BlockState state, BlockView world, BlockPos pos) { throw new UnsupportedOperationException(); }
	public ColoredFallingBlock() {}
}
