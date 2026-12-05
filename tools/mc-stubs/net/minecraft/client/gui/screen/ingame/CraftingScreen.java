package net.minecraft.client.gui.screen.ingame;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.ScreenPos;
import net.minecraft.client.gui.screen.recipebook.CraftingRecipeBookWidget;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.screen.CraftingScreenHandler;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;

public class CraftingScreen extends RecipeBookScreen<CraftingScreenHandler> {
	private static Identifier TEXTURE;
	private static int TITLE_X;
	private static int RECIPE_BOOK_BUTTON_X_OFFSET;
	private static int RECIPE_BOOK_BUTTON_Y_OFFSET;
	public CraftingScreen(CraftingScreenHandler handler, PlayerInventory inventory, Text title) { throw new UnsupportedOperationException(); }
	protected void init() { throw new UnsupportedOperationException(); }
	protected ScreenPos getRecipeBookButtonPos() { throw new UnsupportedOperationException(); }
	protected void drawBackground(DrawContext context, float deltaTicks, int mouseX, int mouseY) { throw new UnsupportedOperationException(); }
	public CraftingScreen() {}
}
