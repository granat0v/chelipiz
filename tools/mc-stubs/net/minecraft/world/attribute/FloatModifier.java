package net.minecraft.world.attribute;

import com.mojang.serialization.Codec;
import net.minecraft.util.math.Interpolator;
import net.minecraft.util.math.MathHelper;

public interface FloatModifier<Argument> extends EnvironmentAttributeModifier<Float, Argument> {
	public static final FloatModifier<BlendArgument> ALPHA_BLEND = null;
	public static final FloatModifier<Float> ADD = null;
	public static final FloatModifier<Float> SUBTRACT = null;
	public static final FloatModifier<Float> MULTIPLY = null;
	public static final FloatModifier<Float> MINIMUM = null;
	public static final FloatModifier<Float> MAXIMUM = null;
	interface Binary extends FloatModifier<Float> {
		default Codec<Float> argumentCodec(EnvironmentAttribute<Float> attribute) { throw new UnsupportedOperationException(); }
		default Interpolator<Float> argumentKeyframeLerp(EnvironmentAttribute<Float> attribute) { throw new UnsupportedOperationException(); }
	}
}
