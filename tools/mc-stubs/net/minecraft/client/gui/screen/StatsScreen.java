package net.minecraft.client.gui.screen;

import com.google.common.collect.Lists;
import com.google.common.collect.Sets;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import it.unimi.dsi.fastutil.objects.ObjectListIterator;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.block.Block;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.Element;
import net.minecraft.client.gui.ScreenRect;
import net.minecraft.client.gui.Selectable;
import net.minecraft.client.gui.screen.world.CreateWorldScreen;
import net.minecraft.client.gui.tab.GridScreenTab;
import net.minecraft.client.gui.tab.LoadingTab;
import net.minecraft.client.gui.tab.TabManager;
import net.minecraft.client.gui.tooltip.Tooltip;
import net.minecraft.client.gui.widget.*;
import net.minecraft.client.input.KeyInput;
import net.minecraft.client.resource.language.I18n;
import net.minecraft.entity.EntityType;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.network.packet.c2s.play.ClientStatusC2SPacket;
import net.minecraft.registry.Registries;
import net.minecraft.screen.ScreenTexts;
import net.minecraft.stat.Stat;
import net.minecraft.stat.StatHandler;
import net.minecraft.stat.StatType;
import net.minecraft.stat.Stats;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import org.jspecify.annotations.Nullable;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Set;

public class StatsScreen extends Screen {
	private static Text TITLE_TEXT;
	static Identifier SLOT_TEXTURE;
	static Identifier HEADER_TEXTURE;
	static Identifier SORT_UP_TEXTURE;
	static Identifier SORT_DOWN_TEXTURE;
	private static Text DOWNLOADING_STATS_TEXT;
	static Text NONE_TEXT;
	private static Text GENERAL_BUTTON_TEXT;
	private static Text ITEM_BUTTON_TEXT;
	private static Text MOBS_BUTTON_TEXT;
	protected Screen parent;
	private static int SCREEN_WIDTH;
	public ThreePartsLayoutWidget layout;
	private TabManager tabManager;
	private TabNavigationWidget tabNavigationWidget;
	public StatHandler statHandler;
	private boolean downloadingStats;
	public StatsScreen(Screen parent, StatHandler statHandler) { throw new UnsupportedOperationException(); }
	protected void init() { throw new UnsupportedOperationException(); }
	public void onStatsReady() { throw new UnsupportedOperationException(); }
	private void refreshTab(int tab) { throw new UnsupportedOperationException(); }
	protected void refreshWidgetPositions() { throw new UnsupportedOperationException(); }
	public boolean keyPressed(KeyInput input) { throw new UnsupportedOperationException(); }
	public void render(DrawContext context, int mouseX, int mouseY, float deltaTicks) { throw new UnsupportedOperationException(); }
	protected void renderDarkening(DrawContext context) { throw new UnsupportedOperationException(); }
	public void close() { throw new UnsupportedOperationException(); }
	static String getStatTranslationKey(Stat<Identifier> stat) { throw new UnsupportedOperationException(); }
	class EntityStatsListWidget extends AlwaysSelectedEntryListWidget<StatsScreen.EntityStatsListWidget.Entry> {
		public EntityStatsListWidget(MinecraftClient client) { throw new UnsupportedOperationException(); }
		public int getRowWidth() { throw new UnsupportedOperationException(); }
		protected void drawMenuListBackground(DrawContext context) { throw new UnsupportedOperationException(); }
		protected void drawHeaderAndFooterSeparators(DrawContext context) { throw new UnsupportedOperationException(); }
		class Entry extends AlwaysSelectedEntryListWidget.Entry<StatsScreen.EntityStatsListWidget.Entry> {
			private Text entityTypeName;
			private Text killedText;
			private Text killedByText;
			private boolean killedAny;
			private boolean killedByAny;
			public Entry(EntityType<?> entityType) { throw new UnsupportedOperationException(); }
			public void render(DrawContext context, int mouseX, int mouseY, boolean hovered, float deltaTicks) { throw new UnsupportedOperationException(); }
			public Text getNarration() { throw new UnsupportedOperationException(); }
			public Entry() {}
		}
		public EntityStatsListWidget() {}
	}
	class GeneralStatsListWidget extends AlwaysSelectedEntryListWidget<StatsScreen.GeneralStatsListWidget.Entry> {
		private static int ROW_HEIGHT;
		private static int HEADER_HEIGHT;
		private static int COLOR_WHITE;
		private static int COLOR_GRAY;
		public GeneralStatsListWidget(MinecraftClient client) { throw new UnsupportedOperationException(); }
		public int getRowWidth() { throw new UnsupportedOperationException(); }
		protected void drawMenuListBackground(DrawContext context) { throw new UnsupportedOperationException(); }
		protected void drawHeaderAndFooterSeparators(DrawContext context) { throw new UnsupportedOperationException(); }
		class Entry extends AlwaysSelectedEntryListWidget.Entry<StatsScreen.GeneralStatsListWidget.Entry> {
			private Stat<Identifier> stat;
			private Text displayName;
			public Entry(Stat<Identifier> stat) { throw new UnsupportedOperationException(); }
			private String getFormatted() { throw new UnsupportedOperationException(); }
			public void render(DrawContext context, int mouseX, int mouseY, boolean hovered, float deltaTicks) { throw new UnsupportedOperationException(); }
			public Text getNarration() { throw new UnsupportedOperationException(); }
			public Entry() {}
		}
		public GeneralStatsListWidget() {}
	}
	class ItemStatsListWidget extends ElementListWidget<StatsScreen.ItemStatsListWidget.Entry> {
		private static int ROW_HEIGHT;
		private static int HEADER_HEIGHT;
		private static int SORT_ASCENDING;
		private static int SORT_NONE;
		private static int SORT_DESCENDING;
		private static int INITIAL_LIST_ORDER;
		protected List<StatType<Block>> blockStatTypes;
		protected List<StatType<Item>> itemStatTypes;
		protected Comparator<StatsScreen.ItemStatsListWidget.StatEntry> comparator;
		protected StatType<?> selectedStatType;
		protected int listOrder;
		public ItemStatsListWidget(MinecraftClient client) { throw new UnsupportedOperationException(); }
		protected void drawMenuListBackground(DrawContext context) { throw new UnsupportedOperationException(); }
		int getIconX(int index) { throw new UnsupportedOperationException(); }
		public int getRowWidth() { throw new UnsupportedOperationException(); }
		StatType<?> getStatType(int headerColumn) { throw new UnsupportedOperationException(); }
		int getHeaderIndex(StatType<?> statType) { throw new UnsupportedOperationException(); }
		protected void selectStatType(StatType<?> statType) { throw new UnsupportedOperationException(); }
		protected void sortStats(Comparator<StatsScreen.ItemStatsListWidget.StatEntry> comparator) { throw new UnsupportedOperationException(); }
		private List<StatEntry> getStatEntries() { throw new UnsupportedOperationException(); }
		protected void drawHeaderAndFooterSeparators(DrawContext context) { throw new UnsupportedOperationException(); }
		abstract static class Entry extends ElementListWidget.Entry<StatsScreen.ItemStatsListWidget.Entry> {
		}
		class Header extends StatsScreen.ItemStatsListWidget.Entry {
			private static Identifier BLOCK_MINED_TEXTURE;
			private static Identifier ITEM_BROKEN_TEXTURE;
			private static Identifier ITEM_CRAFTED_TEXTURE;
			private static Identifier ITEM_USED_TEXTURE;
			private static Identifier ITEM_PICKED_UP_TEXTURE;
			private static Identifier ITEM_DROPPED_TEXTURE;
			private StatsScreen.ItemStatsListWidget.Header.HeaderButton blockMinedButton;
			private StatsScreen.ItemStatsListWidget.Header.HeaderButton itemBrokenButton;
			private StatsScreen.ItemStatsListWidget.Header.HeaderButton itemCraftedButton;
			private StatsScreen.ItemStatsListWidget.Header.HeaderButton itemUsedButton;
			private StatsScreen.ItemStatsListWidget.Header.HeaderButton itemPickedUpButton;
			private StatsScreen.ItemStatsListWidget.Header.HeaderButton itemDroppedButton;
			private List<ClickableWidget> buttons;
			public Header() { throw new UnsupportedOperationException(); }
			public void render(DrawContext context, int mouseX, int mouseY, boolean hovered, float deltaTicks) { throw new UnsupportedOperationException(); }
			public List<? extends Element> children() { throw new UnsupportedOperationException(); }
			public List<? extends Selectable> selectableChildren() { throw new UnsupportedOperationException(); }
			class HeaderButton extends TexturedButtonWidget {
				private Identifier texture;
				public HeaderButton(int index, Identifier texture) { throw new UnsupportedOperationException(); }
				public void drawIcon(DrawContext context, int mouseX, int mouseY, float deltaTicks) { throw new UnsupportedOperationException(); }
				public HeaderButton() {}
			}
		}
		class ItemComparator implements Comparator<StatsScreen.ItemStatsListWidget.StatEntry> {
			public int compare(StatEntry first, StatEntry second) { throw new UnsupportedOperationException(); }
		}
		class StatEntry extends StatsScreen.ItemStatsListWidget.Entry {
			private Item item;
			private StatsScreen.ItemStatsListWidget.StatEntry.ItemStackInSlotWidget button;
			private static int COLOR_WHITE;
			private static int COLOR_GRAY;
			public StatEntry(Item item) { throw new UnsupportedOperationException(); }
			protected Item getItem() { throw new UnsupportedOperationException(); }
			public void render(DrawContext context, int mouseX, int mouseY, boolean hovered, float deltaTicks) { throw new UnsupportedOperationException(); }
			protected void render(DrawContext context, Stat<?> stat, int x, int y, boolean white) { throw new UnsupportedOperationException(); }
			public List<? extends Selectable> selectableChildren() { throw new UnsupportedOperationException(); }
			public List<? extends Element> children() { throw new UnsupportedOperationException(); }
			class ItemStackInSlotWidget extends ItemStackWidget {
				public ItemStackInSlotWidget(ItemStack stack) { throw new UnsupportedOperationException(); }
				protected void renderWidget(DrawContext context, int mouseX, int mouseY, float deltaTicks) { throw new UnsupportedOperationException(); }
				protected void renderTooltip(DrawContext context, int mouseX, int mouseY) { throw new UnsupportedOperationException(); }
				public ItemStackInSlotWidget() {}
			}
			public StatEntry() {}
		}
		public ItemStatsListWidget() {}
	}
	class StatsTab extends GridScreenTab {
		protected EntryListWidget<?> widget;
		public StatsTab(Text title, EntryListWidget<?> widget) { throw new UnsupportedOperationException(); }
		public void refreshGrid(ScreenRect tabArea) { throw new UnsupportedOperationException(); }
		public StatsTab() {}
	}
	public StatsScreen() {}
}
