package net.minecraft.structure.rule;

import com.mojang.serialization.MapCodec;
import net.minecraft.block.BlockState;
import net.minecraft.util.math.random.Random;

public class AlwaysTrueRuleTest extends RuleTest {
	public static AlwaysTrueRuleTest INSTANCE;
	public static MapCodec<AlwaysTrueRuleTest> CODEC;
	public AlwaysTrueRuleTest() { throw new UnsupportedOperationException(); }
	public boolean test(BlockState state, Random random) { throw new UnsupportedOperationException(); }
	protected RuleTestType<?> getType() { throw new UnsupportedOperationException(); }
}
