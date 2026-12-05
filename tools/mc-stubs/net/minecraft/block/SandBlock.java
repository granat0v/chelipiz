package net.minecraft.block;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.sound.AmbientDesertBlockSounds;
import net.minecraft.util.ColorCode;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.World;

public class SandBlock extends ColoredFallingBlock {
	public static MapCodec<SandBlock> CODEC;
	public MapCodec<SandBlock> getCodec() { throw new UnsupportedOperationException(); }
	public SandBlock(ColorCode colorCode, AbstractBlock.Settings settings) { throw new UnsupportedOperationException(); }
	public void randomDisplayTick(BlockState state, World world, BlockPos pos, Random random) { throw new UnsupportedOperationException(); }
	public SandBlock() {}
}
