package net.minecraft.structure.rule;

import com.mojang.serialization.MapCodec;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;

public interface PosRuleTestType<P> {
	public static final PosRuleTestType<AlwaysTruePosRuleTest> ALWAYS_TRUE = null;
	public static final PosRuleTestType<LinearPosRuleTest> LINEAR_POS = null;
	public static final PosRuleTestType<AxisAlignedLinearPosRuleTest> AXIS_ALIGNED_LINEAR_POS = null;
	MapCodec<P> codec();
	static <P extends PosRuleTest>PosRuleTestType<P> register(String id, MapCodec<P> codec) { throw new UnsupportedOperationException(); }
}
