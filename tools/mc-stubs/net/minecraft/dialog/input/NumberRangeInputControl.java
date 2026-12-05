package net.minecraft.dialog.input;

import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.dialog.type.Dialog;
import net.minecraft.text.Text;
import net.minecraft.text.TextCodecs;
import net.minecraft.util.dynamic.Codecs;
import net.minecraft.util.math.MathHelper;
import java.util.Optional;

public record NumberRangeInputControl(int width, Text label, String labelFormat, RangeInfo rangeInfo) implements InputControl {
	public static MapCodec<NumberRangeInputControl> CODEC;
	public MapCodec<NumberRangeInputControl> getCodec() { throw new UnsupportedOperationException(); }
	public Text getFormattedLabel(String value) { throw new UnsupportedOperationException(); }
	public record RangeInfo(float start, float end, Optional<Float> initial, Optional<Float> step) {
		public static MapCodec<RangeInfo> CODEC;
		public float sliderProgressToValue(float sliderProgress) { throw new UnsupportedOperationException(); }
		private boolean isValueOutOfRange(float value) { throw new UnsupportedOperationException(); }
		private float getInitialValue() { throw new UnsupportedOperationException(); }
		public float getInitialSliderProgress() { throw new UnsupportedOperationException(); }
		private float valueToSliderProgress(float value) { throw new UnsupportedOperationException(); }
	}
}
