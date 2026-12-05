package net.minecraft.structure.rule;

import com.mojang.serialization.MapCodec;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.registry.Registries;
import net.minecraft.util.math.random.Random;

public class BlockMatchRuleTest extends RuleTest {
	public static MapCodec<BlockMatchRuleTest> CODEC;
	private Block block;
	public BlockMatchRuleTest(Block block) { throw new UnsupportedOperationException(); }
	public boolean test(BlockState state, Random random) { throw new UnsupportedOperationException(); }
	protected RuleTestType<?> getType() { throw new UnsupportedOperationException(); }
	public BlockMatchRuleTest() {}
}
