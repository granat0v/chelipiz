package net.minecraft.client.gui.screen.recipebook;

import com.google.common.collect.Lists;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.Drawable;
import net.minecraft.client.gui.Element;
import net.minecraft.client.gui.screen.narration.NarrationMessageBuilder;
import net.minecraft.client.gui.widget.ClickableWidget;
import net.minecraft.item.ItemStack;
import net.minecraft.recipe.NetworkRecipeId;
import net.minecraft.recipe.RecipeDisplayEntry;
import net.minecraft.recipe.RecipeGridAligner;
import net.minecraft.recipe.display.*;
import net.minecraft.screen.ScreenTexts;
import net.minecraft.util.Identifier;
import net.minecraft.util.context.ContextParameterMap;
import net.minecraft.util.math.MathHelper;
import org.jspecify.annotations.Nullable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class RecipeAlternativesWidget implements Drawable, Element {
	private static Identifier OVERLAY_RECIPE_TEXTURE;
	private static int PADDING;
	private static int ROW_PADDING;
	private static float SCALE;
	public static int BUTTON_WIDTH;
	private static int MAX_COLUMNS_SMALL;
	private static int MAX_COLUMNS_LARGE;
	private static int SMALL_GRID_THRESHOLD;
	private List<RecipeAlternativesWidget.AlternativeButtonWidget> alternativeButtons;
	private boolean visible;
	private int buttonX;
	private int buttonY;
	private RecipeResultCollection resultCollection;
	private NetworkRecipeId lastClickedRecipe;
	public CurrentIndexProvider currentIndexProvider;
	private boolean furnace;
	public RecipeAlternativesWidget(CurrentIndexProvider currentIndexProvider, boolean furnace) { throw new UnsupportedOperationException(); }
	public void showAlternativesForResult(RecipeResultCollection resultCollection, ContextParameterMap context, boolean filteringCraftable, int buttonX, int buttonY, int areaCenterX, int areaCenterY, float delta) { throw new UnsupportedOperationException(); }
	public RecipeResultCollection getResults() { throw new UnsupportedOperationException(); }
	public NetworkRecipeId getLastClickedRecipe() { throw new UnsupportedOperationException(); }
	public boolean mouseClicked(Click click, boolean doubled) { throw new UnsupportedOperationException(); }
	public boolean isMouseOver(double mouseX, double mouseY) { throw new UnsupportedOperationException(); }
	public void render(DrawContext context, int mouseX, int mouseY, float deltaTicks) { throw new UnsupportedOperationException(); }
	public void setVisible(boolean visible) { throw new UnsupportedOperationException(); }
	public boolean isVisible() { throw new UnsupportedOperationException(); }
	public void setFocused(boolean focused) { throw new UnsupportedOperationException(); }
	public boolean isFocused() { throw new UnsupportedOperationException(); }
	abstract class AlternativeButtonWidget extends ClickableWidget {
		public NetworkRecipeId recipeId;
		private boolean craftable;
		private List<RecipeAlternativesWidget.AlternativeButtonWidget.InputSlot> inputSlots;
		public AlternativeButtonWidget(int x, int y, NetworkRecipeId recipeId, boolean craftable, List<RecipeAlternativesWidget.AlternativeButtonWidget.InputSlot> inputSlots) { throw new UnsupportedOperationException(); }
		protected static RecipeAlternativesWidget.AlternativeButtonWidget.InputSlot slot(int x, int y, List<ItemStack> stacks) { throw new UnsupportedOperationException(); }
		protected abstract Identifier getOverlayTexture(boolean enabled);
		public void appendClickableNarrations(NarrationMessageBuilder builder) { throw new UnsupportedOperationException(); }
		public void renderWidget(DrawContext context, int mouseX, int mouseY, float deltaTicks) { throw new UnsupportedOperationException(); }
		protected record InputSlot(int y, int x, List<ItemStack> stacks) {
			public ItemStack get(int index) { throw new UnsupportedOperationException(); }
		}
		public AlternativeButtonWidget() {}
	}
	class CraftingAlternativeButtonWidget extends RecipeAlternativesWidget.AlternativeButtonWidget {
		private static Identifier CRAFTING_OVERLAY;
		private static Identifier CRAFTING_OVERLAY_HIGHLIGHTED;
		private static Identifier CRAFTING_OVERLAY_DISABLED;
		private static Identifier CRAFTING_OVERLAY_DISABLED_HIGHLIGHTED;
		public CraftingAlternativeButtonWidget(int x, int y, NetworkRecipeId recipeId, RecipeDisplay display, ContextParameterMap context, boolean craftable) { throw new UnsupportedOperationException(); }
		private static List<RecipeAlternativesWidget.AlternativeButtonWidget.InputSlot> collectInputSlots(RecipeDisplay display, ContextParameterMap context) { throw new UnsupportedOperationException(); }
		protected Identifier getOverlayTexture(boolean enabled) { throw new UnsupportedOperationException(); }
		public CraftingAlternativeButtonWidget() {}
	}
	class FurnaceAlternativeButtonWidget extends RecipeAlternativesWidget.AlternativeButtonWidget {
		private static Identifier FURNACE_OVERLAY;
		private static Identifier FURNACE_OVERLAY_HIGHLIGHTED;
		private static Identifier FURNACE_OVERLAY_DISABLED;
		private static Identifier FURNACE_OVERLAY_DISABLED_HIGHLIGHTED;
		public FurnaceAlternativeButtonWidget(int x, int y, NetworkRecipeId recipeId, RecipeDisplay display, ContextParameterMap context, boolean craftable) { throw new UnsupportedOperationException(); }
		private static List<RecipeAlternativesWidget.AlternativeButtonWidget.InputSlot> alignRecipe(RecipeDisplay display, ContextParameterMap context) { throw new UnsupportedOperationException(); }
		protected Identifier getOverlayTexture(boolean enabled) { throw new UnsupportedOperationException(); }
		public FurnaceAlternativeButtonWidget() {}
	}
	public RecipeAlternativesWidget() {}
}
