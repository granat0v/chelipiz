package net.minecraft.client.gui.screen;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.font.Alignment;
import net.minecraft.client.font.DrawnTextConsumer;
import net.minecraft.client.font.MultilineText;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.screen.ScreenTexts;
import net.minecraft.text.Text;
import net.minecraft.util.Util;
import org.jspecify.annotations.Nullable;

public class TaskScreen extends Screen {
	private static int TITLE_TEXT_Y;
	private static int DESCRIPTION_TEXT_Y;
	private static int DESCRIPTION_TEXT_WIDTH;
	private static int BUTTON_WIDTH;
	private static int BUTTON_HEIGHT;
	private static int BUTTON_BOTTOM_MARGIN;
	private static int MIN_DESCRIPTION_LINES;
	private static int LINE_HEIGHT;
	private static int RESULT_BUTTON_COOLDOWN;
	private static int LOADING_TEXT_COLOR;
	private Text descriptionText;
	private Text closeButtonText;
	private Runnable closeCallback;
	private MultilineText description;
	private ButtonWidget button;
	private int buttonCooldown;
	public static TaskScreen createRunningScreen(Text title, Text closeButtonText, Runnable closeCallback) { throw new UnsupportedOperationException(); }
	public static TaskScreen createResultScreen(Text title, Text descriptionText, Text closeButtonText, Runnable closeCallback) { throw new UnsupportedOperationException(); }
	public TaskScreen(Text title, Text descriptionText, Text closeButtonText, Runnable closeCallback, int buttonCooldown) { throw new UnsupportedOperationException(); }
	protected void init() { throw new UnsupportedOperationException(); }
	public void tick() { throw new UnsupportedOperationException(); }
	public void render(DrawContext context, int mouseX, int mouseY, float deltaTicks) { throw new UnsupportedOperationException(); }
	public boolean shouldCloseOnEsc() { throw new UnsupportedOperationException(); }
	public void close() { throw new UnsupportedOperationException(); }
	public Text getNarratedTitle() { throw new UnsupportedOperationException(); }
	public TaskScreen() {}
}
