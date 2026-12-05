package net.minecraft.world.attribute;

import com.mojang.serialization.Codec;
import net.minecraft.util.math.Interpolator;

public enum BooleanModifier implements EnvironmentAttributeModifier<Boolean, Boolean> {
	AND, NAND, OR, NOR, XOR, XNOR;
	public Boolean apply(Boolean current, Boolean argument) { throw new UnsupportedOperationException(); }
	public Codec<Boolean> argumentCodec(EnvironmentAttribute<Boolean> attribute) { throw new UnsupportedOperationException(); }
	public Interpolator<Boolean> argumentKeyframeLerp(EnvironmentAttribute<Boolean> attribute) { throw new UnsupportedOperationException(); }
}
