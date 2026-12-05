package net.minecraft.client.gui;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.ColorHelper;
import net.minecraft.util.math.random.Random;

public class LogoDrawer {
	public static Identifier LOGO_TEXTURE;
	public static Identifier MINCERAFT_TEXTURE;
	public static Identifier EDITION_TEXTURE;
	public static int LOGO_REGION_WIDTH;
	public static int LOGO_REGION_HEIGHT;
	private static int LOGO_TEXTURE_WIDTH;
	private static int LOGO_TEXTURE_HEIGHT;
	private static int EDITION_REGION_WIDTH;
	private static int EDITION_REGION_HEIGHT;
	private static int EDITION_TEXTURE_WIDTH;
	private static int EDITION_TEXTURE_HEIGHT;
	public static int LOGO_BASE_Y;
	private static int LOGO_AND_EDITION_OVERLAP;
	private boolean minceraft;
	private boolean ignoreAlpha;
	public LogoDrawer(boolean ignoreAlpha) { throw new UnsupportedOperationException(); }
	public void draw(DrawContext context, int screenWidth, float alpha) { throw new UnsupportedOperationException(); }
	public void draw(DrawContext context, int screenWidth, float alpha, int y) { throw new UnsupportedOperationException(); }
	public boolean shouldIgnoreAlpha() { throw new UnsupportedOperationException(); }
	public LogoDrawer() {}
}
