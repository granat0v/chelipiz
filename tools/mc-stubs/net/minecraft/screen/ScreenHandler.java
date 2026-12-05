package net.minecraft.screen;

import com.google.common.base.Suppliers;
import com.google.common.collect.HashBasedTable;
import com.google.common.collect.Lists;
import com.google.common.collect.Sets;
import com.google.common.collect.Table;
import com.mojang.logging.LogUtils;
import it.unimi.dsi.fastutil.ints.IntArrayList;
import it.unimi.dsi.fastutil.ints.IntList;
import net.minecraft.block.Block;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.inventory.Inventory;
import net.minecraft.inventory.StackReference;
import net.minecraft.item.BundleItem;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;
import net.minecraft.resource.featuretoggle.FeatureSet;
import net.minecraft.screen.slot.Slot;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.screen.sync.ItemStackHash;
import net.minecraft.screen.sync.TrackedSlot;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.util.ClickType;
import net.minecraft.util.collection.DefaultedList;
import net.minecraft.util.crash.CrashException;
import net.minecraft.util.crash.CrashReport;
import net.minecraft.util.crash.CrashReportSection;
import net.minecraft.util.math.MathHelper;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.OptionalInt;
import java.util.Set;
import java.util.function.Supplier;

public abstract class ScreenHandler {
	private static Logger LOGGER;
	public static int EMPTY_SPACE_SLOT_INDEX;
	public static int CLICK_TYPE_LEFT;
	public static int CLICK_TYPE_RIGHT;
	public static int CLICK_TYPE_MIDDLE;
	public static int CLICK_MODE_NORMAL;
	public static int CLICK_MODE_QUICK_MOVE;
	public static int CLICK_MODE_QUICK_CRAFT;
	public static int MAX_STACK_SIZE;
	public static int PLAYER_INVENTORY_START;
	public static int PLAYER_HOTBAR_START;
	private static int MAX_REVISION;
	private static int PLAYER_INVENTORY_ROWS;
	private static int PLAYER_INVENTORY_COLS;
	private static int HOTBAR_Y_OFFSET;
	private static int MAX_COMPARATOR_LEVEL;
	private DefaultedList<ItemStack> trackedStacks;
	public DefaultedList<Slot> slots;
	private List<Property> properties;
	private ItemStack cursorStack;
	private DefaultedList<TrackedSlot> trackedSlots;
	private IntList trackedPropertyValues;
	private TrackedSlot trackedCursorSlot;
	private int revision;
	private ScreenHandlerType<?> type;
	public int syncId;
	private int quickCraftButton;
	private int quickCraftStage;
	private Set<Slot> quickCraftSlots;
	private List<ScreenHandlerListener> listeners;
	private ScreenHandlerSyncHandler syncHandler;
	private boolean disableSync;
	public ScreenHandler(ScreenHandlerType<?> type, int syncId) { throw new UnsupportedOperationException(); }
	protected void addPlayerHotbarSlots(Inventory playerInventory, int left, int y) { throw new UnsupportedOperationException(); }
	protected void addPlayerInventorySlots(Inventory playerInventory, int left, int top) { throw new UnsupportedOperationException(); }
	protected void addPlayerSlots(Inventory playerInventory, int left, int top) { throw new UnsupportedOperationException(); }
	protected static boolean canUse(ScreenHandlerContext context, PlayerEntity player, Block block) { throw new UnsupportedOperationException(); }
	public ScreenHandlerType<?> getType() { throw new UnsupportedOperationException(); }
	protected static void checkSize(Inventory inventory, int expectedSize) { throw new UnsupportedOperationException(); }
	protected static void checkDataCount(PropertyDelegate data, int expectedCount) { throw new UnsupportedOperationException(); }
	public boolean isValid(int slot) { throw new UnsupportedOperationException(); }
	protected Slot addSlot(Slot slot) { throw new UnsupportedOperationException(); }
	protected Property addProperty(Property property) { throw new UnsupportedOperationException(); }
	protected void addProperties(PropertyDelegate propertyDelegate) { throw new UnsupportedOperationException(); }
	public void addListener(ScreenHandlerListener listener) { throw new UnsupportedOperationException(); }
	public void updateSyncHandler(ScreenHandlerSyncHandler handler) { throw new UnsupportedOperationException(); }
	public void syncState() { throw new UnsupportedOperationException(); }
	public void removeListener(ScreenHandlerListener listener) { throw new UnsupportedOperationException(); }
	public DefaultedList<ItemStack> getStacks() { throw new UnsupportedOperationException(); }
	public void sendContentUpdates() { throw new UnsupportedOperationException(); }
	public void updateToClient() { throw new UnsupportedOperationException(); }
	private void notifyPropertyUpdate(int index, int value) { throw new UnsupportedOperationException(); }
	private void updateTrackedSlot(int slot, ItemStack stack, Supplier<ItemStack> copySupplier) { throw new UnsupportedOperationException(); }
	private void checkSlotUpdates(int slot, ItemStack stack, Supplier<ItemStack> copySupplier) { throw new UnsupportedOperationException(); }
	private void checkPropertyUpdates(int id, int value) { throw new UnsupportedOperationException(); }
	private void checkCursorStackUpdates() { throw new UnsupportedOperationException(); }
	public void setReceivedStack(int slot, ItemStack stack) { throw new UnsupportedOperationException(); }
	public void setReceivedHash(int slot, ItemStackHash hash) { throw new UnsupportedOperationException(); }
	public void setReceivedCursorHash(ItemStackHash cursorStackHash) { throw new UnsupportedOperationException(); }
	public boolean onButtonClick(PlayerEntity player, int id) { throw new UnsupportedOperationException(); }
	public Slot getSlot(int index) { throw new UnsupportedOperationException(); }
	public abstract ItemStack quickMove(PlayerEntity player, int slot);
	public void selectBundleStack(int slot, int selectedStack) { throw new UnsupportedOperationException(); }
	public void onSlotClick(int slotIndex, int button, SlotActionType actionType, PlayerEntity player) { throw new UnsupportedOperationException(); }
	private void internalOnSlotClick(int slotIndex, int button, SlotActionType actionType, PlayerEntity player) { throw new UnsupportedOperationException(); }
	private void handleQuickCraft(int slotIndex, int button, PlayerEntity player) { throw new UnsupportedOperationException(); }
	private void handlePickupOrQuickMove(int slotIndex, int button, SlotActionType actionType, PlayerEntity player) { throw new UnsupportedOperationException(); }
	private void handleSwap(int slotIndex, int button, PlayerEntity player, PlayerInventory playerInventory) { throw new UnsupportedOperationException(); }
	private void handleClone(int slotIndex) { throw new UnsupportedOperationException(); }
	private void handleThrow(int slotIndex, int button, PlayerEntity player) { throw new UnsupportedOperationException(); }
	private void handlePickupAll(int slotIndex, int button, PlayerEntity player) { throw new UnsupportedOperationException(); }
	private boolean handleSlotClick(PlayerEntity player, ClickType clickType, Slot slot, ItemStack stack, ItemStack cursorStack) { throw new UnsupportedOperationException(); }
	private StackReference getCursorStackReference() { throw new UnsupportedOperationException(); }
	public boolean canInsertIntoSlot(ItemStack stack, Slot slot) { throw new UnsupportedOperationException(); }
	public void onClosed(PlayerEntity player) { throw new UnsupportedOperationException(); }
	private static void offerOrDropStack(PlayerEntity player, ItemStack stack) { throw new UnsupportedOperationException(); }
	protected void dropInventory(PlayerEntity player, Inventory inventory) { throw new UnsupportedOperationException(); }
	public void onContentChanged(Inventory inventory) { throw new UnsupportedOperationException(); }
	public void setStackInSlot(int slot, int revision, ItemStack stack) { throw new UnsupportedOperationException(); }
	public void updateSlotStacks(int revision, List<ItemStack> stacks, ItemStack cursorStack) { throw new UnsupportedOperationException(); }
	public void setProperty(int id, int value) { throw new UnsupportedOperationException(); }
	public abstract boolean canUse(PlayerEntity player);
	protected boolean insertItem(ItemStack stack, int startIndex, int endIndex, boolean fromLast) { throw new UnsupportedOperationException(); }
	public static int unpackQuickCraftButton(int quickCraftData) { throw new UnsupportedOperationException(); }
	public static int unpackQuickCraftStage(int quickCraftData) { throw new UnsupportedOperationException(); }
	public static int packQuickCraftData(int quickCraftStage, int buttonId) { throw new UnsupportedOperationException(); }
	public static boolean shouldQuickCraftContinue(int stage, PlayerEntity player) { throw new UnsupportedOperationException(); }
	protected void endQuickCraft() { throw new UnsupportedOperationException(); }
	public static boolean canInsertItemIntoSlot(Slot slot, ItemStack stack, boolean allowOverflow) { throw new UnsupportedOperationException(); }
	public static int calculateStackSize(Set<Slot> slots, int mode, ItemStack stack) { throw new UnsupportedOperationException(); }
	public boolean canInsertIntoSlot(Slot slot) { throw new UnsupportedOperationException(); }
	public static int calculateComparatorOutput(BlockEntity entity) { throw new UnsupportedOperationException(); }
	public static int calculateComparatorOutput(Inventory inventory) { throw new UnsupportedOperationException(); }
	public void setCursorStack(ItemStack stack) { throw new UnsupportedOperationException(); }
	public ItemStack getCursorStack() { throw new UnsupportedOperationException(); }
	public void disableSyncing() { throw new UnsupportedOperationException(); }
	public void enableSyncing() { throw new UnsupportedOperationException(); }
	public void copySharedSlots(ScreenHandler handler) { throw new UnsupportedOperationException(); }
	public OptionalInt getSlotIndex(Inventory inventory, int index) { throw new UnsupportedOperationException(); }
	public int getRevision() { throw new UnsupportedOperationException(); }
	public int nextRevision() { throw new UnsupportedOperationException(); }
	public ScreenHandler() {}
}
