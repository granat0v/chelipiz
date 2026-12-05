package net.minecraft.client.gui.screen.recipebook;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.gui.screen.ButtonTextures;
import net.minecraft.client.recipebook.RecipeBookType;
import net.minecraft.item.Items;
import net.minecraft.recipe.RecipeFinder;
import net.minecraft.recipe.RecipeGridAligner;
import net.minecraft.recipe.book.RecipeBookCategories;
import net.minecraft.recipe.display.RecipeDisplay;
import net.minecraft.recipe.display.ShapedCraftingRecipeDisplay;
import net.minecraft.recipe.display.ShapelessCraftingRecipeDisplay;
import net.minecraft.screen.AbstractCraftingScreenHandler;
import net.minecraft.screen.slot.Slot;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import net.minecraft.util.context.ContextParameterMap;
import java.util.List;

public class CraftingRecipeBookWidget extends RecipeBookWidget<AbstractCraftingScreenHandler> {
	private static ButtonTextures FILTER_BUTTON_TEXTURES;
	private static Text TOGGLE_CRAFTABLE_TEXT;
	private static List<RecipeBookWidget.Tab> TABS;
	public CraftingRecipeBookWidget(AbstractCraftingScreenHandler screenHandler) { throw new UnsupportedOperationException(); }
	protected boolean isCraftingSlot(Slot slot) { throw new UnsupportedOperationException(); }
	private boolean canDisplay(RecipeDisplay display) { throw new UnsupportedOperationException(); }
	protected void showGhostRecipe(GhostRecipe ghostRecipe, RecipeDisplay display, ContextParameterMap context) { throw new UnsupportedOperationException(); }
	protected ButtonTextures getBookButtonTextures() { throw new UnsupportedOperationException(); }
	protected Text getToggleCraftableButtonText() { throw new UnsupportedOperationException(); }
	protected void populateRecipes(RecipeResultCollection recipeResultCollection, RecipeFinder recipeFinder) { throw new UnsupportedOperationException(); }
	public CraftingRecipeBookWidget() {}
}
