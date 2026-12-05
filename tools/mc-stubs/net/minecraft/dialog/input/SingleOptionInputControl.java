package net.minecraft.dialog.input;

import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.dialog.type.Dialog;
import net.minecraft.text.Text;
import net.minecraft.text.TextCodecs;
import net.minecraft.util.dynamic.Codecs;
import java.util.List;
import java.util.Optional;

public record SingleOptionInputControl(int width, List<Entry> entries, Text label, boolean labelVisible) implements InputControl {
	public static MapCodec<SingleOptionInputControl> CODEC;
	public MapCodec<SingleOptionInputControl> getCodec() { throw new UnsupportedOperationException(); }
	public Optional<Entry> getInitialEntry() { throw new UnsupportedOperationException(); }
	public record Entry(String id, Optional<Text> display, boolean initial) {
		public static Codec<Entry> BASE_CODEC;
		public static Codec<Entry> CODEC;
		public Text getDisplay() { throw new UnsupportedOperationException(); }
	}
}
