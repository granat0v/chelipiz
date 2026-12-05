package net.minecraft.client.gui.tooltip;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import org.joml.Vector2i;
import org.joml.Vector2ic;

public class HoveredTooltipPositioner implements TooltipPositioner {
	public static TooltipPositioner INSTANCE;
	private static int CURSOR_OFFSET_X;
	private static int CURSOR_OFFSET_Y;
	private static int OVERFLOW_SHIFT_X;
	private static int MIN_LEFT_MARGIN;
	private static int BOTTOM_GAP;
	public HoveredTooltipPositioner() { throw new UnsupportedOperationException(); }
	public Vector2ic getPosition(int screenWidth, int screenHeight, int x, int y, int width, int height) { throw new UnsupportedOperationException(); }
	private void preventOverflow(int screenWidth, int screenHeight, Vector2i pos, int width, int height) { throw new UnsupportedOperationException(); }
}
