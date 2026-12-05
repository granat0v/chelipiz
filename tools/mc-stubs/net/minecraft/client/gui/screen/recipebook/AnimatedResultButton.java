package net.minecraft.client.gui.screen.recipebook;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.narration.NarrationMessageBuilder;
import net.minecraft.client.gui.screen.narration.NarrationPart;
import net.minecraft.client.gui.widget.ClickableWidget;
import net.minecraft.client.input.MouseInput;
import net.minecraft.item.ItemStack;
import net.minecraft.recipe.NetworkRecipeId;
import net.minecraft.recipe.RecipeDisplayEntry;
import net.minecraft.screen.ScreenTexts;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import net.minecraft.util.context.ContextParameterMap;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class AnimatedResultButton extends ClickableWidget {
	private static Identifier SLOT_MANY_CRAFTABLE_TEXTURE;
	private static Identifier SLOT_CRAFTABLE_TEXTURE;
	private static Identifier SLOT_MANY_UNCRAFTABLE_TEXTURE;
	private static Identifier SLOT_UNCRAFTABLE_TEXTURE;
	private static float ANIMATION_DURATION_TICKS;
	private static int ANIMATION_INTERVAL_TICKS;
	private static int ITEM_OFFSET_SHADOW;
	private static Text MORE_RECIPES_TEXT;
	private RecipeResultCollection resultCollection;
	private List<AnimatedResultButton.Result> results;
	private boolean allResultsEqual;
	private CurrentIndexProvider currentIndexProvider;
	private float bounce;
	public AnimatedResultButton(CurrentIndexProvider currentIndexProvider) { throw new UnsupportedOperationException(); }
	public void showResultCollection(RecipeResultCollection resultCollection, boolean filteringCraftable, RecipeBookResults results, ContextParameterMap context) { throw new UnsupportedOperationException(); }
	private static boolean areAllResultsEqual(List<AnimatedResultButton.Result> results) { throw new UnsupportedOperationException(); }
	public RecipeResultCollection getResultCollection() { throw new UnsupportedOperationException(); }
	public void renderWidget(DrawContext context, int mouseX, int mouseY, float deltaTicks) { throw new UnsupportedOperationException(); }
	private Identifier resolveSlotTexture() { throw new UnsupportedOperationException(); }
	private boolean hasMultipleResults() { throw new UnsupportedOperationException(); }
	public boolean hasSingleResult() { throw new UnsupportedOperationException(); }
	public NetworkRecipeId getCurrentId() { throw new UnsupportedOperationException(); }
	public ItemStack getDisplayStack() { throw new UnsupportedOperationException(); }
	public List<Text> getTooltip(ItemStack stack) { throw new UnsupportedOperationException(); }
	public void appendClickableNarrations(NarrationMessageBuilder builder) { throw new UnsupportedOperationException(); }
	public int getWidth() { throw new UnsupportedOperationException(); }
	protected boolean isValidClickButton(MouseInput input) { throw new UnsupportedOperationException(); }
	record Result(NetworkRecipeId id, List<ItemStack> displayItems) {
		public ItemStack getDisplayStack(int currentIndex) { throw new UnsupportedOperationException(); }
	}
	public AnimatedResultButton() {}
}
