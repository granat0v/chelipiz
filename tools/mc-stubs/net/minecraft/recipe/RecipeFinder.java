package net.minecraft.recipe;

import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.entry.RegistryEntry;
import org.jspecify.annotations.Nullable;
import java.util.List;

public class RecipeFinder {
	private RecipeMatcher<RegistryEntry<Item>> recipeMatcher;
	public void addInputIfUsable(ItemStack item) { throw new UnsupportedOperationException(); }
	public void addInput(ItemStack item) { throw new UnsupportedOperationException(); }
	public void addInput(ItemStack item, int maxCount) { throw new UnsupportedOperationException(); }
	public boolean isCraftable(Recipe<?> recipe, RecipeMatcher.ItemCallback<RegistryEntry<Item>> itemCallback) { throw new UnsupportedOperationException(); }
	public boolean isCraftable(Recipe<?> recipe, int quantity, RecipeMatcher.ItemCallback<RegistryEntry<Item>> itemCallback) { throw new UnsupportedOperationException(); }
	public boolean isCraftable(List<? extends RecipeMatcher.RawIngredient<RegistryEntry<Item>>> rawIngredients, RecipeMatcher.ItemCallback<RegistryEntry<Item>> itemCallback) { throw new UnsupportedOperationException(); }
	private boolean isCraftable(List<? extends RecipeMatcher.RawIngredient<RegistryEntry<Item>>> rawIngredients, int quantity, RecipeMatcher.ItemCallback<RegistryEntry<Item>> itemCallback) { throw new UnsupportedOperationException(); }
	public int countCrafts(Recipe<?> recipe, RecipeMatcher.ItemCallback<RegistryEntry<Item>> itemCallback) { throw new UnsupportedOperationException(); }
	public int countCrafts(Recipe<?> recipe, int max, RecipeMatcher.ItemCallback<RegistryEntry<Item>> itemCallback) { throw new UnsupportedOperationException(); }
	public void clear() { throw new UnsupportedOperationException(); }
}
