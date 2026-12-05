package net.minecraft.client.gui.widget;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.cursor.StandardCursors;
import net.minecraft.client.gui.screen.ButtonTextures;
import net.minecraft.client.gui.screen.narration.NarrationMessageBuilder;
import net.minecraft.client.gui.screen.narration.NarrationPart;
import net.minecraft.client.input.CharInput;
import net.minecraft.client.input.KeyInput;
import net.minecraft.client.sound.SoundManager;
import net.minecraft.text.MutableText;
import net.minecraft.text.OrderedText;
import net.minecraft.text.Style;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import net.minecraft.util.Identifier;
import net.minecraft.util.StringHelper;
import net.minecraft.util.Util;
import net.minecraft.util.math.MathHelper;
import org.jspecify.annotations.Nullable;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.function.Consumer;
import java.util.function.Predicate;

public class TextFieldWidget extends ClickableWidget {
	private static int KEY_BACKSPACE;
	private static int KEY_DELETE;
	private static int KEY_RIGHT;
	private static int KEY_LEFT;
	private static int KEY_DOWN;
	private static int KEY_UP;
	private static int KEY_PAGE_UP;
	private static int KEY_PAGE_DOWN;
	private static int KEY_HOME;
	private static int KEY_END;
	private static int BACKGROUND_PADDING;
	private static int TEXT_HEIGHT;
	private static int CURSOR_HEIGHT_PADDING;
	private static int SUGGESTION_COLOR;
	private static int SPACE_CHAR;
	private static ButtonTextures TEXTURES;
	public static int CURSOR_DIRECTION_LEFT;
	public static int CURSOR_DIRECTION_RIGHT;
	public static int DEFAULT_EDITABLE_COLOR;
	public static Style PLACEHOLDER_STYLE;
	public static Style SEARCH_STYLE;
	private static int CURSOR_BLINK_PERIOD_MS;
	private TextRenderer textRenderer;
	private String text;
	private int maxLength;
	private boolean drawsBackground;
	private boolean focusUnlocked;
	private boolean editable;
	private boolean centered;
	private boolean textShadow;
	private boolean invertSelectionBackground;
	private int firstCharacterIndex;
	private int selectionStart;
	private int selectionEnd;
	private int editableColor;
	private int uneditableColor;
	private String suggestion;
	private Consumer<String> changedListener;
	private Predicate<String> textPredicate;
	private List<TextFieldWidget.Formatter> formatters;
	private Text placeholder;
	private long lastSwitchFocusTime;
	private int textX;
	private int textY;
	public TextFieldWidget(TextRenderer textRenderer, int width, int height, Text text) { throw new UnsupportedOperationException(); }
	public TextFieldWidget(TextRenderer textRenderer, int x, int y, int width, int height, Text text) { throw new UnsupportedOperationException(); }
	public TextFieldWidget(TextRenderer textRenderer, int x, int y, int width, int height, TextFieldWidget copyFrom, Text text) { throw new UnsupportedOperationException(); }
	public void setChangedListener(Consumer<String> changedListener) { throw new UnsupportedOperationException(); }
	public void addFormatter(TextFieldWidget.Formatter formatter) { throw new UnsupportedOperationException(); }
	protected MutableText getNarrationMessage() { throw new UnsupportedOperationException(); }
	public void setText(String newText) { throw new UnsupportedOperationException(); }
	public String getText() { throw new UnsupportedOperationException(); }
	public String getSelectedText() { throw new UnsupportedOperationException(); }
	public void setX(int x) { throw new UnsupportedOperationException(); }
	public void setY(int y) { throw new UnsupportedOperationException(); }
	public void setTextPredicate(Predicate<String> textPredicate) { throw new UnsupportedOperationException(); }
	public void write(String insertText) { throw new UnsupportedOperationException(); }
	private void onChanged(String newText) { throw new UnsupportedOperationException(); }
	private void erase(int offset, boolean words) { throw new UnsupportedOperationException(); }
	public void eraseWords(int wordOffset) { throw new UnsupportedOperationException(); }
	public void eraseCharacters(int characterOffset) { throw new UnsupportedOperationException(); }
	public void eraseCharactersTo(int position) { throw new UnsupportedOperationException(); }
	public int getWordSkipPosition(int wordOffset) { throw new UnsupportedOperationException(); }
	private int getWordSkipPosition(int wordOffset, int cursorPosition) { throw new UnsupportedOperationException(); }
	private int getWordSkipPosition(int wordOffset, int cursorPosition, boolean skipOverSpaces) { throw new UnsupportedOperationException(); }
	public void moveCursor(int offset, boolean shiftKeyPressed) { throw new UnsupportedOperationException(); }
	private int getCursorPosWithOffset(int offset) { throw new UnsupportedOperationException(); }
	public void setCursor(int cursor, boolean select) { throw new UnsupportedOperationException(); }
	public void setSelectionStart(int cursor) { throw new UnsupportedOperationException(); }
	public void setCursorToStart(boolean shiftKeyPressed) { throw new UnsupportedOperationException(); }
	public void setCursorToEnd(boolean shiftKeyPressed) { throw new UnsupportedOperationException(); }
	public boolean keyPressed(KeyInput input) { throw new UnsupportedOperationException(); }
	public boolean isActive() { throw new UnsupportedOperationException(); }
	public boolean charTyped(CharInput input) { throw new UnsupportedOperationException(); }
	private int calculateCursorPos(Click click) { throw new UnsupportedOperationException(); }
	private void selectWord(Click click) { throw new UnsupportedOperationException(); }
	public void onClick(Click click, boolean doubled) { throw new UnsupportedOperationException(); }
	protected void onDrag(Click click, double offsetX, double offsetY) { throw new UnsupportedOperationException(); }
	public void playDownSound(SoundManager soundManager) { throw new UnsupportedOperationException(); }
	public void renderWidget(DrawContext context, int mouseX, int mouseY, float deltaTicks) { throw new UnsupportedOperationException(); }
	private OrderedText format(String string, int charIndex) { throw new UnsupportedOperationException(); }
	private void updateTextPosition() { throw new UnsupportedOperationException(); }
	public void setMaxLength(int maxLength) { throw new UnsupportedOperationException(); }
	private int getMaxLength() { throw new UnsupportedOperationException(); }
	public int getCursor() { throw new UnsupportedOperationException(); }
	public boolean drawsBackground() { throw new UnsupportedOperationException(); }
	public void setDrawsBackground(boolean drawsBackground) { throw new UnsupportedOperationException(); }
	public void setEditableColor(int editableColor) { throw new UnsupportedOperationException(); }
	public void setUneditableColor(int uneditableColor) { throw new UnsupportedOperationException(); }
	public void setFocused(boolean focused) { throw new UnsupportedOperationException(); }
	private boolean isEditable() { throw new UnsupportedOperationException(); }
	public void setEditable(boolean editable) { throw new UnsupportedOperationException(); }
	private boolean isCentered() { throw new UnsupportedOperationException(); }
	public void setCentered(boolean centered) { throw new UnsupportedOperationException(); }
	public void setTextShadow(boolean textShadow) { throw new UnsupportedOperationException(); }
	public void setInvertSelectionBackground(boolean invertSelectionBackground) { throw new UnsupportedOperationException(); }
	public int getInnerWidth() { throw new UnsupportedOperationException(); }
	public void setSelectionEnd(int index) { throw new UnsupportedOperationException(); }
	private void updateFirstCharacterIndex(int cursor) { throw new UnsupportedOperationException(); }
	public void setFocusUnlocked(boolean focusUnlocked) { throw new UnsupportedOperationException(); }
	public boolean isVisible() { throw new UnsupportedOperationException(); }
	public void setVisible(boolean visible) { throw new UnsupportedOperationException(); }
	public void setSuggestion(String suggestion) { throw new UnsupportedOperationException(); }
	public int getCharacterX(int index) { throw new UnsupportedOperationException(); }
	public void appendClickableNarrations(NarrationMessageBuilder builder) { throw new UnsupportedOperationException(); }
	public void setPlaceholder(Text placeholder) { throw new UnsupportedOperationException(); }
	public interface Formatter {
		OrderedText format(String string, int firstCharacterIndex);
	}
	public TextFieldWidget() {}
}
