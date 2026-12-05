package net.minecraft.client.gui.widget;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.font.Alignment;
import net.minecraft.client.font.DrawnTextConsumer;
import net.minecraft.client.font.MultilineText;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.text.Text;
import net.minecraft.util.CachedMapper;
import net.minecraft.util.Util;
import java.util.OptionalInt;

public class MultilineTextWidget extends AbstractTextWidget {
	private static int LINE_HEIGHT;
	private OptionalInt maxWidth;
	private OptionalInt maxRows;
	private CachedMapper<MultilineTextWidget.CacheKey, MultilineText> cacheKeyToText;
	private boolean centered;
	public MultilineTextWidget(Text message, TextRenderer textRenderer) { throw new UnsupportedOperationException(); }
	public MultilineTextWidget(int x, int y, Text message, TextRenderer textRenderer) { throw new UnsupportedOperationException(); }
	public MultilineTextWidget setMaxWidth(int maxWidth) { throw new UnsupportedOperationException(); }
	public MultilineTextWidget setMaxRows(int maxRows) { throw new UnsupportedOperationException(); }
	public MultilineTextWidget setCentered(boolean centered) { throw new UnsupportedOperationException(); }
	public int getWidth() { throw new UnsupportedOperationException(); }
	public int getHeight() { throw new UnsupportedOperationException(); }
	public void draw(DrawnTextConsumer textConsumer) { throw new UnsupportedOperationException(); }
	protected int getTextX() { throw new UnsupportedOperationException(); }
	protected int getTextY() { throw new UnsupportedOperationException(); }
	private MultilineTextWidget.CacheKey getCacheKey() { throw new UnsupportedOperationException(); }
	record CacheKey(Text message, int maxWidth, OptionalInt maxRows) {
	}
	public MultilineTextWidget() {}
}
