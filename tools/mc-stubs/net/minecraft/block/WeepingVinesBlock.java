package net.minecraft.block;

import com.mojang.serialization.MapCodec;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.random.Random;
import net.minecraft.util.shape.VoxelShape;

public class WeepingVinesBlock extends AbstractPlantStemBlock {
	public static MapCodec<WeepingVinesBlock> CODEC;
	private static VoxelShape SHAPE;
	public MapCodec<WeepingVinesBlock> getCodec() { throw new UnsupportedOperationException(); }
	public WeepingVinesBlock(AbstractBlock.Settings settings) { throw new UnsupportedOperationException(); }
	protected int getGrowthLength(Random random) { throw new UnsupportedOperationException(); }
	protected Block getPlant() { throw new UnsupportedOperationException(); }
	protected boolean chooseStemState(BlockState state) { throw new UnsupportedOperationException(); }
	public WeepingVinesBlock() {}
}
