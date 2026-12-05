package net.minecraft.recipe;

import it.unimi.dsi.fastutil.ints.IntArrayList;
import it.unimi.dsi.fastutil.ints.IntList;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.FireworkExplosionComponent;
import net.minecraft.item.DyeItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.recipe.book.CraftingRecipeCategory;
import net.minecraft.recipe.input.CraftingRecipeInput;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.world.World;
import java.util.Map;

public class FireworkStarRecipe extends SpecialCraftingRecipe {
	private static Map<Item, FireworkExplosionComponent.Type> SHAPE_MODIFIER_MAP;
	private static Ingredient TRAIL_MODIFIER;
	private static Ingredient FLICKER_MODIFIER;
	private static Ingredient GUNPOWDER;
	public FireworkStarRecipe(CraftingRecipeCategory category) { throw new UnsupportedOperationException(); }
	public boolean matches(CraftingRecipeInput input, World world) { throw new UnsupportedOperationException(); }
	public ItemStack craft(CraftingRecipeInput input, RegistryWrapper.WrapperLookup registries) { throw new UnsupportedOperationException(); }
	public RecipeSerializer<FireworkStarRecipe> getSerializer() { throw new UnsupportedOperationException(); }
	public FireworkStarRecipe() {}
}
