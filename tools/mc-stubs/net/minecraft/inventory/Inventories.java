package net.minecraft.inventory;

import net.minecraft.item.ItemStack;
import net.minecraft.storage.ReadView;
import net.minecraft.storage.WriteView;
import net.minecraft.util.collection.DefaultedList;
import java.util.List;
import java.util.function.Predicate;

public class Inventories {
	public static String ITEMS_NBT_KEY;
	public static ItemStack splitStack(List<ItemStack> stacks, int slot, int amount) { throw new UnsupportedOperationException(); }
	public static ItemStack removeStack(List<ItemStack> stacks, int slot) { throw new UnsupportedOperationException(); }
	public static void writeData(WriteView view, DefaultedList<ItemStack> stacks) { throw new UnsupportedOperationException(); }
	public static void writeData(WriteView view, DefaultedList<ItemStack> stacks, boolean setIfEmpty) { throw new UnsupportedOperationException(); }
	public static void readData(ReadView view, DefaultedList<ItemStack> stacks) { throw new UnsupportedOperationException(); }
	public static int remove(Inventory inventory, Predicate<ItemStack> shouldRemove, int maxCount, boolean dryRun) { throw new UnsupportedOperationException(); }
	public static int remove(ItemStack stack, Predicate<ItemStack> shouldRemove, int maxCount, boolean dryRun) { throw new UnsupportedOperationException(); }
}
