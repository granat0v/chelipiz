package net.minecraft.client.gui.tooltip;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.BundleContentsComponent;
import net.minecraft.item.ItemStack;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.MathHelper;
import org.apache.commons.lang3.math.Fraction;
import org.jspecify.annotations.Nullable;
import java.util.List;

public class BundleTooltipComponent implements TooltipComponent {
	private static Identifier BUNDLE_PROGRESS_BAR_BORDER_TEXTURE;
	private static Identifier BUNDLE_PROGRESS_BAR_FILL_TEXTURE;
	private static Identifier BUNDLE_PROGRESS_BAR_FULL_TEXTURE;
	private static Identifier BUNDLE_SLOT_HIGHLIGHT_BACK_TEXTURE;
	private static Identifier BUNDLE_SLOT_HIGHLIGHT_FRONT_TEXTURE;
	private static Identifier BUNDLE_SLOT_BACKGROUND_TEXTURE;
	private static int SLOTS_PER_ROW;
	private static int MAX_VISIBLE_SLOTS;
	private static int SLOT_DIMENSION;
	private static int ROW_WIDTH;
	private static int ITEM_SLOT_OFFSET;
	private static int PROGRESS_BAR_LABEL_CENTER_X;
	private static int PROGRESS_BAR_LABEL_Y;
	private static int PROGRESS_BAR_HEIGHT;
	private static int PROGRESS_BAR_OUTER_WIDTH;
	private static int PROGRESS_BAR_FILL_WIDTH;
	private static int PROGRESS_BAR_MARGIN_TOP;
	private static int TOOLTIP_BOTTOM_PADDING;
	private static int SELECTED_ITEM_TOOLTIP_OFFSET_Y;
	private static int SELECTED_ITEM_TOOLTIP_OFFSET_X;
	private static int OVERFLOW_TEXT_OFFSET_X;
	private static int OVERFLOW_TEXT_OFFSET_Y;
	private static int DESCRIPTION_LINE_HEIGHT;
	private static int DESCRIPTION_TEXT_COLOR;
	private static int TOOLTIP_TEXT_COLOR;
	private static Text BUNDLE_FULL;
	private static Text BUNDLE_EMPTY;
	private static Text BUNDLE_EMPTY_DESCRIPTION;
	private BundleContentsComponent bundleContents;
	public BundleTooltipComponent(BundleContentsComponent bundleContents) { throw new UnsupportedOperationException(); }
	public int getHeight(TextRenderer textRenderer) { throw new UnsupportedOperationException(); }
	public int getWidth(TextRenderer textRenderer) { throw new UnsupportedOperationException(); }
	public boolean isSticky() { throw new UnsupportedOperationException(); }
	private static int getHeightOfEmpty(TextRenderer textRenderer) { throw new UnsupportedOperationException(); }
	private int getHeightOfNonEmpty() { throw new UnsupportedOperationException(); }
	private int getRowsHeight() { throw new UnsupportedOperationException(); }
	private int getXMargin(int width) { throw new UnsupportedOperationException(); }
	private int getRows() { throw new UnsupportedOperationException(); }
	private int getNumVisibleSlots() { throw new UnsupportedOperationException(); }
	public void drawItems(TextRenderer textRenderer, int x, int y, int width, int height, DrawContext context) { throw new UnsupportedOperationException(); }
	private void drawEmptyTooltip(TextRenderer textRenderer, int x, int y, int width, DrawContext context) { throw new UnsupportedOperationException(); }
	private void drawNonEmptyTooltip(TextRenderer textRenderer, int x, int y, int width, DrawContext context) { throw new UnsupportedOperationException(); }
	private List<ItemStack> firstStacksInContents(int numberOfStacksShown) { throw new UnsupportedOperationException(); }
	private static boolean shouldDrawExtraItemsCount(boolean hasMoreItems, int column, int row) { throw new UnsupportedOperationException(); }
	private static boolean shouldDrawItem(List<ItemStack> items, int itemIndex) { throw new UnsupportedOperationException(); }
	private int numContentItemsAfter(List<ItemStack> items) { throw new UnsupportedOperationException(); }
	private void drawItem(int index, int x, int y, List<ItemStack> stacks, int seed, TextRenderer textRenderer, DrawContext drawContext) { throw new UnsupportedOperationException(); }
	private static void drawExtraItemsCount(int x, int y, int numExtra, TextRenderer textRenderer, DrawContext drawContext) { throw new UnsupportedOperationException(); }
	private void drawSelectedItemTooltip(TextRenderer textRenderer, DrawContext drawContext, int x, int y, int width) { throw new UnsupportedOperationException(); }
	private void drawProgressBar(int x, int y, TextRenderer textRenderer, DrawContext drawContext) { throw new UnsupportedOperationException(); }
	private static void drawEmptyDescription(int x, int y, TextRenderer textRenderer, DrawContext drawContext) { throw new UnsupportedOperationException(); }
	private static int getDescriptionHeight(TextRenderer textRenderer) { throw new UnsupportedOperationException(); }
	private int getProgressBarFill() { throw new UnsupportedOperationException(); }
	private Identifier getProgressBarFillTexture() { throw new UnsupportedOperationException(); }
	private Text getProgressBarLabel() { throw new UnsupportedOperationException(); }
	public BundleTooltipComponent() {}
}
