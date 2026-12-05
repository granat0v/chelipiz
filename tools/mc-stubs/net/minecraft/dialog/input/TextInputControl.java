package net.minecraft.dialog.input;

import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.dialog.type.Dialog;
import net.minecraft.text.Text;
import net.minecraft.text.TextCodecs;
import net.minecraft.util.dynamic.Codecs;
import java.util.Optional;

public record TextInputControl(int width, Text label, boolean labelVisible, String initial, int maxLength, Optional<Multiline> multiline) implements InputControl {
	public static MapCodec<TextInputControl> CODEC;
	public MapCodec<TextInputControl> getCodec() { throw new UnsupportedOperationException(); }
	public record Multiline(Optional<Integer> maxLines, Optional<Integer> height) {
		public static int MAX_HEIGHT;
		public static Codec<Multiline> CODEC;
	}
}
