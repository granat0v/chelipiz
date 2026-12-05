package net.minecraft.dialog.type;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.dialog.DialogActionButtonData;
import net.minecraft.dialog.DialogCommonData;
import net.minecraft.registry.entry.RegistryEntryList;
import net.minecraft.util.dynamic.Codecs;
import java.util.Optional;

public record DialogListDialog(DialogCommonData common, RegistryEntryList<Dialog> dialogs, Optional<DialogActionButtonData> exitAction, int columns, int buttonWidth) implements ColumnsDialog {
	private static int DEFAULT_COLUMNS;
	private static int DEFAULT_BUTTON_WIDTH;
	public static MapCodec<DialogListDialog> CODEC;
	public MapCodec<DialogListDialog> getCodec() { throw new UnsupportedOperationException(); }
}
