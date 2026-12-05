package net.minecraft.dialog;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.dialog.action.DialogAction;
import java.util.Optional;

public record DialogActionButtonData(DialogButtonData data, Optional<DialogAction> action) {
	public static Codec<DialogActionButtonData> CODEC;
}
