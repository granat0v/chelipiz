package net.minecraft.client.gui;

import com.google.common.annotations.VisibleForTesting;
import com.google.common.collect.Lists;
import com.mojang.logging.LogUtils;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.input.CursorMovement;
import net.minecraft.client.input.KeyInput;
import net.minecraft.text.Style;
import net.minecraft.util.StringHelper;
import net.minecraft.util.math.MathHelper;
import org.slf4j.Logger;
import java.util.List;
import java.util.function.Consumer;

public class EditBox {
	private static Logger LOGGER;
	public static int UNLIMITED_LENGTH;
	private static int CURSOR_WIDTH;
	private static int KEY_ENTER;
	private static int KEY_NUMPAD_ENTER;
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
	private TextRenderer textRenderer;
	private List<EditBox.Substring> lines;
	private String text;
	private int cursor;
	private int selectionEnd;
	private boolean selecting;
	private int maxLength;
	private int maxLines;
	private int width;
	private Consumer<String> changeListener;
	private Runnable cursorChangeListener;
	public EditBox(TextRenderer textRenderer, int width) { throw new UnsupportedOperationException(); }
	public int getMaxLength() { throw new UnsupportedOperationException(); }
	public void setMaxLength(int maxLength) { throw new UnsupportedOperationException(); }
	public void setMaxLines(int maxLines) { throw new UnsupportedOperationException(); }
	public boolean hasMaxLength() { throw new UnsupportedOperationException(); }
	public boolean hasMaxLines() { throw new UnsupportedOperationException(); }
	public void setChangeListener(Consumer<String> changeListener) { throw new UnsupportedOperationException(); }
	public void setCursorChangeListener(Runnable cursorChangeListener) { throw new UnsupportedOperationException(); }
	public void setText(String setText) { throw new UnsupportedOperationException(); }
	public void setText(String text, boolean allowOverflow) { throw new UnsupportedOperationException(); }
	public String getText() { throw new UnsupportedOperationException(); }
	public void replaceSelection(String string) { throw new UnsupportedOperationException(); }
	public void delete(int offset) { throw new UnsupportedOperationException(); }
	public int getCursor() { throw new UnsupportedOperationException(); }
	public void setSelecting(boolean selecting) { throw new UnsupportedOperationException(); }
	public EditBox.Substring getSelection() { throw new UnsupportedOperationException(); }
	public int getLineCount() { throw new UnsupportedOperationException(); }
	public int getCurrentLineIndex() { throw new UnsupportedOperationException(); }
	public EditBox.Substring getLine(int index) { throw new UnsupportedOperationException(); }
	public void moveCursor(CursorMovement movement, int amount) { throw new UnsupportedOperationException(); }
	public void moveCursorLine(int offset) { throw new UnsupportedOperationException(); }
	public void moveCursor(double x, double y) { throw new UnsupportedOperationException(); }
	public void selectWord() { throw new UnsupportedOperationException(); }
	public boolean handleSpecialKey(KeyInput key) { throw new UnsupportedOperationException(); }
	public Iterable<EditBox.Substring> getLines() { throw new UnsupportedOperationException(); }
	public boolean hasSelection() { throw new UnsupportedOperationException(); }
	public String getSelectedText() { throw new UnsupportedOperationException(); }
	private EditBox.Substring getCurrentLine() { throw new UnsupportedOperationException(); }
	private EditBox.Substring getOffsetLine(int offsetFromCurrent) { throw new UnsupportedOperationException(); }
	public EditBox.Substring getPreviousWordAtCursor() { throw new UnsupportedOperationException(); }
	public EditBox.Substring getNextWordAtCursor() { throw new UnsupportedOperationException(); }
	private int getWordEndIndex(int startIndex) { throw new UnsupportedOperationException(); }
	private void onChange() { throw new UnsupportedOperationException(); }
	private void rewrap() { throw new UnsupportedOperationException(); }
	private String truncateForReplacement(String value) { throw new UnsupportedOperationException(); }
	private String truncate(String value) { throw new UnsupportedOperationException(); }
	private boolean exceedsMaxLines(String text) { throw new UnsupportedOperationException(); }
	public record Substring(int beginIndex, int endIndex) {
		static EditBox.Substring EMPTY;
	}
	public EditBox() {}
}
