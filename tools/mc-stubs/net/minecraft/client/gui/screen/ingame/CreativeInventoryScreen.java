package net.minecraft.client.gui.screen.ingame;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.Lists;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.fabricmc.fabric.api.client.itemgroup.v1.FabricCreativeInventoryScreen;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.cursor.StandardCursors;
import net.minecraft.client.gui.widget.TextFieldWidget;
import net.minecraft.client.input.CharInput;
import net.minecraft.client.input.KeyInput;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.option.HotbarStorage;
import net.minecraft.client.option.HotbarStorageEntry;
import net.minecraft.client.search.SearchManager;
import net.minecraft.client.search.SearchProvider;
import net.minecraft.client.util.InputUtil;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.inventory.Inventory;
import net.minecraft.inventory.SimpleInventory;
import net.minecraft.item.*;
import net.minecraft.item.tooltip.TooltipType;
import net.minecraft.registry.DynamicRegistryManager;
import net.minecraft.registry.Registries;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.registry.entry.RegistryEntryList;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.resource.featuretoggle.FeatureSet;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.screen.ScreenTexts;
import net.minecraft.screen.slot.Slot;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import net.minecraft.util.Identifier;
import net.minecraft.util.Unit;
import net.minecraft.util.collection.DefaultedList;
import net.minecraft.util.math.MathHelper;
import org.jspecify.annotations.Nullable;
import java.util.*;
import java.util.function.Predicate;

public class CreativeInventoryScreen extends HandledScreen<CreativeInventoryScreen.CreativeScreenHandler> implements FabricCreativeInventoryScreen {
	private static Identifier SCROLLER_TEXTURE;
	private static Identifier SCROLLER_DISABLED_TEXTURE;
	private static Identifier[] TAB_TOP_UNSELECTED_TEXTURES;
	private static Identifier[] TAB_TOP_SELECTED_TEXTURES;
	private static Identifier[] TAB_BOTTOM_UNSELECTED_TEXTURES;
	private static Identifier[] TAB_BOTTOM_SELECTED_TEXTURES;
	private static int ROWS_COUNT;
	private static int COLUMNS_COUNT;
	private static int TAB_WIDTH;
	private static int TAB_HEIGHT;
	private static int SCROLLBAR_WIDTH;
	private static int SCROLLBAR_HEIGHT;
	private static int SCROLLBAR_AREA_X_OFFSET;
	private static int SCROLLBAR_AREA_Y_OFFSET;
	private static int SCROLLBAR_AREA_HEIGHT;
	private static int SCROLLBAR_AREA_WIDTH;
	private static int SCROLL_DRAG_HALF_HANDLE;
	private static int SCROLL_DRAG_FULL_HANDLE;
	private static int SLOT_SIZE;
	private static int INVENTORY_SLOT_GRID_X;
	private static int INVENTORY_SLOT_GRID_Y;
	private static int INVENTORY_HOTBAR_Y;
	private static int INVENTORY_ARMOR_COLUMN_X;
	private static int INVENTORY_ARMOR_COLUMN_STEP;
	private static int INVENTORY_ARMOR_ROW_STEP;
	private static int INVENTORY_ARMOR_ROW_Y;
	private static int INVENTORY_OFFHAND_SLOT;
	private static int INVENTORY_OFFHAND_X;
	private static int INVENTORY_OFFHAND_Y;
	private static int DELETE_SLOT_X;
	private static int DELETE_SLOT_Y;
	private static int ENTITY_LEFT;
	private static int ENTITY_TOP;
	private static int ENTITY_RIGHT;
	private static int ENTITY_BOTTOM;
	private static int ENTITY_SCALE;
	private static float ENTITY_Y_OFFSET;
	private static int TAB_ICON_X_OFFSET;
	private static int TAB_ICON_Y_OFFSET;
	private static int TAB_TOOLTIP_INNER_X;
	private static int TAB_TOOLTIP_INNER_Y;
	private static int TAB_TOOLTIP_WIDTH;
	private static int TAB_TOOLTIP_HEIGHT;
	private static int TAB_COLUMN_WIDTH;
	private static int SEARCH_BOX_X_OFFSET;
	private static int SEARCH_BOX_Y_OFFSET;
	private static int SEARCH_BOX_WIDTH;
	private static int SEARCH_BOX_HEIGHT;
	private static int SEARCH_BOX_MAX_LENGTH;
	private static int ITEMS_PER_PAGE;
	private static int TEXT_COLOR_TITLE;
	static SimpleInventory INVENTORY;
	private static Text DELETE_ITEM_SLOT_TEXT;
	public static ItemGroup selectedTab;
	private float scrollPosition;
	private boolean scrolling;
	private TextFieldWidget searchBox;
	private List<Slot> slots;
	private Slot deleteItemSlot;
	private CreativeInventoryListener listener;
	private boolean ignoreTypedCharacter;
	private boolean lastClickOutsideBounds;
	private Set<TagKey<Item>> searchResultTags;
	private boolean operatorTabEnabled;
	private StatusEffectsDisplay statusEffectsDisplay;
	public CreativeInventoryScreen(ClientPlayerEntity player, FeatureSet enabledFeatures, boolean operatorTabEnabled) { throw new UnsupportedOperationException(); }
	private boolean shouldShowOperatorTab(PlayerEntity player) { throw new UnsupportedOperationException(); }
	private void updateDisplayParameters(FeatureSet enabledFeatures, boolean showOperatorTab, RegistryWrapper.WrapperLookup registries) { throw new UnsupportedOperationException(); }
	private boolean populateDisplay(SearchManager searchManager, FeatureSet enabledFeatures, boolean showOperatorTab, RegistryWrapper.WrapperLookup registries) { throw new UnsupportedOperationException(); }
	private void refreshSelectedTab(Collection<ItemStack> displayStacks) { throw new UnsupportedOperationException(); }
	public void handledScreenTick() { throw new UnsupportedOperationException(); }
	protected void onMouseClick(Slot slot, int slotId, int button, SlotActionType actionType) { throw new UnsupportedOperationException(); }
	private boolean isCreativeInventorySlot(Slot slot) { throw new UnsupportedOperationException(); }
	protected void init() { throw new UnsupportedOperationException(); }
	public void resize(int width, int height) { throw new UnsupportedOperationException(); }
	public void removed() { throw new UnsupportedOperationException(); }
	public boolean charTyped(CharInput input) { throw new UnsupportedOperationException(); }
	public boolean keyPressed(KeyInput input) { throw new UnsupportedOperationException(); }
	public boolean keyReleased(KeyInput input) { throw new UnsupportedOperationException(); }
	private void search() { throw new UnsupportedOperationException(); }
	private void searchForTags(String id) { throw new UnsupportedOperationException(); }
	protected void drawForeground(DrawContext context, int mouseX, int mouseY) { throw new UnsupportedOperationException(); }
	public boolean mouseClicked(Click click, boolean doubled) { throw new UnsupportedOperationException(); }
	public boolean mouseReleased(Click click) { throw new UnsupportedOperationException(); }
	private boolean hasScrollbar() { throw new UnsupportedOperationException(); }
	private void setSelectedTab(ItemGroup group) { throw new UnsupportedOperationException(); }
	public boolean mouseScrolled(double mouseX, double mouseY, double horizontalAmount, double verticalAmount) { throw new UnsupportedOperationException(); }
	protected boolean isClickOutsideBounds(double mouseX, double mouseY, int left, int top) { throw new UnsupportedOperationException(); }
	protected boolean isClickInScrollbar(double mouseX, double mouseY) { throw new UnsupportedOperationException(); }
	public boolean mouseDragged(Click click, double offsetX, double offsetY) { throw new UnsupportedOperationException(); }
	public void render(DrawContext context, int mouseX, int mouseY, float deltaTicks) { throw new UnsupportedOperationException(); }
	public boolean showsStatusEffects() { throw new UnsupportedOperationException(); }
	public List<Text> getTooltipFromItem(ItemStack stack) { throw new UnsupportedOperationException(); }
	protected void drawBackground(DrawContext context, float deltaTicks, int mouseX, int mouseY) { throw new UnsupportedOperationException(); }
	private int getTabX(ItemGroup group) { throw new UnsupportedOperationException(); }
	private int getTabY(ItemGroup group) { throw new UnsupportedOperationException(); }
	protected boolean isClickInTab(ItemGroup group, double mouseX, double mouseY) { throw new UnsupportedOperationException(); }
	protected boolean renderTabTooltipIfHovered(DrawContext context, ItemGroup group, int mouseX, int mouseY) { throw new UnsupportedOperationException(); }
	protected void renderTabIcon(DrawContext context, int mouseX, int mouseY, ItemGroup tab) { throw new UnsupportedOperationException(); }
	public boolean isInventoryTabSelected() { throw new UnsupportedOperationException(); }
	public static void onHotbarKeyPress(MinecraftClient client, int index, boolean restore, boolean save) { throw new UnsupportedOperationException(); }
	public static class CreativeScreenHandler extends ScreenHandler {
		public DefaultedList<ItemStack> itemList;
		private ScreenHandler parent;
		public CreativeScreenHandler(PlayerEntity player) { throw new UnsupportedOperationException(); }
		public boolean canUse(PlayerEntity player) { throw new UnsupportedOperationException(); }
		protected int getOverflowRows() { throw new UnsupportedOperationException(); }
		protected int getRow(float scroll) { throw new UnsupportedOperationException(); }
		protected float getScrollPosition(int row) { throw new UnsupportedOperationException(); }
		protected float getScrollPosition(float current, double amount) { throw new UnsupportedOperationException(); }
		public void scrollItems(float position) { throw new UnsupportedOperationException(); }
		public boolean shouldShowScrollbar() { throw new UnsupportedOperationException(); }
		public ItemStack quickMove(PlayerEntity player, int slot) { throw new UnsupportedOperationException(); }
		public boolean canInsertIntoSlot(ItemStack stack, Slot slot) { throw new UnsupportedOperationException(); }
		public boolean canInsertIntoSlot(Slot slot) { throw new UnsupportedOperationException(); }
		public ItemStack getCursorStack() { throw new UnsupportedOperationException(); }
		public void setCursorStack(ItemStack stack) { throw new UnsupportedOperationException(); }
		public CreativeScreenHandler() {}
	}
	static class CreativeSlot extends Slot {
		public Slot slot;
		public CreativeSlot(Slot slot, int invSlot, int x, int y) { throw new UnsupportedOperationException(); }
		public void onTakeItem(PlayerEntity player, ItemStack stack) { throw new UnsupportedOperationException(); }
		public boolean canInsert(ItemStack stack) { throw new UnsupportedOperationException(); }
		public ItemStack getStack() { throw new UnsupportedOperationException(); }
		public boolean hasStack() { throw new UnsupportedOperationException(); }
		public void setStack(ItemStack stack, ItemStack previousStack) { throw new UnsupportedOperationException(); }
		public void setStackNoCallbacks(ItemStack stack) { throw new UnsupportedOperationException(); }
		public void markDirty() { throw new UnsupportedOperationException(); }
		public int getMaxItemCount() { throw new UnsupportedOperationException(); }
		public int getMaxItemCount(ItemStack stack) { throw new UnsupportedOperationException(); }
		public Identifier getBackgroundSprite() { throw new UnsupportedOperationException(); }
		public ItemStack takeStack(int amount) { throw new UnsupportedOperationException(); }
		public boolean isEnabled() { throw new UnsupportedOperationException(); }
		public boolean canTakeItems(PlayerEntity playerEntity) { throw new UnsupportedOperationException(); }
		public CreativeSlot() {}
	}
	static class LockableSlot extends Slot {
		public LockableSlot(Inventory inventory, int index, int x, int y) { throw new UnsupportedOperationException(); }
		public boolean canTakeItems(PlayerEntity playerEntity) { throw new UnsupportedOperationException(); }
		public LockableSlot() {}
	}
	public CreativeInventoryScreen() {}
}
