package net.minecraft.dialog.type;

import com.mojang.serialization.MapCodec;
import net.minecraft.dialog.DialogActionButtonData;
import java.util.List;

public interface SimpleDialog extends Dialog {
	MapCodec<? extends SimpleDialog> getCodec();
	List<DialogActionButtonData> getButtons();
}
