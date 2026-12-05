package net.minecraft.client.gui.hud.debug.chart;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.util.math.ColorHelper;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.profiler.log.MultiValueDebugSampleLog;

public abstract class DebugChart {
	protected static int CHART_HEIGHT;
	protected static int CHART_SCALE;
	private static int BACKGROUND_COLOR;
	private static int LABEL_COLOR;
	protected TextRenderer textRenderer;
	protected MultiValueDebugSampleLog log;
	public DebugChart(TextRenderer textRenderer, MultiValueDebugSampleLog log) { throw new UnsupportedOperationException(); }
	public int getWidth(int centerX) { throw new UnsupportedOperationException(); }
	public int getHeight() { throw new UnsupportedOperationException(); }
	public void render(DrawContext context, int x, int width) { throw new UnsupportedOperationException(); }
	protected void drawBar(DrawContext context, int y, int x, int index) { throw new UnsupportedOperationException(); }
	protected void drawTotalBar(DrawContext context, int y, int x, int index) { throw new UnsupportedOperationException(); }
	protected void drawOverlayBar(DrawContext context, int y, int x, int index) { throw new UnsupportedOperationException(); }
	protected long get(int index) { throw new UnsupportedOperationException(); }
	protected void renderThresholds(DrawContext context, int x, int width, int height) { throw new UnsupportedOperationException(); }
	protected void drawBorderedText(DrawContext context, String text, int x, int y) { throw new UnsupportedOperationException(); }
	protected abstract String format(double value);
	protected abstract int getHeight(double value);
	protected abstract int getColor(long value);
	protected int getColor(double value, double min, int minColor, double median, int medianColor, double max, int maxColor) { throw new UnsupportedOperationException(); }
	public DebugChart() {}
}
