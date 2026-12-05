package net.minecraft.block;

import com.mojang.serialization.MapCodec;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.util.shape.VoxelShapes;
import net.minecraft.world.BlockView;
import java.util.Map;

public class WallPiglinHeadBlock extends WallSkullBlock {
	public static MapCodec<WallPiglinHeadBlock> CODEC;
	private static Map<Direction, VoxelShape> SHAPES;
	public MapCodec<WallPiglinHeadBlock> getCodec() { throw new UnsupportedOperationException(); }
	public WallPiglinHeadBlock(AbstractBlock.Settings settings) { throw new UnsupportedOperationException(); }
	protected VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) { throw new UnsupportedOperationException(); }
	public WallPiglinHeadBlock() {}
}
