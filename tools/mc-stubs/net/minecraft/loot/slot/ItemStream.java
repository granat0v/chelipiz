package net.minecraft.loot.slot;

import net.minecraft.inventory.StackReference;
import net.minecraft.item.ItemStack;
import java.util.Collection;
import java.util.List;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Stream;

public interface ItemStream {
	public static final ItemStream EMPTY = null;
	Stream<ItemStack> itemCopies();
	default ItemStream filter(Predicate<ItemStack> predicate) { throw new UnsupportedOperationException(); }
	default ItemStream map(Function<ItemStack, ? extends ItemStream> function) { throw new UnsupportedOperationException(); }
	default ItemStream limit(int count) { throw new UnsupportedOperationException(); }
	static ItemStream of(StackReference stackReference) { throw new UnsupportedOperationException(); }
	static ItemStream of(Collection<? extends StackReference> stackReferences) { throw new UnsupportedOperationException(); }
	static ItemStream concat(ItemStream first, ItemStream second) { throw new UnsupportedOperationException(); }
	static ItemStream concat(List<? extends ItemStream> streams) { throw new UnsupportedOperationException(); }
	record Filter(ItemStream slots, Predicate<ItemStack> filter) implements ItemStream {
		public Stream<ItemStack> itemCopies() { throw new UnsupportedOperationException(); }
		public ItemStream filter(Predicate<ItemStack> predicate) { throw new UnsupportedOperationException(); }
	}
	record Limit(ItemStream slots, int limit) implements ItemStream {
		public Stream<ItemStack> itemCopies() { throw new UnsupportedOperationException(); }
		public ItemStream limit(int count) { throw new UnsupportedOperationException(); }
	}
	record Map(ItemStream slots, Function<ItemStack, ? extends ItemStream> mapper) implements ItemStream {
		public Stream<ItemStack> itemCopies() { throw new UnsupportedOperationException(); }
	}
}
