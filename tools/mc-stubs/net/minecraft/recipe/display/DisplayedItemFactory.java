package net.minecraft.recipe.display;

import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.entry.RegistryEntry;
import java.util.List;

public interface DisplayedItemFactory<T> {
	interface FromRemainder<T> extends DisplayedItemFactory<T> {
		T toDisplayed(T input, List<T> remainders);
	}
	interface FromStack<T> extends DisplayedItemFactory<T> {
		default T toDisplayed(RegistryEntry<Item> item) { throw new UnsupportedOperationException(); }
		default T toDisplayed(Item item) { throw new UnsupportedOperationException(); }
		T toDisplayed(ItemStack stack);
	}
}
