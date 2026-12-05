package net.minecraft.structure.rule.blockentity;

import com.mojang.serialization.Codec;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.registry.Registries;
import net.minecraft.util.math.random.Random;
import org.jspecify.annotations.Nullable;

public interface RuleBlockEntityModifier {
	public static final Codec<RuleBlockEntityModifier> TYPE_CODEC = null;
	NbtCompound modifyBlockEntityNbt(Random random, NbtCompound nbt);
	RuleBlockEntityModifierType<?> getType();
}
