package net.minecraft.structure.rule;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.registry.Registries;
import net.minecraft.util.math.random.Random;

public class RandomBlockMatchRuleTest extends RuleTest {
	public static MapCodec<RandomBlockMatchRuleTest> CODEC;
	private Block block;
	private float probability;
	public RandomBlockMatchRuleTest(Block block, float probability) { throw new UnsupportedOperationException(); }
	public boolean test(BlockState state, Random random) { throw new UnsupportedOperationException(); }
	protected RuleTestType<?> getType() { throw new UnsupportedOperationException(); }
	public RandomBlockMatchRuleTest() {}
}
