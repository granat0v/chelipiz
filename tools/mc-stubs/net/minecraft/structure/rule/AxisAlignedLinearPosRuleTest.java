package net.minecraft.structure.rule;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.random.Random;

public class AxisAlignedLinearPosRuleTest extends PosRuleTest {
	public static MapCodec<AxisAlignedLinearPosRuleTest> CODEC;
	private float minChance;
	private float maxChance;
	private int minDistance;
	private int maxDistance;
	private Direction.Axis axis;
	public AxisAlignedLinearPosRuleTest(float minChance, float maxChance, int minDistance, int maxDistance, Direction.Axis axis) { throw new UnsupportedOperationException(); }
	public boolean test(BlockPos originalPos, BlockPos currentPos, BlockPos pivot, Random random) { throw new UnsupportedOperationException(); }
	protected PosRuleTestType<?> getType() { throw new UnsupportedOperationException(); }
	public AxisAlignedLinearPosRuleTest() {}
}
