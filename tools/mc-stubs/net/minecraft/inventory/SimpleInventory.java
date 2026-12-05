package net.minecraft.inventory;

import com.google.common.collect.Lists;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.recipe.RecipeFinder;
import net.minecraft.recipe.RecipeInputProvider;
import net.minecraft.storage.ReadView;
import net.minecraft.storage.WriteView;
import net.minecraft.util.collection.DefaultedList;
import org.jspecify.annotations.Nullable;
import java.util.List;
import java.util.stream.Collectors;

public class SimpleInventory implements Inventory, RecipeInputProvider {
	private int size;
	public DefaultedList<ItemStack> heldStacks;
	private List<InventoryChangedListener> listeners;
	public SimpleInventory(int size) { throw new UnsupportedOperationException(); }
	public SimpleInventory(ItemStack... items) { throw new UnsupportedOperationException(); }
	public void addListener(InventoryChangedListener listener) { throw new UnsupportedOperationException(); }
	public void removeListener(InventoryChangedListener listener) { throw new UnsupportedOperationException(); }
	public ItemStack getStack(int slot) { throw new UnsupportedOperationException(); }
	public List<ItemStack> clearToList() { throw new UnsupportedOperationException(); }
	public ItemStack removeStack(int slot, int amount) { throw new UnsupportedOperationException(); }
	public ItemStack removeItem(Item item, int count) { throw new UnsupportedOperationException(); }
	public ItemStack addStack(ItemStack stack) { throw new UnsupportedOperationException(); }
	public boolean canInsert(ItemStack stack) { throw new UnsupportedOperationException(); }
	public ItemStack removeStack(int slot) { throw new UnsupportedOperationException(); }
	public void setStack(int slot, ItemStack stack) { throw new UnsupportedOperationException(); }
	public int size() { throw new UnsupportedOperationException(); }
	public boolean isEmpty() { throw new UnsupportedOperationException(); }
	public void markDirty() { throw new UnsupportedOperationException(); }
	public boolean canPlayerUse(PlayerEntity player) { throw new UnsupportedOperationException(); }
	public void clear() { throw new UnsupportedOperationException(); }
	public void provideRecipeInputs(RecipeFinder finder) { throw new UnsupportedOperationException(); }
	public String toString() { throw new UnsupportedOperationException(); }
	public void readDataList(ReadView.TypedListReadView<ItemStack> list) { throw new UnsupportedOperationException(); }
	public void toDataList(WriteView.ListAppender<ItemStack> list) { throw new UnsupportedOperationException(); }
	public DefaultedList<ItemStack> getHeldStacks() { throw new UnsupportedOperationException(); }
	private void addToNewSlot(ItemStack stack) { throw new UnsupportedOperationException(); }
	private void addToExistingSlot(ItemStack stack) { throw new UnsupportedOperationException(); }
	private void transfer(ItemStack source, ItemStack target) { throw new UnsupportedOperationException(); }
	public SimpleInventory() {}
}
