package net.minecraft.client.gui.hud.bar;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.render.RenderTickCounter;
import net.minecraft.client.util.Window;
import net.minecraft.text.Text;

public interface Bar {
	public static final int WIDTH = 0;
	public static final int HEIGHT = 0;
	public static final int VERTICAL_OFFSET = 0;
	public static final int XP_TEXT_OUTLINE_COLOR = 0;
	public static final int XP_TEXT_COLOR = 0;
	public static final int XP_TEXT_BOTTOM_OFFSET = 0;
	public static final Bar EMPTY = null;
	default int getCenterX(Window window) { throw new UnsupportedOperationException(); }
	default int getCenterY(Window window) { throw new UnsupportedOperationException(); }
	void renderBar(DrawContext context, RenderTickCounter tickCounter);
	void renderAddons(DrawContext context, RenderTickCounter tickCounter);
	static void drawExperienceLevel(DrawContext context, TextRenderer textRenderer, int level) { throw new UnsupportedOperationException(); }
}
