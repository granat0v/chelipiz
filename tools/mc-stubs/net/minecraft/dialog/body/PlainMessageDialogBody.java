package net.minecraft.dialog.body;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.dialog.type.Dialog;
import net.minecraft.text.Text;
import net.minecraft.text.TextCodecs;

public record PlainMessageDialogBody(Text contents, int width) implements DialogBody {
	public static int DEFAULT_WIDTH;
	public static MapCodec<PlainMessageDialogBody> CODEC;
	public static Codec<PlainMessageDialogBody> ALTERNATIVE_CODEC;
	public MapCodec<PlainMessageDialogBody> getTypeCodec() { throw new UnsupportedOperationException(); }
}
