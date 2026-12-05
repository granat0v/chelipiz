package net.minecraft.inventory;

import net.minecraft.block.entity.BlockEntity;
import net.minecraft.entity.ContainerUser;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Clearable;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import org.jspecify.annotations.Nullable;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.function.Predicate;

public interface Inventory extends Clearable, StackReferenceGetter, Iterable<ItemStack> {
	public static final float DEFAULT_MAX_INTERACTION_RANGE = 0f;
	int size();
	boolean isEmpty();
	ItemStack getStack(int slot);
	ItemStack removeStack(int slot, int amount);
	ItemStack removeStack(int slot);
	void setStack(int slot, ItemStack stack);
	default int getMaxCountPerStack() { throw new UnsupportedOperationException(); }
	default int getMaxCount(ItemStack stack) { throw new UnsupportedOperationException(); }
	void markDirty();
	boolean canPlayerUse(PlayerEntity player);
	default void onOpen(ContainerUser user) { throw new UnsupportedOperationException(); }
	default void onClose(ContainerUser user) { throw new UnsupportedOperationException(); }
	default List<ContainerUser> getViewingUsers() { throw new UnsupportedOperationException(); }
	default boolean isValid(int slot, ItemStack stack) { throw new UnsupportedOperationException(); }
	default boolean canTransferTo(Inventory hopperInventory, int slot, ItemStack stack) { throw new UnsupportedOperationException(); }
	default int count(Item item) { throw new UnsupportedOperationException(); }
	default boolean containsAny(Set<Item> items) { throw new UnsupportedOperationException(); }
	default boolean containsAny(Predicate<ItemStack> predicate) { throw new UnsupportedOperationException(); }
	static boolean canPlayerUse(BlockEntity blockEntity, PlayerEntity player) { throw new UnsupportedOperationException(); }
	static boolean canPlayerUse(BlockEntity blockEntity, PlayerEntity player, float range) { throw new UnsupportedOperationException(); }
	default StackReference getStackReference(int slot) { throw new UnsupportedOperationException(); }
	default java.util.Iterator<ItemStack> iterator() { throw new UnsupportedOperationException(); }
	class Iterator implements java.util.Iterator<ItemStack> {
		private Inventory inventory;
		private int index;
		private int size;
		public Iterator(Inventory inventory) { throw new UnsupportedOperationException(); }
		public boolean hasNext() { throw new UnsupportedOperationException(); }
		public ItemStack next() { throw new UnsupportedOperationException(); }
		public Iterator() {}
	}
}
