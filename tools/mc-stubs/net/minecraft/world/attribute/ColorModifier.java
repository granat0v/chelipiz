package net.minecraft.world.attribute;

import com.mojang.datafixers.util.Either;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.util.dynamic.Codecs;
import net.minecraft.util.math.ColorHelper;
import net.minecraft.util.math.Interpolator;
import net.minecraft.util.math.MathHelper;

public interface ColorModifier<Argument> extends EnvironmentAttributeModifier<Integer, Argument> {
	public static final ColorModifier<Integer> ALPHA_BLEND = null;
	public static final ColorModifier<Integer> ADD = null;
	public static final ColorModifier<Integer> SUBTRACT = null;
	public static final ColorModifier<Integer> MULTIPLY_RGB = null;
	public static final ColorModifier<Integer> MULTIPLY_ARGB = null;
	public static final ColorModifier<BlendToGrayArg> BLEND_TO_GRAY = null;
	record BlendToGrayArg(float brightness, float factor) {
		public static Codec<BlendToGrayArg> CODEC;
	}
	interface Argb extends ColorModifier<Integer> {
		default Codec<Integer> argumentCodec(EnvironmentAttribute<Integer> attribute) { throw new UnsupportedOperationException(); }
		default Interpolator<Integer> argumentKeyframeLerp(EnvironmentAttribute<Integer> attribute) { throw new UnsupportedOperationException(); }
	}
	interface Rgb extends ColorModifier<Integer> {
		default Codec<Integer> argumentCodec(EnvironmentAttribute<Integer> attribute) { throw new UnsupportedOperationException(); }
		default Interpolator<Integer> argumentKeyframeLerp(EnvironmentAttribute<Integer> attribute) { throw new UnsupportedOperationException(); }
	}
}
