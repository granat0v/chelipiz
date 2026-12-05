package net.minecraft.world.gen.heightprovider;

import com.mojang.serialization.MapCodec;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.gen.HeightContext;
import net.minecraft.world.gen.YOffset;

public class ConstantHeightProvider extends HeightProvider {
	public static ConstantHeightProvider ZERO;
	public static MapCodec<ConstantHeightProvider> CONSTANT_CODEC;
	private YOffset offset;
	public static ConstantHeightProvider create(YOffset offset) { throw new UnsupportedOperationException(); }
	public ConstantHeightProvider(YOffset offset) { throw new UnsupportedOperationException(); }
	public YOffset getOffset() { throw new UnsupportedOperationException(); }
	public int get(Random random, HeightContext context) { throw new UnsupportedOperationException(); }
	public HeightProviderType<?> getType() { throw new UnsupportedOperationException(); }
	public String toString() { throw new UnsupportedOperationException(); }
	public ConstantHeightProvider() {}
}
