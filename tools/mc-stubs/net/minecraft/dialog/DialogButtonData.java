package net.minecraft.dialog;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.dialog.type.Dialog;
import net.minecraft.text.Text;
import net.minecraft.text.TextCodecs;
import java.util.Optional;

public record DialogButtonData(Text label, Optional<Text> tooltip, int width) {
	public static int DEFAULT_WIDTH;
	public static MapCodec<DialogButtonData> CODEC;
}
