package net.minecraft.client.gui.screen.ingame;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.ChatInputSuggestor;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.client.gui.widget.CyclingButtonWidget;
import net.minecraft.client.gui.widget.TextFieldWidget;
import net.minecraft.client.input.KeyInput;
import net.minecraft.client.util.NarratorManager;
import net.minecraft.screen.ScreenTexts;
import net.minecraft.text.MutableText;
import net.minecraft.text.Text;
import net.minecraft.world.CommandBlockExecutor;

public abstract class AbstractCommandBlockScreen extends Screen {
	private static Text SET_COMMAND_TEXT;
	private static Text COMMAND_TEXT;
	private static Text PREVIOUS_OUTPUT_TEXT;
	private static int COMMAND_FIELD_WIDTH;
	private static int COMMAND_FIELD_HEIGHT;
	private static int OUTPUT_FIELD_WIDTH;
	private static int BUTTON_SIZE;
	private static int COMMAND_FIELD_Y;
	private static int COMMAND_LABEL_Y;
	private static int TITLE_Y;
	private static int BUTTON_ROW_Y_OFFSET;
	private static int SUGGESTIONS_MAX_ROWS;
	private static int OUTPUT_LABEL_OFFSET;
	private static int OUTPUT_EXTRA_HEIGHT;
	private static int OUTPUT_BASE_Y;
	private static int OUTPUT_ADJUST_BASE;
	private static int TEXT_COLOR_LABEL;
	protected TextFieldWidget consoleCommandTextField;
	protected TextFieldWidget previousOutputTextField;
	protected ButtonWidget doneButton;
	protected ButtonWidget cancelButton;
	protected CyclingButtonWidget<Boolean> toggleTrackingOutputButton;
	public ChatInputSuggestor commandSuggestor;
	public AbstractCommandBlockScreen() { throw new UnsupportedOperationException(); }
	public void tick() { throw new UnsupportedOperationException(); }
	abstract CommandBlockExecutor getCommandExecutor();
	abstract int getTrackOutputButtonHeight();
	protected void init() { throw new UnsupportedOperationException(); }
	protected void addAdditionalButtons() { throw new UnsupportedOperationException(); }
	protected void setInitialFocus() { throw new UnsupportedOperationException(); }
	protected Text getUsageNarrationText() { throw new UnsupportedOperationException(); }
	public void resize(int width, int height) { throw new UnsupportedOperationException(); }
	protected void setPreviousOutputText(boolean trackOutput) { throw new UnsupportedOperationException(); }
	protected void commitAndClose() { throw new UnsupportedOperationException(); }
	protected abstract void syncSettingsToServer();
	private void onCommandChanged(String text) { throw new UnsupportedOperationException(); }
	public boolean deferSubtitles() { throw new UnsupportedOperationException(); }
	public boolean keyPressed(KeyInput input) { throw new UnsupportedOperationException(); }
	public boolean mouseScrolled(double mouseX, double mouseY, double horizontalAmount, double verticalAmount) { throw new UnsupportedOperationException(); }
	public boolean mouseClicked(Click click, boolean doubled) { throw new UnsupportedOperationException(); }
	public void render(DrawContext context, int mouseX, int mouseY, float deltaTicks) { throw new UnsupportedOperationException(); }
}
