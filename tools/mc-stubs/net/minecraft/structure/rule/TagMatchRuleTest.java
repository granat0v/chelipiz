package net.minecraft.structure.rule;

import com.mojang.serialization.MapCodec;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.util.math.random.Random;

public class TagMatchRuleTest extends RuleTest {
	public static MapCodec<TagMatchRuleTest> CODEC;
	private TagKey<Block> tag;
	public TagMatchRuleTest(TagKey<Block> tag) { throw new UnsupportedOperationException(); }
	public boolean test(BlockState state, Random random) { throw new UnsupportedOperationException(); }
	protected RuleTestType<?> getType() { throw new UnsupportedOperationException(); }
	public TagMatchRuleTest() {}
}
