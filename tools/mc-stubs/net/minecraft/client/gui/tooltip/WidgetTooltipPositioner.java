package net.minecraft.client.gui.tooltip;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.gui.ScreenRect;
import net.minecraft.util.math.MathHelper;
import org.joml.Vector2i;
import org.joml.Vector2ic;

public class WidgetTooltipPositioner implements TooltipPositioner {
	private static int SCREEN_EDGE_MARGIN;
	private static int HORIZONTAL_OFFSET;
	private static int MIN_LEFT_MARGIN;
	public static int VERTICAL_OFFSET;
	public static int TOOLTIP_EDGE_MARGIN;
	private static float LERP_MIN_OFFSET;
	private ScreenRect focus;
	public WidgetTooltipPositioner(ScreenRect focus) { throw new UnsupportedOperationException(); }
	public Vector2ic getPosition(int screenWidth, int screenHeight, int x, int y, int width, int height) { throw new UnsupportedOperationException(); }
	private static int getOffsetY(int tooltipY, int widgetY, int widgetHeight) { throw new UnsupportedOperationException(); }
	public WidgetTooltipPositioner() {}
}
