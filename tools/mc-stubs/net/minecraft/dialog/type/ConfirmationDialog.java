package net.minecraft.dialog.type;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.dialog.DialogActionButtonData;
import net.minecraft.dialog.DialogCommonData;
import net.minecraft.dialog.action.DialogAction;
import java.util.List;
import java.util.Optional;

public record ConfirmationDialog(DialogCommonData common, DialogActionButtonData yesButton, DialogActionButtonData noButton) implements SimpleDialog {
	public static MapCodec<ConfirmationDialog> CODEC;
	public MapCodec<ConfirmationDialog> getCodec() { throw new UnsupportedOperationException(); }
	public Optional<DialogAction> getCancelAction() { throw new UnsupportedOperationException(); }
	public List<DialogActionButtonData> getButtons() { throw new UnsupportedOperationException(); }
}
