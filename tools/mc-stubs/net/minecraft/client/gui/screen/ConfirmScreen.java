package net.minecraft.client.gui.screen;

import it.unimi.dsi.fastutil.booleans.BooleanConsumer;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.gui.widget.*;
import net.minecraft.client.input.KeyInput;
import net.minecraft.screen.ScreenTexts;
import net.minecraft.text.Text;
import org.jspecify.annotations.Nullable;

public class ConfirmScreen extends Screen {
	private static int KEY_ESCAPE;
	private Text message;
	protected DirectionalLayoutWidget layout;
	protected Text yesText;
	protected Text noText;
	protected ButtonWidget yesButton;
	protected ButtonWidget noButton;
	private int buttonEnableTimer;
	protected BooleanConsumer callback;
	public ConfirmScreen(BooleanConsumer callback, Text title, Text message) { throw new UnsupportedOperationException(); }
	public ConfirmScreen(BooleanConsumer callback, Text title, Text message, Text yesText, Text noText) { throw new UnsupportedOperationException(); }
	public Text getNarratedTitle() { throw new UnsupportedOperationException(); }
	protected void init() { throw new UnsupportedOperationException(); }
	protected void refreshWidgetPositions() { throw new UnsupportedOperationException(); }
	protected void initExtras() { throw new UnsupportedOperationException(); }
	protected void addButtons(DirectionalLayoutWidget buttonLayout) { throw new UnsupportedOperationException(); }
	public void disableButtons(int ticks) { throw new UnsupportedOperationException(); }
	public void tick() { throw new UnsupportedOperationException(); }
	public boolean shouldCloseOnEsc() { throw new UnsupportedOperationException(); }
	public boolean keyPressed(KeyInput input) { throw new UnsupportedOperationException(); }
	public ConfirmScreen() {}
}
