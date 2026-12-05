package net.minecraft.client.gui.hud.debug.chart;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.util.profiler.log.MultiValueDebugSampleLog;
import java.util.Locale;

public class RenderingChart extends DebugChart {
	private static int TARGET_FPS_LOW;
	private static int TARGET_FPS_HIGH;
	private static double TARGET_FRAME_TIME_MS;
	private static int MAX_CUSTOM_FPS_LIMIT;
	private static int COLOR_GOOD;
	private static int COLOR_MEDIUM;
	private static int COLOR_BAD;
	private static int COLOR_FPS_LIMIT_LINE;
	public RenderingChart(TextRenderer textRenderer, MultiValueDebugSampleLog log) { throw new UnsupportedOperationException(); }
	protected void renderThresholds(DrawContext context, int x, int width, int height) { throw new UnsupportedOperationException(); }
	protected String format(double value) { throw new UnsupportedOperationException(); }
	protected int getHeight(double value) { throw new UnsupportedOperationException(); }
	protected int getColor(long value) { throw new UnsupportedOperationException(); }
	private static double toMillisecondsPerFrame(double nanosecondsPerFrame) { throw new UnsupportedOperationException(); }
	public RenderingChart() {}
}
