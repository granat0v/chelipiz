package net.minecraft.recipe;

import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.FireworkExplosionComponent;
import net.minecraft.component.type.FireworksComponent;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.recipe.book.CraftingRecipeCategory;
import net.minecraft.recipe.input.CraftingRecipeInput;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.world.World;
import java.util.ArrayList;
import java.util.List;

public class FireworkRocketRecipe extends SpecialCraftingRecipe {
	private static int MAX_GUNPOWDER_COUNT;
	private static int ROCKET_OUTPUT_COUNT;
	private static Ingredient PAPER;
	private static Ingredient GUNPOWDER;
	private static Ingredient FIREWORK_STAR;
	public FireworkRocketRecipe(CraftingRecipeCategory category) { throw new UnsupportedOperationException(); }
	public boolean matches(CraftingRecipeInput input, World world) { throw new UnsupportedOperationException(); }
	public ItemStack craft(CraftingRecipeInput input, RegistryWrapper.WrapperLookup registries) { throw new UnsupportedOperationException(); }
	public RecipeSerializer<FireworkRocketRecipe> getSerializer() { throw new UnsupportedOperationException(); }
	public FireworkRocketRecipe() {}
}
