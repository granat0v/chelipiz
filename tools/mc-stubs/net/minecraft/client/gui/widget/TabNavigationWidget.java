package net.minecraft.client.gui.widget;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.UnmodifiableIterator;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.gui.*;
import net.minecraft.client.gui.navigation.GuiNavigation;
import net.minecraft.client.gui.navigation.GuiNavigationPath;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.narration.NarrationMessageBuilder;
import net.minecraft.client.gui.screen.narration.NarrationPart;
import net.minecraft.client.gui.tab.Tab;
import net.minecraft.client.gui.tab.TabManager;
import net.minecraft.client.gui.tooltip.Tooltip;
import net.minecraft.client.input.KeyInput;
import net.minecraft.text.Text;
import net.minecraft.util.math.MathHelper;
import org.jspecify.annotations.Nullable;
import java.util.*;

public class TabNavigationWidget extends AbstractParentElement implements Drawable, Selectable {
	private static int NO_TAB_SELECTED;
	private static int MAX_TAB_NAV_WIDTH;
	private static int TAB_HEIGHT;
	private static int TAB_SIDE_PADDING;
	private static Text USAGE_NARRATION_TEXT;
	private DirectionalLayoutWidget grid;
	private int tabNavWidth;
	private TabManager tabManager;
	private ImmutableList<Tab> tabs;
	private ImmutableList<TabButtonWidget> tabButtons;
	public TabNavigationWidget(int x, TabManager tabManager, Iterable<Tab> tabs) { throw new UnsupportedOperationException(); }
	public static TabNavigationWidget.Builder builder(TabManager tabManager, int width) { throw new UnsupportedOperationException(); }
	public void setWidth(int width) { throw new UnsupportedOperationException(); }
	public boolean isMouseOver(double mouseX, double mouseY) { throw new UnsupportedOperationException(); }
	public void setFocused(boolean focused) { throw new UnsupportedOperationException(); }
	public void setFocused(Element focused) { throw new UnsupportedOperationException(); }
	public GuiNavigationPath getNavigationPath(GuiNavigation navigation) { throw new UnsupportedOperationException(); }
	public List<? extends Element> children() { throw new UnsupportedOperationException(); }
	public List<Tab> getTabs() { throw new UnsupportedOperationException(); }
	public Selectable.SelectionType getType() { throw new UnsupportedOperationException(); }
	public void appendNarrations(NarrationMessageBuilder builder) { throw new UnsupportedOperationException(); }
	protected void appendNarrations(NarrationMessageBuilder builder, TabButtonWidget button) { throw new UnsupportedOperationException(); }
	public void render(DrawContext context, int mouseX, int mouseY, float deltaTicks) { throw new UnsupportedOperationException(); }
	public ScreenRect getNavigationFocus() { throw new UnsupportedOperationException(); }
	public void init() { throw new UnsupportedOperationException(); }
	public void selectTab(int index, boolean clickSound) { throw new UnsupportedOperationException(); }
	public void setTabActive(int index, boolean active) { throw new UnsupportedOperationException(); }
	public void setTabTooltip(int index, Tooltip tooltip) { throw new UnsupportedOperationException(); }
	public boolean keyPressed(KeyInput input) { throw new UnsupportedOperationException(); }
	private int getTabForKey(KeyInput keyInput) { throw new UnsupportedOperationException(); }
	private int getTabForKey(int index, KeyInput keyInput) { throw new UnsupportedOperationException(); }
	private int getCurrentTabIndex() { throw new UnsupportedOperationException(); }
	private TabButtonWidget getCurrentTabButton() { throw new UnsupportedOperationException(); }
	public static class Builder {
		private int width;
		private TabManager tabManager;
		private List<Tab> tabs;
		public Builder(TabManager tabManager, int width) { throw new UnsupportedOperationException(); }
		public TabNavigationWidget.Builder tabs(Tab... tabs) { throw new UnsupportedOperationException(); }
		public TabNavigationWidget build() { throw new UnsupportedOperationException(); }
		public Builder() {}
	}
	public TabNavigationWidget() {}
}
