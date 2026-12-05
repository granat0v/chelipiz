package net.minecraft.dialog.input;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.text.Text;
import net.minecraft.text.TextCodecs;

public record BooleanInputControl(Text label, boolean initial, String onTrue, String onFalse) implements InputControl {
	public static MapCodec<BooleanInputControl> CODEC;
	public MapCodec<BooleanInputControl> getCodec() { throw new UnsupportedOperationException(); }
}
