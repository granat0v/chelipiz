package net.minecraft.client.gui.hud.debug.chart;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.profiler.log.MultiValueDebugSampleLog;
import java.util.Locale;

public class PacketSizeChart extends DebugChart {
	private static int INCOMING_COLOR;
	private static int OUTGOING_COLOR;
	private static int ERROR_COLOR;
	private static int ONE_KILOBYTE;
	private static int ONE_MEGABYTE;
	private static int MAX_PACKET_SIZE;
	private static double MEGABYTE_THRESHOLD;
	private static double KILOBYTE_THRESHOLD;
	private static double TICKS_PER_SECOND;
	public PacketSizeChart(TextRenderer textRenderer, MultiValueDebugSampleLog log) { throw new UnsupportedOperationException(); }
	protected void renderThresholds(DrawContext context, int x, int width, int height) { throw new UnsupportedOperationException(); }
	private void drawSizeBar(DrawContext context, int x, int width, int height, int bytes) { throw new UnsupportedOperationException(); }
	private void drawSizeBar(DrawContext context, int x, int width, int y, String label) { throw new UnsupportedOperationException(); }
	protected String format(double value) { throw new UnsupportedOperationException(); }
	private static String formatBytesPerSecond(double value) { throw new UnsupportedOperationException(); }
	protected int getHeight(double value) { throw new UnsupportedOperationException(); }
	private static int calculateHeight(double value) { throw new UnsupportedOperationException(); }
	protected int getColor(long value) { throw new UnsupportedOperationException(); }
	private static double toBytesPerSecond(double bytesPerTick) { throw new UnsupportedOperationException(); }
	public PacketSizeChart() {}
}
