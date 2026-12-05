package net.minecraft.client.gui.widget;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.cursor.StandardCursors;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.MathHelper;

public abstract class ScrollableWidget extends ClickableWidget {
	public static int SCROLLBAR_WIDTH;
	private double scrollY;
	private static Identifier SCROLLER_TEXTURE;
	private static Identifier SCROLLER_BACKGROUND_TEXTURE;
	private boolean scrollbarDragged;
	public ScrollableWidget(int i, int j, int k, int l, Text text) { throw new UnsupportedOperationException(); }
	public boolean mouseScrolled(double mouseX, double mouseY, double horizontalAmount, double verticalAmount) { throw new UnsupportedOperationException(); }
	public boolean mouseDragged(Click click, double offsetX, double offsetY) { throw new UnsupportedOperationException(); }
	public void onRelease(Click click) { throw new UnsupportedOperationException(); }
	public double getScrollY() { throw new UnsupportedOperationException(); }
	public void setScrollY(double scrollY) { throw new UnsupportedOperationException(); }
	public boolean checkScrollbarDragged(Click click) { throw new UnsupportedOperationException(); }
	protected boolean isInScrollbar(double mouseX, double mouseY) { throw new UnsupportedOperationException(); }
	public void refreshScroll() { throw new UnsupportedOperationException(); }
	public int getMaxScrollY() { throw new UnsupportedOperationException(); }
	protected boolean overflows() { throw new UnsupportedOperationException(); }
	protected int getScrollbarThumbHeight() { throw new UnsupportedOperationException(); }
	protected int getScrollbarX() { throw new UnsupportedOperationException(); }
	protected int getScrollbarThumbY() { throw new UnsupportedOperationException(); }
	protected void drawScrollbar(DrawContext context, int mouseX, int mouseY) { throw new UnsupportedOperationException(); }
	protected abstract int getContentsHeightWithPadding();
	protected abstract double getDeltaYPerScroll();
	public ScrollableWidget() {}
}
