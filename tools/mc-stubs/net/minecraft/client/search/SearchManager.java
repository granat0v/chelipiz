package net.minecraft.client.search;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.gui.screen.recipebook.RecipeResultCollection;
import net.minecraft.client.recipebook.ClientRecipeBook;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.tooltip.TooltipType;
import net.minecraft.recipe.display.SlotDisplayContexts;
import net.minecraft.registry.*;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import net.minecraft.util.Util;
import net.minecraft.util.context.ContextParameterMap;
import net.minecraft.world.World;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.stream.Stream;

public class SearchManager {
	private static SearchManager.Key RECIPE_OUTPUT;
	private static SearchManager.Key ITEM_TOOLTIP;
	private static SearchManager.Key ITEM_TAG;
	private CompletableFuture<SearchProvider<ItemStack>> itemTooltipReloadFuture;
	private CompletableFuture<SearchProvider<ItemStack>> itemTagReloadFuture;
	private CompletableFuture<SearchProvider<RecipeResultCollection>> recipeOutputReloadFuture;
	private Map<SearchManager.Key, Runnable> reloaders;
	private void addReloader(SearchManager.Key key, Runnable reloader) { throw new UnsupportedOperationException(); }
	public void refresh() { throw new UnsupportedOperationException(); }
	private static Stream<String> collectItemTooltips(Stream<ItemStack> stacks, Item.TooltipContext context, TooltipType type) { throw new UnsupportedOperationException(); }
	public void addRecipeOutputReloader(ClientRecipeBook recipeBook, World world) { throw new UnsupportedOperationException(); }
	public SearchProvider<RecipeResultCollection> getRecipeOutputReloadFuture() { throw new UnsupportedOperationException(); }
	public void addItemTagReloader(List<ItemStack> stacks) { throw new UnsupportedOperationException(); }
	public SearchProvider<ItemStack> getItemTagReloadFuture() { throw new UnsupportedOperationException(); }
	public void addItemTooltipReloader(RegistryWrapper.WrapperLookup registries, List<ItemStack> stacks) { throw new UnsupportedOperationException(); }
	public SearchProvider<ItemStack> getItemTooltipReloadFuture() { throw new UnsupportedOperationException(); }
	static class Key {
	}
}
