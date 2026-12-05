package net.minecraft.world.gen.stateprovider;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.block.BlockState;
import net.minecraft.state.property.IntProperty;
import net.minecraft.state.property.Property;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.intprovider.IntProvider;
import net.minecraft.util.math.random.Random;
import org.jspecify.annotations.Nullable;
import java.util.Collection;
import java.util.Optional;

public class RandomizedIntBlockStateProvider extends BlockStateProvider {
	public static MapCodec<RandomizedIntBlockStateProvider> CODEC;
	private BlockStateProvider source;
	private String propertyName;
	private IntProperty property;
	private IntProvider values;
	public RandomizedIntBlockStateProvider(BlockStateProvider source, IntProperty property, IntProvider values) { throw new UnsupportedOperationException(); }
	public RandomizedIntBlockStateProvider(BlockStateProvider source, String propertyName, IntProvider values) { throw new UnsupportedOperationException(); }
	protected BlockStateProviderType<?> getType() { throw new UnsupportedOperationException(); }
	public BlockState get(Random random, BlockPos pos) { throw new UnsupportedOperationException(); }
	private static IntProperty getIntPropertyByName(BlockState state, String propertyName) { throw new UnsupportedOperationException(); }
	public RandomizedIntBlockStateProvider() {}
}
