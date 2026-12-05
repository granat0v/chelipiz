package net.minecraft.client.gui.tooltip;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.item.tooltip.BundleTooltipData;
import net.minecraft.item.tooltip.TooltipData;
import net.minecraft.text.OrderedText;

public interface TooltipComponent {
	static TooltipComponent of(OrderedText text) { throw new UnsupportedOperationException(); }
	static TooltipComponent of(TooltipData tooltipData) { throw new UnsupportedOperationException(); }
	int getHeight(TextRenderer textRenderer);
	int getWidth(TextRenderer textRenderer);
	default boolean isSticky() { throw new UnsupportedOperationException(); }
	default void drawText(DrawContext context, TextRenderer textRenderer, int x, int y) { throw new UnsupportedOperationException(); }
	default void drawItems(TextRenderer textRenderer, int x, int y, int width, int height, DrawContext context) { throw new UnsupportedOperationException(); }
}
