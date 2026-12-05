package net.minecraft.world.gen.stateprovider;

import com.mojang.serialization.DataResult;
import com.mojang.serialization.MapCodec;
import net.minecraft.block.BlockState;
import net.minecraft.util.collection.Pool;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.random.Random;

public class WeightedBlockStateProvider extends BlockStateProvider {
	public static MapCodec<WeightedBlockStateProvider> CODEC;
	private Pool<BlockState> states;
	private static DataResult<WeightedBlockStateProvider> wrap(Pool<BlockState> states) { throw new UnsupportedOperationException(); }
	public WeightedBlockStateProvider(Pool<BlockState> states) { throw new UnsupportedOperationException(); }
	public WeightedBlockStateProvider(Pool.Builder<BlockState> states) { throw new UnsupportedOperationException(); }
	protected BlockStateProviderType<?> getType() { throw new UnsupportedOperationException(); }
	public BlockState get(Random random, BlockPos pos) { throw new UnsupportedOperationException(); }
	public WeightedBlockStateProvider() {}
}
