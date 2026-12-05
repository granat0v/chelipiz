package net.minecraft.world.gen.stateprovider;

import com.mojang.serialization.Codec;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.registry.Registries;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.random.Random;

public abstract class BlockStateProvider {
	public static Codec<BlockStateProvider> TYPE_CODEC;
	public static SimpleBlockStateProvider of(BlockState state) { throw new UnsupportedOperationException(); }
	public static SimpleBlockStateProvider of(Block block) { throw new UnsupportedOperationException(); }
	protected abstract BlockStateProviderType<?> getType();
	public abstract BlockState get(Random random, BlockPos pos);
}
