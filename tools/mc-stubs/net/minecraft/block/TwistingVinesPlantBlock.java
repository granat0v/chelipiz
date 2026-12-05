package net.minecraft.block;

import com.mojang.serialization.MapCodec;
import net.minecraft.util.math.Direction;
import net.minecraft.util.shape.VoxelShape;

public class TwistingVinesPlantBlock extends AbstractPlantBlock {
	public static MapCodec<TwistingVinesPlantBlock> CODEC;
	private static VoxelShape SHAPE;
	public MapCodec<TwistingVinesPlantBlock> getCodec() { throw new UnsupportedOperationException(); }
	public TwistingVinesPlantBlock(AbstractBlock.Settings settings) { throw new UnsupportedOperationException(); }
	protected AbstractPlantStemBlock getStem() { throw new UnsupportedOperationException(); }
	public TwistingVinesPlantBlock() {}
}
