package net.minecraft.world.gen.chunk;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.registry.Registries;
import net.minecraft.world.dimension.DimensionType;

public class FlatChunkGeneratorLayer {
	public static Codec<FlatChunkGeneratorLayer> CODEC;
	private Block block;
	private int thickness;
	public FlatChunkGeneratorLayer(int thickness, Block block) { throw new UnsupportedOperationException(); }
	public int getThickness() { throw new UnsupportedOperationException(); }
	public BlockState getBlockState() { throw new UnsupportedOperationException(); }
	public FlatChunkGeneratorLayer withMaxThickness(int maxThickness) { throw new UnsupportedOperationException(); }
	public String toString() { throw new UnsupportedOperationException(); }
	public FlatChunkGeneratorLayer() {}
}
