package net.minecraft.client.gui.screen.recipebook;

import it.unimi.dsi.fastutil.objects.Reference2ObjectArrayMap;
import it.unimi.dsi.fastutil.objects.Reference2ObjectMap;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.item.ItemStack;
import net.minecraft.recipe.display.SlotDisplay;
import net.minecraft.screen.slot.Slot;
import net.minecraft.util.context.ContextParameterMap;
import org.jspecify.annotations.Nullable;
import java.util.List;

public class GhostRecipe {
	private static int COLOR_GHOST_FILL;
	private static int COLOR_GHOST_OVERLAY;
	private static int RESULT_PADDING;
	private Reference2ObjectMap<Slot, GhostRecipe.CyclingItem> items;
	private CurrentIndexProvider currentIndexProvider;
	public GhostRecipe(CurrentIndexProvider currentIndexProvider) { throw new UnsupportedOperationException(); }
	public void clear() { throw new UnsupportedOperationException(); }
	private void addItems(Slot slot, ContextParameterMap context, SlotDisplay display, boolean resultSlot) { throw new UnsupportedOperationException(); }
	protected void addInputs(Slot slot, ContextParameterMap context, SlotDisplay display) { throw new UnsupportedOperationException(); }
	protected void addResults(Slot slot, ContextParameterMap context, SlotDisplay display) { throw new UnsupportedOperationException(); }
	public void draw(DrawContext context, MinecraftClient client, boolean resultHasPadding) { throw new UnsupportedOperationException(); }
	public void drawTooltip(DrawContext context, MinecraftClient client, int x, int y, Slot slot) { throw new UnsupportedOperationException(); }
	record CyclingItem(List<ItemStack> items, boolean isResultSlot) {
		public ItemStack get(int index) { throw new UnsupportedOperationException(); }
	}
	public GhostRecipe() {}
}
