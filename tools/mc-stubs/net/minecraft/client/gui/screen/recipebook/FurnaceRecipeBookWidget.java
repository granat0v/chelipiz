package net.minecraft.client.gui.screen.recipebook;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.gui.screen.ButtonTextures;
import net.minecraft.recipe.RecipeFinder;
import net.minecraft.recipe.display.FurnaceRecipeDisplay;
import net.minecraft.recipe.display.RecipeDisplay;
import net.minecraft.screen.AbstractFurnaceScreenHandler;
import net.minecraft.screen.slot.Slot;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import net.minecraft.util.context.ContextParameterMap;
import java.util.List;

public class FurnaceRecipeBookWidget extends RecipeBookWidget<AbstractFurnaceScreenHandler> {
	private static ButtonTextures FILTER_BUTTON_TEXTURES;
	private Text toggleCraftableButtonText;
	public FurnaceRecipeBookWidget(AbstractFurnaceScreenHandler screenHandler, Text toggleCraftableButtonText, List<RecipeBookWidget.Tab> tabs) { throw new UnsupportedOperationException(); }
	protected ButtonTextures getBookButtonTextures() { throw new UnsupportedOperationException(); }
	protected boolean isCraftingSlot(Slot slot) { throw new UnsupportedOperationException(); }
	protected void showGhostRecipe(GhostRecipe ghostRecipe, RecipeDisplay display, ContextParameterMap context) { throw new UnsupportedOperationException(); }
	protected Text getToggleCraftableButtonText() { throw new UnsupportedOperationException(); }
	protected void populateRecipes(RecipeResultCollection recipeResultCollection, RecipeFinder recipeFinder) { throw new UnsupportedOperationException(); }
	public FurnaceRecipeBookWidget() {}
}
