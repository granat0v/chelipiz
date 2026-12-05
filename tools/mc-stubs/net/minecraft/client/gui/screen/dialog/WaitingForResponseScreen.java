package net.minecraft.client.gui.screen.dialog;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.client.gui.widget.ClickableWidget;
import net.minecraft.client.gui.widget.SimplePositioningWidget;
import net.minecraft.client.gui.widget.ThreePartsLayoutWidget;
import net.minecraft.screen.ScreenTexts;
import net.minecraft.text.Text;
import org.jspecify.annotations.Nullable;

public class WaitingForResponseScreen extends Screen {
	private static Text TITLE;
	private static Text[] BUTTON_TEXTS;
	private static int SECONDS_BEFORE_BACK_BUTTON_APPEARS;
	private static int SECONDS_BEFORE_BACK_BUTTON_ACTIVATES;
	private Screen parent;
	private ThreePartsLayoutWidget layout;
	private ButtonWidget backButton;
	private int inactiveTicks;
	public WaitingForResponseScreen(Screen parent) { throw new UnsupportedOperationException(); }
	protected void init() { throw new UnsupportedOperationException(); }
	protected void refreshWidgetPositions() { throw new UnsupportedOperationException(); }
	public void tick() { throw new UnsupportedOperationException(); }
	public boolean shouldPause() { throw new UnsupportedOperationException(); }
	public boolean shouldCloseOnEsc() { throw new UnsupportedOperationException(); }
	public void close() { throw new UnsupportedOperationException(); }
	public Screen getParentScreen() { throw new UnsupportedOperationException(); }
	public WaitingForResponseScreen() {}
}
