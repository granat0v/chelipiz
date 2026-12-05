package net.minecraft.client.gui.screen.recipebook;

import com.google.common.collect.Lists;
import it.unimi.dsi.fastutil.objects.ObjectLinkedOpenHashSet;
import it.unimi.dsi.fastutil.objects.ObjectSet;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.gui.*;
import net.minecraft.client.gui.navigation.NavigationAxis;
import net.minecraft.client.gui.screen.ButtonTextures;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.narration.NarrationMessageBuilder;
import net.minecraft.client.gui.tooltip.Tooltip;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.client.gui.widget.ClickableWidget;
import net.minecraft.client.gui.widget.CyclingButtonWidget;
import net.minecraft.client.gui.widget.TextFieldWidget;
import net.minecraft.client.input.CharInput;
import net.minecraft.client.input.KeyInput;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.client.recipebook.ClientRecipeBook;
import net.minecraft.client.resource.language.LanguageDefinition;
import net.minecraft.client.resource.language.LanguageManager;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.network.packet.c2s.play.RecipeCategoryOptionsC2SPacket;
import net.minecraft.recipe.NetworkRecipeId;
import net.minecraft.recipe.RecipeFinder;
import net.minecraft.recipe.book.RecipeBookCategory;
import net.minecraft.recipe.book.RecipeBookGroup;
import net.minecraft.recipe.book.RecipeBookType;
import net.minecraft.recipe.display.RecipeDisplay;
import net.minecraft.recipe.display.SlotDisplayContexts;
import net.minecraft.screen.AbstractFurnaceScreenHandler;
import net.minecraft.screen.AbstractRecipeScreenHandler;
import net.minecraft.screen.ScreenTexts;
import net.minecraft.screen.slot.Slot;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import net.minecraft.util.context.ContextParameterMap;
import net.minecraft.util.math.MathHelper;
import org.jspecify.annotations.Nullable;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.Optional;

public abstract class RecipeBookWidget<T> implements Drawable, Element, Selectable {
	public static ButtonTextures BUTTON_TEXTURES;
	protected static Identifier TEXTURE;
	private static int TEXTURE_WIDTH;
	private static int TEXTURE_HEIGHT;
	private static Text SEARCH_HINT_TEXT;
	private static String PIRATE_SPEAK_LANGUAGE;
	private static String PIRATE_SPEAK_EASTER_EGG_QUERY;
	public static int WIDGET_WIDTH;
	public static int WIDGET_HEIGHT;
	private static int NARROW_WIDGET_WIDTH;
	private static int PADDING;
	private static Text TOGGLE_ALL_RECIPES_TEXT;
	private static int BUTTON_HEIGHT;
	private static int TAB_SPACING;
	private static int TAB_OFFSET_Y;
	private static int SEARCH_FIELD_WIDTH;
	private static int SEARCH_FIELD_HEIGHT;
	private static int SEARCH_FIELD_OFFSET_X;
	private static int SEARCH_FIELD_OFFSET_Y;
	private static int TOGGLE_BUTTON_OFFSET_X;
	private static int TOGGLE_BUTTON_OFFSET_Y;
	private static int TOGGLE_BUTTON_WIDTH;
	private static int TOGGLE_BUTTON_HEIGHT;
	private static int MAX_SEARCH_LENGTH;
	private int leftOffset;
	private int parentWidth;
	private int parentHeight;
	private float displayTime;
	private NetworkRecipeId selectedRecipeId;
	private GhostRecipe ghostRecipe;
	private List<RecipeGroupButtonWidget> tabButtons;
	private RecipeGroupButtonWidget currentTab;
	protected CyclingButtonWidget<Boolean> toggleCraftableButton;
	protected T craftingScreenHandler;
	protected MinecraftClient client;
	private TextFieldWidget searchField;
	private String searchText;
	private List<RecipeBookWidget.Tab> tabs;
	private ClientRecipeBook recipeBook;
	private RecipeBookResults recipesArea;
	private NetworkRecipeId selectedRecipe;
	private RecipeResultCollection selectedRecipeResults;
	private RecipeFinder recipeFinder;
	private int cachedInvChangeCount;
	private boolean searching;
	private boolean open;
	private boolean narrow;
	private ScreenRect searchFieldRect;
	public RecipeBookWidget(T craftingScreenHandler, List<RecipeBookWidget.Tab> tabs) { throw new UnsupportedOperationException(); }
	public void initialize(int parentWidth, int parentHeight, MinecraftClient client, boolean narrow) { throw new UnsupportedOperationException(); }
	private void reset() { throw new UnsupportedOperationException(); }
	private int getTop() { throw new UnsupportedOperationException(); }
	private int getLeft() { throw new UnsupportedOperationException(); }
	protected abstract ButtonTextures getBookButtonTextures();
	public int findLeftEdge(int width, int backgroundWidth) { throw new UnsupportedOperationException(); }
	public void toggleOpen() { throw new UnsupportedOperationException(); }
	public boolean isOpen() { throw new UnsupportedOperationException(); }
	private boolean isGuiOpen() { throw new UnsupportedOperationException(); }
	protected void setOpen(boolean opened) { throw new UnsupportedOperationException(); }
	protected abstract boolean isCraftingSlot(Slot slot);
	public void onMouseClick(Slot slot) { throw new UnsupportedOperationException(); }
	private void populateAllRecipes() { throw new UnsupportedOperationException(); }
	protected abstract void populateRecipes(RecipeResultCollection recipeResultCollection, RecipeFinder recipeFinder);
	private void refreshResults(boolean resetCurrentPage, boolean filteringCraftable) { throw new UnsupportedOperationException(); }
	private void refreshTabButtons(boolean filteringCraftable) { throw new UnsupportedOperationException(); }
	public void update() { throw new UnsupportedOperationException(); }
	private void refreshInputs() { throw new UnsupportedOperationException(); }
	private boolean isFilteringCraftable() { throw new UnsupportedOperationException(); }
	public void render(DrawContext context, int mouseX, int mouseY, float deltaTicks) { throw new UnsupportedOperationException(); }
	public void drawTooltip(DrawContext context, int x, int y, Slot slot) { throw new UnsupportedOperationException(); }
	protected abstract Text getToggleCraftableButtonText();
	public void drawGhostSlots(DrawContext context, boolean resultHasPadding) { throw new UnsupportedOperationException(); }
	public boolean mouseClicked(Click click, boolean doubled) { throw new UnsupportedOperationException(); }
	public boolean mouseDragged(Click click, double offsetX, double offsetY) { throw new UnsupportedOperationException(); }
	private boolean select(RecipeResultCollection results, NetworkRecipeId recipeId, boolean craftAll) { throw new UnsupportedOperationException(); }
	private void onTabSelected(ButtonWidget button) { throw new UnsupportedOperationException(); }
	private void setCurrentTab(RecipeGroupButtonWidget newTab) { throw new UnsupportedOperationException(); }
	private void toggleFilteringCraftable() { throw new UnsupportedOperationException(); }
	public boolean isClickOutsideBounds(double mouseX, double mouseY, int x, int y, int backgroundWidth, int backgroundHeight) { throw new UnsupportedOperationException(); }
	public boolean keyPressed(KeyInput input) { throw new UnsupportedOperationException(); }
	public boolean keyReleased(KeyInput input) { throw new UnsupportedOperationException(); }
	public boolean charTyped(CharInput input) { throw new UnsupportedOperationException(); }
	public boolean isMouseOver(double mouseX, double mouseY) { throw new UnsupportedOperationException(); }
	public void setFocused(boolean focused) { throw new UnsupportedOperationException(); }
	public boolean isFocused() { throw new UnsupportedOperationException(); }
	private void refreshSearchResults() { throw new UnsupportedOperationException(); }
	private void triggerPirateSpeakEasterEgg(String search) { throw new UnsupportedOperationException(); }
	private boolean isWide() { throw new UnsupportedOperationException(); }
	public void refresh() { throw new UnsupportedOperationException(); }
	public void onRecipeDisplayed(NetworkRecipeId recipeId) { throw new UnsupportedOperationException(); }
	public void onCraftFailed(RecipeDisplay display) { throw new UnsupportedOperationException(); }
	protected abstract void showGhostRecipe(GhostRecipe ghostRecipe, RecipeDisplay display, ContextParameterMap context);
	protected void sendBookDataPacket() { throw new UnsupportedOperationException(); }
	public Selectable.SelectionType getType() { throw new UnsupportedOperationException(); }
	public void appendNarrations(NarrationMessageBuilder builder) { throw new UnsupportedOperationException(); }
	public record Tab(ItemStack primaryIcon, Optional<ItemStack> secondaryIcon, RecipeBookGroup category) {
	}
	public RecipeBookWidget() {}
}
