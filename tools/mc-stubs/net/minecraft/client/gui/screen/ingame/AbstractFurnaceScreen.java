package net.minecraft.client.gui.screen.ingame;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.ScreenPos;
import net.minecraft.client.gui.screen.recipebook.FurnaceRecipeBookWidget;
import net.minecraft.client.gui.screen.recipebook.RecipeBookWidget;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.screen.AbstractFurnaceScreenHandler;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.MathHelper;
import java.util.List;

public abstract class AbstractFurnaceScreen<T> extends RecipeBookScreen<T> {
	private static int LIT_PROGRESS_FULL;
	private static int COOK_PROGRESS_FULL;
	private static int COOK_PROGRESS_HEIGHT;
	private Identifier background;
	private Identifier litProgressTexture;
	private Identifier burnProgressTexture;
	public AbstractFurnaceScreen(T handler, PlayerInventory playerInventory, Text title, Text toggleCraftableButtonText, Identifier background, Identifier litProgressTexture, Identifier burnProgressTexture, List<RecipeBookWidget.Tab> recipeBookTabs) { throw new UnsupportedOperationException(); }
	public void init() { throw new UnsupportedOperationException(); }
	protected ScreenPos getRecipeBookButtonPos() { throw new UnsupportedOperationException(); }
	protected void drawBackground(DrawContext context, float deltaTicks, int mouseX, int mouseY) { throw new UnsupportedOperationException(); }
	public AbstractFurnaceScreen() {}
}
