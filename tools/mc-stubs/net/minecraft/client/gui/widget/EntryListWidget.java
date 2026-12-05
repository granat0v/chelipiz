package net.minecraft.client.gui.widget;

import com.google.common.collect.Lists;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.gui.*;
import net.minecraft.client.gui.navigation.NavigationDirection;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.narration.NarrationMessageBuilder;
import net.minecraft.client.gui.screen.narration.NarrationPart;
import net.minecraft.screen.ScreenTexts;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import org.jspecify.annotations.Nullable;
import java.util.*;
import java.util.function.Consumer;
import java.util.function.Predicate;

public abstract class EntryListWidget<E extends EntryListWidget.Entry<E>> extends ContainerWidget {
	private static Identifier MENU_LIST_BACKGROUND_TEXTURE;
	private static Identifier INWORLD_MENU_LIST_BACKGROUND_TEXTURE;
	private static int SPACER_HEIGHT;
	protected MinecraftClient client;
	protected int itemHeight;
	private List<E> children;
	protected boolean centerListVertically;
	private E selected;
	private E hoveredEntry;
	public EntryListWidget(MinecraftClient client, int width, int height, int y, int itemHeight) { throw new UnsupportedOperationException(); }
	public E getSelectedOrNull() { throw new UnsupportedOperationException(); }
	public void setSelected(E entry) { throw new UnsupportedOperationException(); }
	public E getFocused() { throw new UnsupportedOperationException(); }
	public final List<E> children() { throw new UnsupportedOperationException(); }
	protected void sort(Comparator<E> comparator) { throw new UnsupportedOperationException(); }
	protected void swapEntriesOnPositions(int pos1, int pos2) { throw new UnsupportedOperationException(); }
	protected void clearEntries() { throw new UnsupportedOperationException(); }
	protected void clearEntriesExcept(E entryToKeep) { throw new UnsupportedOperationException(); }
	public void replaceEntries(Collection<E> collection) { throw new UnsupportedOperationException(); }
	private int getYOfFirstEntry() { throw new UnsupportedOperationException(); }
	public int getYOfNextEntry() { throw new UnsupportedOperationException(); }
	protected int addEntry(E entry) { throw new UnsupportedOperationException(); }
	protected int addEntry(E entry, int entryHeight) { throw new UnsupportedOperationException(); }
	protected void addEntryToTop(E entry) { throw new UnsupportedOperationException(); }
	protected void addEntryToTop(E entry, int entryHeight) { throw new UnsupportedOperationException(); }
	private void recalculateAllChildrenPositions() { throw new UnsupportedOperationException(); }
	protected void removeEntryWithoutScrolling(E entry) { throw new UnsupportedOperationException(); }
	protected int getEntryCount() { throw new UnsupportedOperationException(); }
	protected boolean isEntrySelectionAllowed() { throw new UnsupportedOperationException(); }
	protected final E getEntryAtPosition(double x, double y) { throw new UnsupportedOperationException(); }
	public void position(int width, ThreePartsLayoutWidget layout) { throw new UnsupportedOperationException(); }
	public void position(int width, int height, int y) { throw new UnsupportedOperationException(); }
	public void position(int width, int height, int x, int y) { throw new UnsupportedOperationException(); }
	protected int getContentsHeightWithPadding() { throw new UnsupportedOperationException(); }
	public void renderWidget(DrawContext context, int mouseX, int mouseY, float deltaTicks) { throw new UnsupportedOperationException(); }
	protected void drawHeaderAndFooterSeparators(DrawContext context) { throw new UnsupportedOperationException(); }
	protected void drawMenuListBackground(DrawContext context) { throw new UnsupportedOperationException(); }
	protected void enableScissor(DrawContext context) { throw new UnsupportedOperationException(); }
	protected void scrollTo(E entry) { throw new UnsupportedOperationException(); }
	protected void centerScrollOn(E entry) { throw new UnsupportedOperationException(); }
	private void scroll(int amount) { throw new UnsupportedOperationException(); }
	public void setScrollY(double scrollY) { throw new UnsupportedOperationException(); }
	protected double getDeltaYPerScroll() { throw new UnsupportedOperationException(); }
	protected int getScrollbarX() { throw new UnsupportedOperationException(); }
	public Optional<Element> hoveredElement(double mouseX, double mouseY) { throw new UnsupportedOperationException(); }
	public void setFocused(boolean focused) { throw new UnsupportedOperationException(); }
	public void setFocused(Element focused) { throw new UnsupportedOperationException(); }
	protected E getNeighboringEntry(NavigationDirection direction) { throw new UnsupportedOperationException(); }
	protected E getNeighboringEntry(NavigationDirection direction, Predicate<E> predicate) { throw new UnsupportedOperationException(); }
	protected E getNeighboringEntry(NavigationDirection direction, Predicate<E> predicate, E selected) { throw new UnsupportedOperationException(); }
	protected void renderList(DrawContext context, int mouseX, int mouseY, float deltaTicks) { throw new UnsupportedOperationException(); }
	protected void renderEntry(DrawContext context, int mouseX, int mouseY, float delta, E entry) { throw new UnsupportedOperationException(); }
	protected void drawSelectionHighlight(DrawContext context, E entry, int color) { throw new UnsupportedOperationException(); }
	public int getRowLeft() { throw new UnsupportedOperationException(); }
	public int getRowRight() { throw new UnsupportedOperationException(); }
	public int getRowTop(int index) { throw new UnsupportedOperationException(); }
	public int getRowBottom(int index) { throw new UnsupportedOperationException(); }
	public int getRowWidth() { throw new UnsupportedOperationException(); }
	public Selectable.SelectionType getType() { throw new UnsupportedOperationException(); }
	protected void removeEntries(List<E> entries) { throw new UnsupportedOperationException(); }
	protected void removeEntry(E entry) { throw new UnsupportedOperationException(); }
	protected E getHoveredEntry() { throw new UnsupportedOperationException(); }
	void setEntryParentList(EntryListWidget.Entry<E> entry) { throw new UnsupportedOperationException(); }
	protected void appendNarrations(NarrationMessageBuilder builder, E entry) { throw new UnsupportedOperationException(); }
	class Entries extends AbstractList<E> {
		private List<E> entries;
		public E get(int index) { throw new UnsupportedOperationException(); }
		public int size() { throw new UnsupportedOperationException(); }
		public E set(int index, E entry) { throw new UnsupportedOperationException(); }
		public void add(int index, E entry) { throw new UnsupportedOperationException(); }
		public E remove(int index) { throw new UnsupportedOperationException(); }
	}
	protected abstract static class Entry<E extends EntryListWidget.Entry<E>> implements Element, Widget {
		public static int PADDING;
		private int x;
		private int y;
		private int width;
		private int height;
		public EntryListWidget<E> parentList;
		public void setFocused(boolean focused) { throw new UnsupportedOperationException(); }
		public boolean isFocused() { throw new UnsupportedOperationException(); }
		public abstract void render(DrawContext context, int mouseX, int mouseY, boolean hovered, float deltaTicks);
		public boolean isMouseOver(double mouseX, double mouseY) { throw new UnsupportedOperationException(); }
		public void setX(int x) { throw new UnsupportedOperationException(); }
		public void setY(int y) { throw new UnsupportedOperationException(); }
		public void setWidth(int width) { throw new UnsupportedOperationException(); }
		public void setHeight(int height) { throw new UnsupportedOperationException(); }
		public int getContentX() { throw new UnsupportedOperationException(); }
		public int getContentY() { throw new UnsupportedOperationException(); }
		public int getContentHeight() { throw new UnsupportedOperationException(); }
		public int getContentMiddleY() { throw new UnsupportedOperationException(); }
		public int getContentBottomEnd() { throw new UnsupportedOperationException(); }
		public int getContentWidth() { throw new UnsupportedOperationException(); }
		public int getContentMiddleX() { throw new UnsupportedOperationException(); }
		public int getContentRightEnd() { throw new UnsupportedOperationException(); }
		public int getX() { throw new UnsupportedOperationException(); }
		public int getY() { throw new UnsupportedOperationException(); }
		public int getWidth() { throw new UnsupportedOperationException(); }
		public int getHeight() { throw new UnsupportedOperationException(); }
		public void forEachChild(Consumer<ClickableWidget> consumer) { throw new UnsupportedOperationException(); }
		public ScreenRect getNavigationFocus() { throw new UnsupportedOperationException(); }
	}
	public EntryListWidget() {}
}
