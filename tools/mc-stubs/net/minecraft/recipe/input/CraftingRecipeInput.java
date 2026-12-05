package net.minecraft.recipe.input;

import net.minecraft.item.ItemStack;
import net.minecraft.recipe.RecipeFinder;
import java.util.ArrayList;
import java.util.List;

public class CraftingRecipeInput implements RecipeInput {
	public static CraftingRecipeInput EMPTY;
	private int width;
	private int height;
	private List<ItemStack> stacks;
	private RecipeFinder matcher;
	private int stackCount;
	public CraftingRecipeInput(int width, int height, List<ItemStack> stacks) { throw new UnsupportedOperationException(); }
	public static CraftingRecipeInput create(int width, int height, List<ItemStack> stacks) { throw new UnsupportedOperationException(); }
	public static CraftingRecipeInput.Positioned createPositioned(int width, int height, List<ItemStack> stacks) { throw new UnsupportedOperationException(); }
	public ItemStack getStackInSlot(int slot) { throw new UnsupportedOperationException(); }
	public ItemStack getStackInSlot(int x, int y) { throw new UnsupportedOperationException(); }
	public int size() { throw new UnsupportedOperationException(); }
	public boolean isEmpty() { throw new UnsupportedOperationException(); }
	public RecipeFinder getRecipeMatcher() { throw new UnsupportedOperationException(); }
	public List<ItemStack> getStacks() { throw new UnsupportedOperationException(); }
	public int getStackCount() { throw new UnsupportedOperationException(); }
	public int getWidth() { throw new UnsupportedOperationException(); }
	public int getHeight() { throw new UnsupportedOperationException(); }
	public boolean equals(Object obj) { throw new UnsupportedOperationException(); }
	public int hashCode() { throw new UnsupportedOperationException(); }
	public record Positioned(CraftingRecipeInput input, int left, int top) {
		public static CraftingRecipeInput.Positioned EMPTY;
	}
	public CraftingRecipeInput() {}
}
