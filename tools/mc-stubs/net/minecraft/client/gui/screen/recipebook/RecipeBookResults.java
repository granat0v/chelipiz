package net.minecraft.client.gui.screen.recipebook;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.Lists;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.ButtonTextures;
import net.minecraft.client.gui.tooltip.Tooltip;
import net.minecraft.client.gui.widget.ClickableWidget;
import net.minecraft.client.gui.widget.TexturedButtonWidget;
import net.minecraft.client.recipebook.ClientRecipeBook;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.item.ItemStack;
import net.minecraft.recipe.NetworkRecipeId;
import net.minecraft.recipe.display.SlotDisplayContexts;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import net.minecraft.util.context.ContextParameterMap;
import org.jspecify.annotations.Nullable;
import java.util.List;
import java.util.function.Consumer;

public class RecipeBookResults {
	public static int RESULTS_PER_PAGE;
	private static ButtonTextures PAGE_FORWARD_TEXTURES;
	private static ButtonTextures PAGE_BACKWARD_TEXTURES;
	private static Text NEXT_PAGE_TOOLTIP;
	private static Text PREVIOUS_PAGE_TOOLTIP;
	private static int GRID_COLUMNS;
	private static int GRID_ROWS;
	private static int BUTTON_COLUMN_COUNT;
	private static int BUTTON_SPACING;
	private static int BUTTON_GRID_OFFSET_X;
	private static int BUTTON_GRID_OFFSET_Y;
	private static int NEXT_PAGE_OFFSET_X;
	private static int PREV_PAGE_OFFSET_X;
	private static int PAGE_BUTTONS_OFFSET_Y;
	private List<AnimatedResultButton> resultButtons;
	private AnimatedResultButton hoveredResultButton;
	private RecipeAlternativesWidget alternatesWidget;
	private MinecraftClient client;
	private RecipeBookWidget<?> recipeBookWidget;
	private List<RecipeResultCollection> resultCollections;
	private TexturedButtonWidget nextPageButton;
	private TexturedButtonWidget prevPageButton;
	private int pageCount;
	private int currentPage;
	private ClientRecipeBook recipeBook;
	private NetworkRecipeId lastClickedRecipe;
	private RecipeResultCollection resultCollection;
	private boolean filteringCraftable;
	public RecipeBookResults(RecipeBookWidget<?> recipeBookWidget, CurrentIndexProvider currentIndexProvider, boolean furnace) { throw new UnsupportedOperationException(); }
	public void initialize(MinecraftClient client, int parentLeft, int parentTop) { throw new UnsupportedOperationException(); }
	public void setResults(List<RecipeResultCollection> resultCollections, boolean resetCurrentPage, boolean filteringCraftable) { throw new UnsupportedOperationException(); }
	private void refreshResultButtons() { throw new UnsupportedOperationException(); }
	private void hideShowPageButtons() { throw new UnsupportedOperationException(); }
	public void draw(DrawContext context, int x, int y, int mouseX, int mouseY, float deltaTicks) { throw new UnsupportedOperationException(); }
	public void drawTooltip(DrawContext context, int x, int y) { throw new UnsupportedOperationException(); }
	public NetworkRecipeId getLastClickedRecipe() { throw new UnsupportedOperationException(); }
	public RecipeResultCollection getLastClickedResults() { throw new UnsupportedOperationException(); }
	public void hideAlternates() { throw new UnsupportedOperationException(); }
	public boolean mouseClicked(Click click, int left, int top, int width, int height, boolean doubled) { throw new UnsupportedOperationException(); }
	public void onRecipeDisplayed(NetworkRecipeId recipeId) { throw new UnsupportedOperationException(); }
	public ClientRecipeBook getRecipeBook() { throw new UnsupportedOperationException(); }
	protected void forEachButton(Consumer<ClickableWidget> action) { throw new UnsupportedOperationException(); }
	public RecipeBookResults() {}
}
