package net.minecraft.structure.rule;

import com.mojang.serialization.Codec;
import net.minecraft.block.BlockState;
import net.minecraft.registry.Registries;
import net.minecraft.util.math.random.Random;

public abstract class RuleTest {
	public static Codec<RuleTest> TYPE_CODEC;
	public abstract boolean test(BlockState state, Random random);
	protected abstract RuleTestType<?> getType();
}
