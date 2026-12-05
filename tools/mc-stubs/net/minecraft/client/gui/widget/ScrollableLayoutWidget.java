package net.minecraft.client.gui.widget;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.Element;
import net.minecraft.client.gui.ScreenRect;
import net.minecraft.client.gui.Selectable;
import net.minecraft.client.gui.navigation.NavigationDirection;
import net.minecraft.client.gui.screen.narration.NarrationMessageBuilder;
import net.minecraft.screen.ScreenTexts;
import org.jspecify.annotations.Nullable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.function.Consumer;

public class ScrollableLayoutWidget implements LayoutWidget {
	private static int SCROLLBAR_WIDTH;
	private static int CONTENT_X_OFFSET;
	private static double SCROLL_SPEED;
	public LayoutWidget layout;
	private ScrollableLayoutWidget.Container container;
	private int width;
	private int height;
	public ScrollableLayoutWidget(MinecraftClient client, LayoutWidget layout, int height) { throw new UnsupportedOperationException(); }
	public void setWidth(int width) { throw new UnsupportedOperationException(); }
	public void setHeight(int height) { throw new UnsupportedOperationException(); }
	public void refreshPositions() { throw new UnsupportedOperationException(); }
	public void forEachElement(Consumer<Widget> consumer) { throw new UnsupportedOperationException(); }
	public void setX(int x) { throw new UnsupportedOperationException(); }
	public void setY(int y) { throw new UnsupportedOperationException(); }
	public int getX() { throw new UnsupportedOperationException(); }
	public int getY() { throw new UnsupportedOperationException(); }
	public int getWidth() { throw new UnsupportedOperationException(); }
	public int getHeight() { throw new UnsupportedOperationException(); }
	class Container extends ContainerWidget {
		private MinecraftClient client;
		private List<ClickableWidget> children;
		public Container(MinecraftClient client, int width, int height) { throw new UnsupportedOperationException(); }
		protected int getContentsHeightWithPadding() { throw new UnsupportedOperationException(); }
		protected double getDeltaYPerScroll() { throw new UnsupportedOperationException(); }
		protected void renderWidget(DrawContext context, int mouseX, int mouseY, float deltaTicks) { throw new UnsupportedOperationException(); }
		protected void appendClickableNarrations(NarrationMessageBuilder builder) { throw new UnsupportedOperationException(); }
		public ScreenRect getBorder(NavigationDirection direction) { throw new UnsupportedOperationException(); }
		public void setFocused(Element focused) { throw new UnsupportedOperationException(); }
		public void setX(int x) { throw new UnsupportedOperationException(); }
		public void setY(int y) { throw new UnsupportedOperationException(); }
		public void setScrollY(double scrollY) { throw new UnsupportedOperationException(); }
		public List<? extends Element> children() { throw new UnsupportedOperationException(); }
		public Collection<? extends Selectable> getNarratedParts() { throw new UnsupportedOperationException(); }
		public Container() {}
	}
	public ScrollableLayoutWidget() {}
}
