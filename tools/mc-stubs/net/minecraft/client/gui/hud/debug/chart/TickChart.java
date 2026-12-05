package net.minecraft.client.gui.hud.debug.chart;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.util.TimeHelper;
import net.minecraft.util.profiler.ServerTickType;
import net.minecraft.util.profiler.log.MultiValueDebugSampleLog;
import java.util.Locale;
import java.util.function.Supplier;

public class TickChart extends DebugChart {
	private static int TICK_SERVER_COLOR;
	private static int SCHEDULED_TASKS_COLOR;
	private static int OTHER_TASKS_COLOR;
	private static int COLOR_GOOD;
	private static int COLOR_MEDIUM;
	private static int COLOR_BAD;
	private Supplier<Float> millisPerTickSupplier;
	public TickChart(TextRenderer textRenderer, MultiValueDebugSampleLog log, Supplier<Float> millisPerTickSupplier) { throw new UnsupportedOperationException(); }
	protected void renderThresholds(DrawContext context, int x, int width, int height) { throw new UnsupportedOperationException(); }
	protected void drawOverlayBar(DrawContext context, int y, int x, int index) { throw new UnsupportedOperationException(); }
	protected long get(int index) { throw new UnsupportedOperationException(); }
	protected String format(double value) { throw new UnsupportedOperationException(); }
	protected int getHeight(double value) { throw new UnsupportedOperationException(); }
	protected int getColor(long value) { throw new UnsupportedOperationException(); }
	private static double toMillisecondsPerTick(double nanosecondsPerTick) { throw new UnsupportedOperationException(); }
	public TickChart() {}
}
