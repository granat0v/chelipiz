package net.minecraft.client.gui.screen.dialog;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.gui.tooltip.Tooltip;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.client.gui.widget.Widget;
import net.minecraft.dialog.DialogActionButtonData;
import net.minecraft.dialog.DialogButtonData;
import net.minecraft.dialog.action.DialogAction;
import net.minecraft.dialog.type.DialogInput;
import net.minecraft.text.ClickEvent;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.function.Consumer;
import java.util.function.Supplier;

public class DialogControls {
	public static Supplier<Optional<ClickEvent>> EMPTY_ACTION_CLICK_EVENT;
	private DialogScreen<?> screen;
	private Map<String, DialogAction.ValueGetter> valueGetters;
	public DialogControls(DialogScreen<?> screen) { throw new UnsupportedOperationException(); }
	public void addInput(DialogInput input, Consumer<Widget> widgetConsumer) { throw new UnsupportedOperationException(); }
	private static ButtonWidget.Builder createButton(DialogButtonData data, ButtonWidget.PressAction pressAction) { throw new UnsupportedOperationException(); }
	public Supplier<Optional<ClickEvent>> createClickEvent(Optional<DialogAction> action) { throw new UnsupportedOperationException(); }
	public ButtonWidget.Builder createButton(DialogActionButtonData actionButtonData) { throw new UnsupportedOperationException(); }
	public DialogControls() {}
}
