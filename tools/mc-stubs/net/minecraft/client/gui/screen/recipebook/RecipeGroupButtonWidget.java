package net.minecraft.client.gui.screen.recipebook;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.ButtonTextures;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.client.gui.widget.TexturedButtonWidget;
import net.minecraft.client.recipebook.ClientRecipeBook;
import net.minecraft.recipe.RecipeDisplayEntry;
import net.minecraft.recipe.book.RecipeBookGroup;
import net.minecraft.util.Identifier;
import java.util.List;

public class RecipeGroupButtonWidget extends TexturedButtonWidget {
	private static ButtonTextures TEXTURES;
	public static int BUTTON_WIDTH;
	public static int BUTTON_HEIGHT;
	private static float ANIMATION_DURATION_TICKS;
	private static int ICON_OFFSET_X_SINGLE;
	private static int ICON_OFFSET_X_PRIMARY;
	private static int ICON_OFFSET_X_SECONDARY;
	private static int ICON_OFFSET_Y;
	private static int FOCUSED_SHIFT;
	private RecipeBookWidget.Tab tab;
	private float bounce;
	private boolean groupFocused;
	public RecipeGroupButtonWidget(int x, int y, RecipeBookWidget.Tab tab, ButtonWidget.PressAction onPress) { throw new UnsupportedOperationException(); }
	public void checkForNewRecipes(ClientRecipeBook recipeBook, boolean filteringCraftable) { throw new UnsupportedOperationException(); }
	public void drawIcon(DrawContext context, int mouseX, int mouseY, float deltaTicks) { throw new UnsupportedOperationException(); }
	protected void setCursor(DrawContext context) { throw new UnsupportedOperationException(); }
	private void renderIcons(DrawContext context) { throw new UnsupportedOperationException(); }
	public RecipeBookGroup getCategory() { throw new UnsupportedOperationException(); }
	public boolean hasKnownRecipes(ClientRecipeBook recipeBook) { throw new UnsupportedOperationException(); }
	public void focus() { throw new UnsupportedOperationException(); }
	public void unfocus() { throw new UnsupportedOperationException(); }
	public RecipeGroupButtonWidget() {}
}
