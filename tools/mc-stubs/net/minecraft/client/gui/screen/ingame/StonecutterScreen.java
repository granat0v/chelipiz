package net.minecraft.client.gui.screen.ingame;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.cursor.StandardCursors;
import net.minecraft.client.sound.PositionedSoundInstance;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.recipe.StonecuttingRecipe;
import net.minecraft.recipe.display.CuttingRecipeDisplay;
import net.minecraft.recipe.display.SlotDisplay;
import net.minecraft.recipe.display.SlotDisplayContexts;
import net.minecraft.screen.StonecutterScreenHandler;
import net.minecraft.sound.SoundEvents;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import net.minecraft.util.context.ContextParameterMap;
import net.minecraft.util.math.MathHelper;

public class StonecutterScreen extends HandledScreen<StonecutterScreenHandler> {
	private static Identifier SCROLLER_TEXTURE;
	private static Identifier SCROLLER_DISABLED_TEXTURE;
	private static Identifier RECIPE_SELECTED_TEXTURE;
	private static Identifier RECIPE_HIGHLIGHTED_TEXTURE;
	private static Identifier RECIPE_TEXTURE;
	private static Identifier TEXTURE;
	private static int SCROLLBAR_WIDTH;
	private static int SCROLLBAR_HEIGHT;
	private static int RECIPE_LIST_COLUMNS;
	private static int RECIPE_LIST_ROWS;
	private static int RECIPE_ENTRY_WIDTH;
	private static int RECIPE_ENTRY_HEIGHT;
	private static int SCROLLBAR_AREA_HEIGHT;
	private static int RECIPE_LIST_OFFSET_X;
	private static int RECIPE_LIST_OFFSET_Y;
	private static float SCROLL_RANGE;
	private static float SCROLL_DRAG_HALF_HANDLE;
	private static float SCROLL_DRAG_HANDLE_SIZE;
	private float scrollAmount;
	private boolean scrollbarClicked;
	private int scrollOffset;
	private boolean canCraft;
	public StonecutterScreen(StonecutterScreenHandler handler, PlayerInventory inventory, Text title) { throw new UnsupportedOperationException(); }
	public void render(DrawContext context, int mouseX, int mouseY, float deltaTicks) { throw new UnsupportedOperationException(); }
	protected void drawBackground(DrawContext context, float deltaTicks, int mouseX, int mouseY) { throw new UnsupportedOperationException(); }
	protected void drawMouseoverTooltip(DrawContext context, int mouseX, int mouseY) { throw new UnsupportedOperationException(); }
	private void renderRecipeBackground(DrawContext context, int mouseX, int mouseY, int listX, int listY, int endOffset) { throw new UnsupportedOperationException(); }
	private void renderRecipeIcons(DrawContext context, int listX, int listY, int endOffset) { throw new UnsupportedOperationException(); }
	public boolean mouseClicked(Click click, boolean doubled) { throw new UnsupportedOperationException(); }
	public boolean mouseDragged(Click click, double offsetX, double offsetY) { throw new UnsupportedOperationException(); }
	public boolean mouseReleased(Click click) { throw new UnsupportedOperationException(); }
	public boolean mouseScrolled(double mouseX, double mouseY, double horizontalAmount, double verticalAmount) { throw new UnsupportedOperationException(); }
	private boolean shouldScroll() { throw new UnsupportedOperationException(); }
	protected int getMaxScroll() { throw new UnsupportedOperationException(); }
	private void onInventoryChange() { throw new UnsupportedOperationException(); }
	public StonecutterScreen() {}
}
