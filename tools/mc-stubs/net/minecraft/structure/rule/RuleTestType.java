package net.minecraft.structure.rule;

import com.mojang.serialization.MapCodec;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;

public interface RuleTestType<P> {
	public static final RuleTestType<AlwaysTrueRuleTest> ALWAYS_TRUE = null;
	public static final RuleTestType<BlockMatchRuleTest> BLOCK_MATCH = null;
	public static final RuleTestType<BlockStateMatchRuleTest> BLOCKSTATE_MATCH = null;
	public static final RuleTestType<TagMatchRuleTest> TAG_MATCH = null;
	public static final RuleTestType<RandomBlockMatchRuleTest> RANDOM_BLOCK_MATCH = null;
	public static final RuleTestType<RandomBlockStateMatchRuleTest> RANDOM_BLOCKSTATE_MATCH = null;
	MapCodec<P> codec();
	static <P extends RuleTest>RuleTestType<P> register(String id, MapCodec<P> codec) { throw new UnsupportedOperationException(); }
}
