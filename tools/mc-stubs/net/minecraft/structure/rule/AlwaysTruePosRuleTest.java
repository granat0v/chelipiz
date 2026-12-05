package net.minecraft.structure.rule;

import com.mojang.serialization.MapCodec;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.random.Random;

public class AlwaysTruePosRuleTest extends PosRuleTest {
	public static AlwaysTruePosRuleTest INSTANCE;
	public static MapCodec<AlwaysTruePosRuleTest> CODEC;
	public AlwaysTruePosRuleTest() { throw new UnsupportedOperationException(); }
	public boolean test(BlockPos originalPos, BlockPos currentPos, BlockPos pivot, Random random) { throw new UnsupportedOperationException(); }
	protected PosRuleTestType<?> getType() { throw new UnsupportedOperationException(); }
}
