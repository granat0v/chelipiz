package net.minecraft.structure.rule.blockentity;

import com.mojang.serialization.MapCodec;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.util.math.random.Random;
import org.jspecify.annotations.Nullable;

public class ClearRuleBlockEntityModifier implements RuleBlockEntityModifier {
	private static ClearRuleBlockEntityModifier INSTANCE;
	public static MapCodec<ClearRuleBlockEntityModifier> CODEC;
	public NbtCompound modifyBlockEntityNbt(Random random, NbtCompound nbt) { throw new UnsupportedOperationException(); }
	public RuleBlockEntityModifierType<?> getType() { throw new UnsupportedOperationException(); }
}
