package net.minecraft.client.gui.tooltip;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.gui.ScreenRect;
import org.joml.Vector2i;
import org.joml.Vector2ic;

public class FocusedTooltipPositioner implements TooltipPositioner {
	private static int MARGIN;
	private static int EDGE_PADDING;
	private static int EXTRA_PIXEL;
	private ScreenRect focus;
	public FocusedTooltipPositioner(ScreenRect focus) { throw new UnsupportedOperationException(); }
	public Vector2ic getPosition(int screenWidth, int screenHeight, int x, int y, int width, int height) { throw new UnsupportedOperationException(); }
	public FocusedTooltipPositioner() {}
}
