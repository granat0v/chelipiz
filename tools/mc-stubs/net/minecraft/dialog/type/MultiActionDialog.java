package net.minecraft.dialog.type;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.dialog.DialogActionButtonData;
import net.minecraft.dialog.DialogCommonData;
import net.minecraft.util.dynamic.Codecs;
import java.util.List;
import java.util.Optional;

public record MultiActionDialog(DialogCommonData common, List<DialogActionButtonData> actions, Optional<DialogActionButtonData> exitAction, int columns) implements ColumnsDialog {
	private static int DEFAULT_COLUMNS;
	public static MapCodec<MultiActionDialog> CODEC;
	public MapCodec<MultiActionDialog> getCodec() { throw new UnsupportedOperationException(); }
}
