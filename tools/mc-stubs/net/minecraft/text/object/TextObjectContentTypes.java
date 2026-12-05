package net.minecraft.text.object;

import com.mojang.serialization.MapCodec;
import net.minecraft.text.TextCodecs;
import net.minecraft.util.dynamic.Codecs;

public class TextObjectContentTypes {
	private static Codecs.IdMapper<String, MapCodec<? extends TextObjectContents>> ID_MAPPER;
	public static MapCodec<TextObjectContents> CODEC;
}
