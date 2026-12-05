package net.minecraft.world.gen.placementmodifier;

import com.mojang.serialization.MapCodec;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.intprovider.ConstantIntProvider;
import net.minecraft.util.math.intprovider.IntProvider;
import net.minecraft.util.math.random.Random;

public class CountPlacementModifier extends AbstractCountPlacementModifier {
	public static MapCodec<CountPlacementModifier> MODIFIER_CODEC;
	private IntProvider count;
	public CountPlacementModifier(IntProvider count) { throw new UnsupportedOperationException(); }
	public static CountPlacementModifier of(IntProvider count) { throw new UnsupportedOperationException(); }
	public static CountPlacementModifier of(int count) { throw new UnsupportedOperationException(); }
	protected int getCount(Random random, BlockPos pos) { throw new UnsupportedOperationException(); }
	public PlacementModifierType<?> getType() { throw new UnsupportedOperationException(); }
	public CountPlacementModifier() {}
}
