package net.minecraft.client.util;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.font.TextHandler;
import net.minecraft.client.input.CharInput;
import net.minecraft.client.input.KeyInput;
import net.minecraft.util.Formatting;
import net.minecraft.util.Util;
import net.minecraft.util.math.MathHelper;
import java.util.function.Consumer;
import java.util.function.Predicate;
import java.util.function.Supplier;

public class SelectionManager {
	private Supplier<String> stringGetter;
	private Consumer<String> stringSetter;
	private Supplier<String> clipboardGetter;
	private Consumer<String> clipboardSetter;
	private Predicate<String> stringFilter;
	private int selectionStart;
	private int selectionEnd;
	public SelectionManager(Supplier<String> stringGetter, Consumer<String> stringSetter, Supplier<String> clipboardGetter, Consumer<String> clipboardSetter, Predicate<String> stringFilter) { throw new UnsupportedOperationException(); }
	public static Supplier<String> makeClipboardGetter(MinecraftClient client) { throw new UnsupportedOperationException(); }
	public static String getClipboard(MinecraftClient client) { throw new UnsupportedOperationException(); }
	public static Consumer<String> makeClipboardSetter(MinecraftClient client) { throw new UnsupportedOperationException(); }
	public static void setClipboard(MinecraftClient client, String clipboard) { throw new UnsupportedOperationException(); }
	public boolean insert(CharInput input) { throw new UnsupportedOperationException(); }
	public boolean handleSpecialKey(KeyInput input) { throw new UnsupportedOperationException(); }
	private int clampCursorPosition(int pos) { throw new UnsupportedOperationException(); }
	private void insert(String currentText, String insertion) { throw new UnsupportedOperationException(); }
	public void insert(String text) { throw new UnsupportedOperationException(); }
	private void updateSelectionRange(boolean shiftDown) { throw new UnsupportedOperationException(); }
	public void moveCursor(int offset, boolean shiftDown, SelectionType selectionType) { throw new UnsupportedOperationException(); }
	public void moveCursor(int offset) { throw new UnsupportedOperationException(); }
	public void moveCursor(int offset, boolean shiftDown) { throw new UnsupportedOperationException(); }
	public void moveCursorPastWord(int offset) { throw new UnsupportedOperationException(); }
	public void moveCursorPastWord(int offset, boolean shiftDown) { throw new UnsupportedOperationException(); }
	public void delete(int offset, SelectionType selectionType) { throw new UnsupportedOperationException(); }
	public void deleteWord(int offset) { throw new UnsupportedOperationException(); }
	public void delete(int offset) { throw new UnsupportedOperationException(); }
	public void cut() { throw new UnsupportedOperationException(); }
	public void paste() { throw new UnsupportedOperationException(); }
	public void copy() { throw new UnsupportedOperationException(); }
	public void selectAll() { throw new UnsupportedOperationException(); }
	private String getSelectedText(String text) { throw new UnsupportedOperationException(); }
	private String deleteSelectedText(String text) { throw new UnsupportedOperationException(); }
	public void moveCursorToStart() { throw new UnsupportedOperationException(); }
	public void moveCursorToStart(boolean shiftDown) { throw new UnsupportedOperationException(); }
	public void putCursorAtEnd() { throw new UnsupportedOperationException(); }
	public void moveCursorToEnd(boolean shiftDown) { throw new UnsupportedOperationException(); }
	public int getSelectionStart() { throw new UnsupportedOperationException(); }
	public void moveCursorTo(int position) { throw new UnsupportedOperationException(); }
	public void moveCursorTo(int position, boolean shiftDown) { throw new UnsupportedOperationException(); }
	public int getSelectionEnd() { throw new UnsupportedOperationException(); }
	public void setSelectionEnd(int pos) { throw new UnsupportedOperationException(); }
	public void setSelection(int start, int end) { throw new UnsupportedOperationException(); }
	public boolean isSelecting() { throw new UnsupportedOperationException(); }
	public enum SelectionType {
		CHARACTER, WORD;
	}
	public SelectionManager() {}
}
