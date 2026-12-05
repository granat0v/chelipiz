package net.minecraft.dialog.type;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.dialog.DialogActionButtonData;
import net.minecraft.dialog.DialogButtonData;
import net.minecraft.dialog.DialogCommonData;
import net.minecraft.dialog.action.DialogAction;
import net.minecraft.screen.ScreenTexts;
import java.util.List;
import java.util.Optional;

public record NoticeDialog(DialogCommonData common, DialogActionButtonData action) implements SimpleDialog {
	private static int OK_BUTTON_WIDTH;
	public static DialogActionButtonData OK_BUTTON;
	public static MapCodec<NoticeDialog> CODEC;
	public MapCodec<NoticeDialog> getCodec() { throw new UnsupportedOperationException(); }
	public Optional<DialogAction> getCancelAction() { throw new UnsupportedOperationException(); }
	public List<DialogActionButtonData> getButtons() { throw new UnsupportedOperationException(); }
}
