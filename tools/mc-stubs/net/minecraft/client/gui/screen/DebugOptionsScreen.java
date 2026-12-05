package net.minecraft.client.gui.screen;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.Lists;
import it.unimi.dsi.fastutil.floats.FloatComparators;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.Element;
import net.minecraft.client.gui.Selectable;
import net.minecraft.client.gui.hud.debug.*;
import net.minecraft.client.gui.screen.narration.NarrationMessageBuilder;
import net.minecraft.client.gui.screen.narration.NarrationPart;
import net.minecraft.client.gui.widget.*;
import net.minecraft.screen.ScreenTexts;
import net.minecraft.text.MutableText;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import net.minecraft.util.Identifier;
import org.jspecify.annotations.Nullable;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;

public class DebugOptionsScreen extends Screen {
	private static Text TITLE;
	private static Text WARNING_TEXT;
	static Text ALWAYS_ON_TEXT;
	static Text IN_F3_TEXT;
	static Text NEVER_TEXT;
	static Text NOT_ALLOWED_TEXT;
	private static Text SEARCH_TEXT;
	public ThreePartsLayoutWidget layout;
	public List<ButtonWidget> profileButtons;
	private OptionsListWidget optionsListWidget;
	private TextFieldWidget searchStringWidget;
	public DebugOptionsScreen() { throw new UnsupportedOperationException(); }
	protected void init() { throw new UnsupportedOperationException(); }
	public void applyBlur(DrawContext context) { throw new UnsupportedOperationException(); }
	protected void setInitialFocus() { throw new UnsupportedOperationException(); }
	private void addProfile(DebugProfileType profileType, DirectionalLayoutWidget widget) { throw new UnsupportedOperationException(); }
	protected void refreshWidgetPositions() { throw new UnsupportedOperationException(); }
	public OptionsListWidget getOptionsListWidget() { throw new UnsupportedOperationException(); }
	public abstract static class AbstractEntry extends ElementListWidget.Entry<AbstractEntry> {
		public abstract void init();
	}
	class Category extends AbstractEntry {
		public Text label;
		public Category(Text label) { throw new UnsupportedOperationException(); }
		public void render(DrawContext context, int mouseX, int mouseY, boolean hovered, float deltaTicks) { throw new UnsupportedOperationException(); }
		public List<? extends Element> children() { throw new UnsupportedOperationException(); }
		public List<? extends Selectable> selectableChildren() { throw new UnsupportedOperationException(); }
		public void init() { throw new UnsupportedOperationException(); }
		public Category() {}
	}
	class Entry extends AbstractEntry {
		private static int ENTRY_BUTTON_WIDTH;
		private static int ENTRY_BUTTON_HEIGHT;
		private static int ENTRY_BUTTON_PADDING;
		private Identifier label;
		protected List<ClickableWidget> widgets;
		private CyclingButtonWidget<Boolean> alwaysOnButton;
		private CyclingButtonWidget<Boolean> inF3Button;
		private CyclingButtonWidget<Boolean> neverButton;
		private String renderedLabel;
		private boolean canShow;
		public Entry(Identifier label) { throw new UnsupportedOperationException(); }
		private MutableText getNarrationMessage(CyclingButtonWidget<Boolean> widget) { throw new UnsupportedOperationException(); }
		private void setEntryVisibility(Identifier entryLabel, DebugHudEntryVisibility visibility) { throw new UnsupportedOperationException(); }
		public List<? extends Element> children() { throw new UnsupportedOperationException(); }
		public List<? extends Selectable> selectableChildren() { throw new UnsupportedOperationException(); }
		public void render(DrawContext context, int mouseX, int mouseY, boolean hovered, float deltaTicks) { throw new UnsupportedOperationException(); }
		public void init() { throw new UnsupportedOperationException(); }
		public Entry() {}
	}
	public class OptionsListWidget extends ElementListWidget<AbstractEntry> {
		private static Comparator<Map.Entry<Identifier, DebugHudEntry>> ENTRY_COMPARATOR;
		private static int ITEM_HEIGHT;
		public OptionsListWidget() { throw new UnsupportedOperationException(); }
		public void renderWidget(DrawContext context, int mouseX, int mouseY, float deltaTicks) { throw new UnsupportedOperationException(); }
		public int getRowWidth() { throw new UnsupportedOperationException(); }
		public void init() { throw new UnsupportedOperationException(); }
		public void fillEntries(String searchString) { throw new UnsupportedOperationException(); }
		private void refreshScreen() { throw new UnsupportedOperationException(); }
	}
}
