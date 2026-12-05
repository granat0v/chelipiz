package net.minecraft.client.gui.tooltip;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.text.OrderedText;

public class OrderedTextTooltipComponent implements TooltipComponent {
	private static int LINE_HEIGHT;
	private static int TEXT_COLOR;
	private OrderedText text;
	public OrderedTextTooltipComponent(OrderedText text) { throw new UnsupportedOperationException(); }
	public int getWidth(TextRenderer textRenderer) { throw new UnsupportedOperationException(); }
	public int getHeight(TextRenderer textRenderer) { throw new UnsupportedOperationException(); }
	public void drawText(DrawContext context, TextRenderer textRenderer, int x, int y) { throw new UnsupportedOperationException(); }
	public OrderedTextTooltipComponent() {}
}
