package net.minecraft.client.gui.hud.debug.chart;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.util.profiler.log.MultiValueDebugSampleLog;
import java.util.Locale;

public class PingChart extends DebugChart {
	private static int MAX_PING_MS;
	private static int GOOD_PING_MS;
	private static int COLOR_GOOD;
	private static int COLOR_MEDIUM;
	private static int COLOR_BAD;
	public PingChart(TextRenderer textRenderer, MultiValueDebugSampleLog log) { throw new UnsupportedOperationException(); }
	protected void renderThresholds(DrawContext context, int x, int width, int height) { throw new UnsupportedOperationException(); }
	protected String format(double value) { throw new UnsupportedOperationException(); }
	protected int getHeight(double value) { throw new UnsupportedOperationException(); }
	protected int getColor(long value) { throw new UnsupportedOperationException(); }
	public PingChart() {}
}
