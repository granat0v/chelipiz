package net.minecraft.dialog.type;

import com.mojang.serialization.MapCodec;
import net.minecraft.dialog.DialogActionButtonData;
import net.minecraft.dialog.action.DialogAction;
import java.util.Optional;

public interface ColumnsDialog extends Dialog {
	MapCodec<? extends ColumnsDialog> getCodec();
	int columns();
	Optional<DialogActionButtonData> exitAction();
	default Optional<DialogAction> getCancelAction() { throw new UnsupportedOperationException(); }
}
