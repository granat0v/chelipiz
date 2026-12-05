package net.minecraft.client.gui.tooltip;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.util.Identifier;
import org.jspecify.annotations.Nullable;

public class TooltipBackgroundRenderer {
	private static Identifier DEFAULT_BACKGROUND_TEXTURE;
	private static Identifier DEFAULT_FRAME_TEXTURE;
	public static int BACKGROUND_PADDING;
	public static int TOP_PADDING;
	public static int BOTTOM_PADDING;
	public static int LEFT_PADDING;
	public static int RIGHT_PADDING;
	private static int INNER_PADDING;
	private static int CORNER_SIZE;
	public static void render(DrawContext context, int x, int y, int width, int height, Identifier texture) { throw new UnsupportedOperationException(); }
	private static Identifier getBackgroundTexture(Identifier texture) { throw new UnsupportedOperationException(); }
	private static Identifier getFrameTexture(Identifier texture) { throw new UnsupportedOperationException(); }
}
