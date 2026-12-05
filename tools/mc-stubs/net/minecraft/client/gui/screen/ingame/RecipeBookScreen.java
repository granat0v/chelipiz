package net.minecraft.client.gui.screen.ingame;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.ScreenPos;
import net.minecraft.client.gui.screen.recipebook.RecipeBookProvider;
import net.minecraft.client.gui.screen.recipebook.RecipeBookWidget;
import net.minecraft.client.gui.widget.TexturedButtonWidget;
import net.minecraft.client.input.CharInput;
import net.minecraft.client.input.KeyInput;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.recipe.display.RecipeDisplay;
import net.minecraft.screen.AbstractRecipeScreenHandler;
import net.minecraft.screen.slot.Slot;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.text.Text;

public abstract class RecipeBookScreen<T> extends HandledScreen<T> implements RecipeBookProvider {
	private static int RECIPE_BOOK_BUTTON_WIDTH;
	private static int RECIPE_BOOK_BUTTON_HEIGHT;
	private static int NARROW_SCREEN_THRESHOLD;
	private RecipeBookWidget<?> recipeBook;
	private boolean narrow;
	public RecipeBookScreen(T handler, RecipeBookWidget<?> recipeBook, PlayerInventory inventory, Text title) { throw new UnsupportedOperationException(); }
	protected void init() { throw new UnsupportedOperationException(); }
	protected abstract ScreenPos getRecipeBookButtonPos();
	private void addRecipeBook() { throw new UnsupportedOperationException(); }
	protected void onRecipeBookToggled() { throw new UnsupportedOperationException(); }
	public void render(DrawContext context, int mouseX, int mouseY, float deltaTicks) { throw new UnsupportedOperationException(); }
	protected void drawSlots(DrawContext context, int mouseX, int mouseY) { throw new UnsupportedOperationException(); }
	protected boolean shouldAddPaddingToGhostResult() { throw new UnsupportedOperationException(); }
	public boolean charTyped(CharInput input) { throw new UnsupportedOperationException(); }
	public boolean keyPressed(KeyInput input) { throw new UnsupportedOperationException(); }
	public boolean mouseClicked(Click click, boolean doubled) { throw new UnsupportedOperationException(); }
	public boolean mouseDragged(Click click, double offsetX, double offsetY) { throw new UnsupportedOperationException(); }
	protected boolean isPointWithinBounds(int boundsX, int boundsY, int boundsWidth, int boundsHeight, double pointX, double pointY) { throw new UnsupportedOperationException(); }
	protected boolean isClickOutsideBounds(double mouseX, double mouseY, int left, int top) { throw new UnsupportedOperationException(); }
	protected void onMouseClick(Slot slot, int slotId, int button, SlotActionType actionType) { throw new UnsupportedOperationException(); }
	public void handledScreenTick() { throw new UnsupportedOperationException(); }
	public void refreshRecipeBook() { throw new UnsupportedOperationException(); }
	public void onCraftFailed(RecipeDisplay display) { throw new UnsupportedOperationException(); }
	public RecipeBookScreen() {}
}
