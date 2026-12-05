package net.minecraft.structure.rule;

import com.mojang.serialization.MapCodec;
import net.minecraft.block.BlockState;
import net.minecraft.util.math.random.Random;

public class BlockStateMatchRuleTest extends RuleTest {
	public static MapCodec<BlockStateMatchRuleTest> CODEC;
	private BlockState blockState;
	public BlockStateMatchRuleTest(BlockState blockState) { throw new UnsupportedOperationException(); }
	public boolean test(BlockState state, Random random) { throw new UnsupportedOperationException(); }
	protected RuleTestType<?> getType() { throw new UnsupportedOperationException(); }
	public BlockStateMatchRuleTest() {}
}
