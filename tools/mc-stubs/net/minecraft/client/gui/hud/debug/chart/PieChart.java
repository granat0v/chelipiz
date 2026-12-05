package net.minecraft.client.gui.hud.debug.chart;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.util.profiler.ProfileResult;
import net.minecraft.util.profiler.ProfilerTiming;
import org.jspecify.annotations.Nullable;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.List;
import java.util.Locale;

public class PieChart {
	public static int PIE_CHART_SIZE;
	public static int LEGEND_ENTRY_HEIGHT;
	private static int LEGEND_PADDING;
	private static int BACKGROUND_COLOR;
	private static int TEXT_COLOR;
	private static char PATH_SEPARATOR;
	private TextRenderer textRenderer;
	private ProfileResult profileResult;
	private String currentPath;
	private int bottomMargin;
	public PieChart(TextRenderer textRenderer) { throw new UnsupportedOperationException(); }
	public void setProfileResult(ProfileResult profileResult) { throw new UnsupportedOperationException(); }
	public void setBottomMargin(int bottomMargin) { throw new UnsupportedOperationException(); }
	public void render(DrawContext context) { throw new UnsupportedOperationException(); }
	public void select(int index) { throw new UnsupportedOperationException(); }
	public PieChart() {}
}
