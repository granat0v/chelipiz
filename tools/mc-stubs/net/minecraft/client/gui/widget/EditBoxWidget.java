package net.minecraft.client.gui.widget;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.EditBox;
import net.minecraft.client.gui.cursor.StandardCursors;
import net.minecraft.client.gui.screen.narration.NarrationMessageBuilder;
import net.minecraft.client.gui.screen.narration.NarrationPart;
import net.minecraft.client.input.CharInput;
import net.minecraft.client.input.KeyInput;
import net.minecraft.screen.ScreenTexts;
import net.minecraft.text.Text;
import net.minecraft.util.Util;
import net.minecraft.util.math.ColorHelper;
import java.util.function.Consumer;

public class EditBoxWidget extends ScrollableTextFieldWidget {
	private static int CURSOR_PADDING;
	private static int CURSOR_COLOR;
	private static String UNDERSCORE;
	private static int UNFOCUSED_BOX_TEXT_COLOR;
	private static int CURSOR_BLINK_INTERVAL;
	private static int LINE_HEIGHT;
	private TextRenderer textRenderer;
	private Text placeholder;
	private EditBox editBox;
	private int textColor;
	private boolean textShadow;
	private int cursorColor;
	private long lastSwitchFocusTime;
	public EditBoxWidget(TextRenderer textRenderer, int x, int y, int width, int height, Text placeholder, Text message, int textColor, boolean textShadow, int cursorColor, boolean hasBackground, boolean hasOverlay) { throw new UnsupportedOperationException(); }
	public void setMaxLength(int maxLength) { throw new UnsupportedOperationException(); }
	public void setMaxLines(int maxLines) { throw new UnsupportedOperationException(); }
	public void setChangeListener(Consumer<String> changeListener) { throw new UnsupportedOperationException(); }
	public void setText(String text) { throw new UnsupportedOperationException(); }
	public void setText(String text, boolean allowOverflow) { throw new UnsupportedOperationException(); }
	public String getText() { throw new UnsupportedOperationException(); }
	public void appendClickableNarrations(NarrationMessageBuilder builder) { throw new UnsupportedOperationException(); }
	public void onClick(Click click, boolean doubled) { throw new UnsupportedOperationException(); }
	protected void onDrag(Click click, double offsetX, double offsetY) { throw new UnsupportedOperationException(); }
	public boolean keyPressed(KeyInput input) { throw new UnsupportedOperationException(); }
	public boolean charTyped(CharInput input) { throw new UnsupportedOperationException(); }
	protected void renderContents(DrawContext context, int mouseX, int mouseY, float deltaTicks) { throw new UnsupportedOperationException(); }
	protected void renderOverlay(DrawContext context) { throw new UnsupportedOperationException(); }
	public int getContentsHeight() { throw new UnsupportedOperationException(); }
	protected double getDeltaYPerScroll() { throw new UnsupportedOperationException(); }
	private void onCursorChange() { throw new UnsupportedOperationException(); }
	private void moveCursor(double mouseX, double mouseY) { throw new UnsupportedOperationException(); }
	public void setFocused(boolean focused) { throw new UnsupportedOperationException(); }
	public static EditBoxWidget.Builder builder() { throw new UnsupportedOperationException(); }
	public static class Builder {
		private int x;
		private int y;
		private Text placeholder;
		private int textColor;
		private boolean textShadow;
		private int cursorColor;
		private boolean hasBackground;
		private boolean hasOverlay;
		public EditBoxWidget.Builder x(int x) { throw new UnsupportedOperationException(); }
		public EditBoxWidget.Builder y(int y) { throw new UnsupportedOperationException(); }
		public EditBoxWidget.Builder placeholder(Text placeholder) { throw new UnsupportedOperationException(); }
		public EditBoxWidget.Builder textColor(int textColor) { throw new UnsupportedOperationException(); }
		public EditBoxWidget.Builder textShadow(boolean textShadow) { throw new UnsupportedOperationException(); }
		public EditBoxWidget.Builder cursorColor(int cursorColor) { throw new UnsupportedOperationException(); }
		public EditBoxWidget.Builder hasBackground(boolean hasBackground) { throw new UnsupportedOperationException(); }
		public EditBoxWidget.Builder hasOverlay(boolean hasOverlay) { throw new UnsupportedOperationException(); }
		public EditBoxWidget build(TextRenderer textRenderer, int width, int height, Text message) { throw new UnsupportedOperationException(); }
	}
	public EditBoxWidget() {}
}
