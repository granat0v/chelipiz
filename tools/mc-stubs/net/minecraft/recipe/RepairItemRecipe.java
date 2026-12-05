package net.minecraft.recipe;

import com.mojang.datafixers.util.Pair;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.ItemEnchantmentsComponent;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.item.ItemStack;
import net.minecraft.recipe.book.CraftingRecipeCategory;
import net.minecraft.recipe.input.CraftingRecipeInput;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.registry.tag.EnchantmentTags;
import net.minecraft.world.World;
import org.jspecify.annotations.Nullable;

public class RepairItemRecipe extends SpecialCraftingRecipe {
	private static int REPAIR_BONUS_PERCENT;
	public RepairItemRecipe(CraftingRecipeCategory category) { throw new UnsupportedOperationException(); }
	private static Pair<ItemStack, ItemStack> findPair(CraftingRecipeInput input) { throw new UnsupportedOperationException(); }
	private static boolean canCombineStacks(ItemStack first, ItemStack second) { throw new UnsupportedOperationException(); }
	public boolean matches(CraftingRecipeInput input, World world) { throw new UnsupportedOperationException(); }
	public ItemStack craft(CraftingRecipeInput input, RegistryWrapper.WrapperLookup wrapperLookup) { throw new UnsupportedOperationException(); }
	public RecipeSerializer<RepairItemRecipe> getSerializer() { throw new UnsupportedOperationException(); }
	public RepairItemRecipe() {}
}
