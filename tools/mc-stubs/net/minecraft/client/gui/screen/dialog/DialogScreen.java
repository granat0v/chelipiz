package net.minecraft.client.gui.screen.dialog;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.ButtonTextures;
import net.minecraft.client.gui.screen.ConfirmScreen;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.tooltip.Tooltip;
import net.minecraft.client.gui.widget.*;
import net.minecraft.dialog.AfterAction;
import net.minecraft.dialog.body.DialogBody;
import net.minecraft.dialog.type.Dialog;
import net.minecraft.dialog.type.DialogInput;
import net.minecraft.screen.ScreenTexts;
import net.minecraft.server.command.CommandManager;
import net.minecraft.text.ClickEvent;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import org.apache.commons.lang3.mutable.MutableObject;
import org.jspecify.annotations.Nullable;
import java.util.List;
import java.util.Optional;
import java.util.function.Supplier;

public abstract class DialogScreen<T> extends Screen {
	public static Text CUSTOM_SCREEN_REJECTED_DISCONNECT_TEXT;
	private static int BUTTON_MARGIN;
	private static ButtonTextures WARNING_BUTTON_TEXTURES;
	private T dialog;
	private ThreePartsLayoutWidget layout;
	private Screen parent;
	private ScrollableLayoutWidget contents;
	private ButtonWidget warningButton;
	private DialogNetworkAccess networkAccess;
	private Supplier<Optional<ClickEvent>> cancelAction;
	public DialogScreen(Screen parent, T dialog, DialogNetworkAccess networkAccess) { throw new UnsupportedOperationException(); }
	protected final void init() { throw new UnsupportedOperationException(); }
	protected void initBody(DirectionalLayoutWidget bodyLayout, DialogControls controls, T dialog, DialogNetworkAccess networkAccess) { throw new UnsupportedOperationException(); }
	protected void initHeaderAndFooter(ThreePartsLayoutWidget layout, DialogControls controls, T dialog, DialogNetworkAccess networkAccess) { throw new UnsupportedOperationException(); }
	protected void refreshWidgetPositions() { throw new UnsupportedOperationException(); }
	protected Widget createHeader() { throw new UnsupportedOperationException(); }
	protected void resetWarningButtonPosition() { throw new UnsupportedOperationException(); }
	private ButtonWidget createWarningButton() { throw new UnsupportedOperationException(); }
	public boolean shouldPause() { throw new UnsupportedOperationException(); }
	public boolean shouldCloseOnEsc() { throw new UnsupportedOperationException(); }
	public void close() { throw new UnsupportedOperationException(); }
	public void runAction(Optional<ClickEvent> clickEvent) { throw new UnsupportedOperationException(); }
	public void runAction(Optional<ClickEvent> clickEvent, AfterAction afterAction) { throw new UnsupportedOperationException(); }
	private void handleClickEvent(ClickEvent clickEvent, Screen afterActionScreen) { throw new UnsupportedOperationException(); }
	public Screen getParentScreen() { throw new UnsupportedOperationException(); }
	protected static Widget createGridWidget(List<? extends Widget> widgets, int columns) { throw new UnsupportedOperationException(); }
	public static class WarningScreen extends ConfirmScreen {
		private MutableObject< Screen> dialogScreen;
		public static Screen create(MinecraftClient client, DialogNetworkAccess networkAccess, Screen dialogScreen) { throw new UnsupportedOperationException(); }
		public WarningScreen(MinecraftClient client, DialogNetworkAccess networkAccess, MutableObject<Screen> dialogScreen) { throw new UnsupportedOperationException(); }
		public Screen getDialogScreen() { throw new UnsupportedOperationException(); }
		public void setDialogScreen(Screen screen) { throw new UnsupportedOperationException(); }
		public WarningScreen() {}
	}
	public DialogScreen() {}
}
