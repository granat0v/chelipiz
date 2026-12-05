package net.minecraft.entity.player;

import it.unimi.dsi.fastutil.ints.Int2ObjectArrayMap;
import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.entity.EntityEquipment;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.inventory.Inventories;
import net.minecraft.inventory.Inventory;
import net.minecraft.inventory.StackWithSlot;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.network.packet.s2c.play.SetPlayerInventoryS2CPacket;
import net.minecraft.recipe.RecipeFinder;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.storage.ReadView;
import net.minecraft.storage.WriteView;
import net.minecraft.text.Text;
import net.minecraft.util.Nameable;
import net.minecraft.util.collection.DefaultedList;
import net.minecraft.util.crash.CrashException;
import net.minecraft.util.crash.CrashReport;
import net.minecraft.util.crash.CrashReportSection;
import java.util.Map;
import java.util.function.Predicate;

public class PlayerInventory implements Inventory, Nameable {
	public static int ITEM_USAGE_COOLDOWN;
	public static int MAIN_SIZE;
	public static int HOTBAR_SIZE;
	public static int OFF_HAND_SLOT;
	public static int BODY_SLOT;
	public static int SADDLE_SLOT;
	public static int NOT_FOUND;
	public static Int2ObjectMap<EquipmentSlot> EQUIPMENT_SLOTS;
	private static Text NAME;
	private DefaultedList<ItemStack> main;
	private int selectedSlot;
	public PlayerEntity player;
	private EntityEquipment equipment;
	private int changeCount;
	public PlayerInventory(PlayerEntity player, EntityEquipment equipment) { throw new UnsupportedOperationException(); }
	public int getSelectedSlot() { throw new UnsupportedOperationException(); }
	public void setSelectedSlot(int slot) { throw new UnsupportedOperationException(); }
	public ItemStack getSelectedStack() { throw new UnsupportedOperationException(); }
	public ItemStack setSelectedStack(ItemStack stack) { throw new UnsupportedOperationException(); }
	public static int getHotbarSize() { throw new UnsupportedOperationException(); }
	public DefaultedList<ItemStack> getMainStacks() { throw new UnsupportedOperationException(); }
	private boolean canStackAddMore(ItemStack existingStack, ItemStack stack) { throw new UnsupportedOperationException(); }
	public int getEmptySlot() { throw new UnsupportedOperationException(); }
	public void swapStackWithHotbar(ItemStack stack) { throw new UnsupportedOperationException(); }
	public void swapSlotWithHotbar(int slot) { throw new UnsupportedOperationException(); }
	public static boolean isValidHotbarIndex(int slot) { throw new UnsupportedOperationException(); }
	public int getSlotWithStack(ItemStack stack) { throw new UnsupportedOperationException(); }
	public static boolean usableWhenFillingSlot(ItemStack stack) { throw new UnsupportedOperationException(); }
	public int getMatchingSlot(RegistryEntry<Item> item, ItemStack stack) { throw new UnsupportedOperationException(); }
	public int getSwappableHotbarSlot() { throw new UnsupportedOperationException(); }
	public int remove(Predicate<ItemStack> shouldRemove, int maxCount, Inventory craftingInventory) { throw new UnsupportedOperationException(); }
	private int addStack(ItemStack stack) { throw new UnsupportedOperationException(); }
	private int addStack(int slot, ItemStack stack) { throw new UnsupportedOperationException(); }
	public int getOccupiedSlotWithRoomForStack(ItemStack stack) { throw new UnsupportedOperationException(); }
	public void updateItems() { throw new UnsupportedOperationException(); }
	public boolean insertStack(ItemStack stack) { throw new UnsupportedOperationException(); }
	public boolean insertStack(int slot, ItemStack stack) { throw new UnsupportedOperationException(); }
	public void offerOrDrop(ItemStack stack) { throw new UnsupportedOperationException(); }
	public void offer(ItemStack stack, boolean notifiesClient) { throw new UnsupportedOperationException(); }
	public SetPlayerInventoryS2CPacket createSlotSetPacket(int slot) { throw new UnsupportedOperationException(); }
	public ItemStack removeStack(int slot, int amount) { throw new UnsupportedOperationException(); }
	public void removeOne(ItemStack stack) { throw new UnsupportedOperationException(); }
	public ItemStack removeStack(int slot) { throw new UnsupportedOperationException(); }
	public void setStack(int slot, ItemStack stack) { throw new UnsupportedOperationException(); }
	public void writeData(WriteView.ListAppender<StackWithSlot> list) { throw new UnsupportedOperationException(); }
	public void readData(ReadView.TypedListReadView<StackWithSlot> list) { throw new UnsupportedOperationException(); }
	public int size() { throw new UnsupportedOperationException(); }
	public boolean isEmpty() { throw new UnsupportedOperationException(); }
	public ItemStack getStack(int slot) { throw new UnsupportedOperationException(); }
	public Text getName() { throw new UnsupportedOperationException(); }
	public void dropAll() { throw new UnsupportedOperationException(); }
	public void markDirty() { throw new UnsupportedOperationException(); }
	public int getChangeCount() { throw new UnsupportedOperationException(); }
	public boolean canPlayerUse(PlayerEntity player) { throw new UnsupportedOperationException(); }
	public boolean contains(ItemStack stack) { throw new UnsupportedOperationException(); }
	public boolean contains(TagKey<Item> tag) { throw new UnsupportedOperationException(); }
	public boolean contains(Predicate<ItemStack> predicate) { throw new UnsupportedOperationException(); }
	public void clone(PlayerInventory other) { throw new UnsupportedOperationException(); }
	public void clear() { throw new UnsupportedOperationException(); }
	public void populateRecipeFinder(RecipeFinder finder) { throw new UnsupportedOperationException(); }
	public ItemStack dropSelectedItem(boolean entireStack) { throw new UnsupportedOperationException(); }
	public PlayerInventory() {}
}
