package net.minecraft.structure.rule;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.block.BlockState;
import net.minecraft.util.math.random.Random;

public class RandomBlockStateMatchRuleTest extends RuleTest {
	public static MapCodec<RandomBlockStateMatchRuleTest> CODEC;
	private BlockState blockState;
	private float probability;
	public RandomBlockStateMatchRuleTest(BlockState blockState, float probability) { throw new UnsupportedOperationException(); }
	public boolean test(BlockState state, Random random) { throw new UnsupportedOperationException(); }
	protected RuleTestType<?> getType() { throw new UnsupportedOperationException(); }
	public RandomBlockStateMatchRuleTest() {}
}
