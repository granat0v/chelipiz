package net.minecraft.structure.rule.blockentity;

import com.mojang.serialization.MapCodec;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.util.math.random.Random;
import org.jspecify.annotations.Nullable;

public class PassthroughRuleBlockEntityModifier implements RuleBlockEntityModifier {
	public static PassthroughRuleBlockEntityModifier INSTANCE;
	public static MapCodec<PassthroughRuleBlockEntityModifier> CODEC;
	public NbtCompound modifyBlockEntityNbt(Random random, NbtCompound nbt) { throw new UnsupportedOperationException(); }
	public RuleBlockEntityModifierType<?> getType() { throw new UnsupportedOperationException(); }
}
