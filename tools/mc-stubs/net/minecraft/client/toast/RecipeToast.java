package net.minecraft.client.toast;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.item.ItemStack;
import net.minecraft.recipe.display.RecipeDisplay;
import net.minecraft.recipe.display.SlotDisplayContexts;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import net.minecraft.util.context.ContextParameterMap;
import java.util.ArrayList;
import java.util.List;

public class RecipeToast implements Toast {
	private static Identifier TEXTURE;
	private static long DEFAULT_DURATION_MS;
	private static Text TITLE;
	private static Text DESCRIPTION;
	private List<RecipeToast.DisplayItems> displayItems;
	private long startTime;
	private boolean justUpdated;
	private Toast.Visibility visibility;
	private int currentItemsDisplayed;
	public RecipeToast() { throw new UnsupportedOperationException(); }
	public Toast.Visibility getVisibility() { throw new UnsupportedOperationException(); }
	public void update(ToastManager manager, long time) { throw new UnsupportedOperationException(); }
	public void draw(DrawContext context, TextRenderer textRenderer, long startTime) { throw new UnsupportedOperationException(); }
	private void addRecipes(ItemStack categoryItem, ItemStack unlockedItem) { throw new UnsupportedOperationException(); }
	public static void show(ToastManager toastManager, RecipeDisplay display) { throw new UnsupportedOperationException(); }
	record DisplayItems(ItemStack categoryItem, ItemStack unlockedItem) {
	}
}
