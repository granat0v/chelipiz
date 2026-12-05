package net.minecraft.block;

import com.mojang.serialization.MapCodec;
import net.minecraft.util.math.Direction;
import net.minecraft.util.shape.VoxelShape;

public class WeepingVinesPlantBlock extends AbstractPlantBlock {
	public static MapCodec<WeepingVinesPlantBlock> CODEC;
	private static VoxelShape SHAPE;
	public MapCodec<WeepingVinesPlantBlock> getCodec() { throw new UnsupportedOperationException(); }
	public WeepingVinesPlantBlock(AbstractBlock.Settings settings) { throw new UnsupportedOperationException(); }
	protected AbstractPlantStemBlock getStem() { throw new UnsupportedOperationException(); }
	public WeepingVinesPlantBlock() {}
}
