package net.minecraft.structure.rule.blockentity;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.util.math.random.Random;
import org.jspecify.annotations.Nullable;

public class AppendStaticRuleBlockEntityModifier implements RuleBlockEntityModifier {
	public static MapCodec<AppendStaticRuleBlockEntityModifier> CODEC;
	private NbtCompound nbt;
	public AppendStaticRuleBlockEntityModifier(NbtCompound nbt) { throw new UnsupportedOperationException(); }
	public NbtCompound modifyBlockEntityNbt(Random random, NbtCompound nbt) { throw new UnsupportedOperationException(); }
	public RuleBlockEntityModifierType<?> getType() { throw new UnsupportedOperationException(); }
	public AppendStaticRuleBlockEntityModifier() {}
}
