package net.minecraft.dialog.type;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.dialog.action.ParsedTemplate;
import net.minecraft.dialog.input.InputControl;

public record DialogInput(String key, InputControl control) {
	public static Codec<DialogInput> CODEC;
}
