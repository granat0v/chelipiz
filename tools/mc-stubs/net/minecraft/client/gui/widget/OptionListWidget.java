package net.minecraft.client.gui.widget;

import com.google.common.collect.Lists;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.Element;
import net.minecraft.client.gui.Selectable;
import net.minecraft.client.gui.Updatable;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.option.GameOptionsScreen;
import net.minecraft.client.option.GameOptions;
import net.minecraft.client.option.SimpleOption;
import net.minecraft.text.Text;
import org.jspecify.annotations.Nullable;
import java.util.List;

public class OptionListWidget extends ElementListWidget<OptionListWidget.Component> {
	private static int OPTION_WIDTH;
	private static int OPTION_HEIGHT;
	private GameOptionsScreen optionsScreen;
	public OptionListWidget(MinecraftClient client, int width, GameOptionsScreen optionsScreen) { throw new UnsupportedOperationException(); }
	public void addSingleOptionEntry(SimpleOption<?> option) { throw new UnsupportedOperationException(); }
	public void addAll(SimpleOption<?>... options) { throw new UnsupportedOperationException(); }
	public void addAll(List<ClickableWidget> widgets) { throw new UnsupportedOperationException(); }
	public void addWidgetEntry(ClickableWidget firstWidget, ClickableWidget secondWidget) { throw new UnsupportedOperationException(); }
	public void addWidgetEntry(ClickableWidget firstWidget, SimpleOption<?> option, ClickableWidget secondWidget) { throw new UnsupportedOperationException(); }
	public void addHeader(Text title) { throw new UnsupportedOperationException(); }
	public int getRowWidth() { throw new UnsupportedOperationException(); }
	public ClickableWidget getWidgetFor(SimpleOption<?> option) { throw new UnsupportedOperationException(); }
	public void applyAllPendingValues() { throw new UnsupportedOperationException(); }
	public void update(SimpleOption<?> simpleOption) { throw new UnsupportedOperationException(); }
	protected abstract static class Component extends ElementListWidget.Entry<OptionListWidget.Component> {
	}
	protected static class Header extends OptionListWidget.Component {
		private Screen parent;
		private int yOffset;
		private TextWidget title;
		public Header(Screen parent, Text title, int yOffset) { throw new UnsupportedOperationException(); }
		public List<? extends Selectable> selectableChildren() { throw new UnsupportedOperationException(); }
		public void render(DrawContext context, int mouseX, int mouseY, boolean hovered, float deltaTicks) { throw new UnsupportedOperationException(); }
		public List<? extends Element> children() { throw new UnsupportedOperationException(); }
		public Header() {}
	}
	public record OptionAssociatedWidget(ClickableWidget widget, SimpleOption<?> optionInstance) {
	}
	protected static class WidgetEntry extends OptionListWidget.Component {
		private static int WIDGET_X_SPACING;
		public List<OptionListWidget.OptionAssociatedWidget> widgets;
		private Screen screen;
		public WidgetEntry(List<OptionListWidget.OptionAssociatedWidget> widgets, Screen screen) { throw new UnsupportedOperationException(); }
		public static OptionListWidget.WidgetEntry create(GameOptions options, SimpleOption<?> option, Screen screen) { throw new UnsupportedOperationException(); }
		public static OptionListWidget.WidgetEntry create(ClickableWidget firstWidget, ClickableWidget secondWidget, Screen screen) { throw new UnsupportedOperationException(); }
		public static OptionListWidget.WidgetEntry create(ClickableWidget firstWidget, SimpleOption<?> option, ClickableWidget secondWidget, Screen screen) { throw new UnsupportedOperationException(); }
		public static OptionListWidget.WidgetEntry create(GameOptions options, SimpleOption<?> firstOption, SimpleOption<?> secondOption, GameOptionsScreen screen) { throw new UnsupportedOperationException(); }
		public void render(DrawContext context, int mouseX, int mouseY, boolean hovered, float deltaTicks) { throw new UnsupportedOperationException(); }
		public List<? extends Element> children() { throw new UnsupportedOperationException(); }
		public List<? extends Selectable> selectableChildren() { throw new UnsupportedOperationException(); }
		public ClickableWidget getWidgetFor(SimpleOption<?> option) { throw new UnsupportedOperationException(); }
		public WidgetEntry() {}
	}
	public OptionListWidget() {}
}
