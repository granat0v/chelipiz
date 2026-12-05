package net.minecraft.recipe;

import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.WrittenBookContentComponent;
import net.minecraft.item.ItemStack;
import net.minecraft.recipe.book.CraftingRecipeCategory;
import net.minecraft.recipe.input.CraftingRecipeInput;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.registry.tag.ItemTags;
import net.minecraft.util.collection.DefaultedList;
import net.minecraft.world.World;

public class BookCloningRecipe extends SpecialCraftingRecipe {
	public BookCloningRecipe(CraftingRecipeCategory category) { throw new UnsupportedOperationException(); }
	public boolean matches(CraftingRecipeInput input, World world) { throw new UnsupportedOperationException(); }
	public ItemStack craft(CraftingRecipeInput input, RegistryWrapper.WrapperLookup registries) { throw new UnsupportedOperationException(); }
	public DefaultedList<ItemStack> getRecipeRemainders(CraftingRecipeInput input) { throw new UnsupportedOperationException(); }
	public RecipeSerializer<BookCloningRecipe> getSerializer() { throw new UnsupportedOperationException(); }
	public BookCloningRecipe() {}
}
