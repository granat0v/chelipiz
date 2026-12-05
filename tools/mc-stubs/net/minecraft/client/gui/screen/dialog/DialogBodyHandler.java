package net.minecraft.client.gui.screen.dialog;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.gui.widget.Widget;
import net.minecraft.dialog.body.DialogBody;

public interface DialogBodyHandler<T> {
	Widget createWidget(DialogScreen<?> dialogScreen, T body);
}
