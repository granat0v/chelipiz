package net.minecraft.client.gui;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.entity.player.SkinTextures;
import net.minecraft.util.Identifier;

public class PlayerSkinDrawer {
	public static int FACE_WIDTH;
	public static int FACE_HEIGHT;
	public static int FACE_X;
	public static int FACE_Y;
	public static int FACE_OVERLAY_X;
	public static int FACE_OVERLAY_Y;
	public static int SKIN_TEXTURE_SIZE;
	public static int SKIN_RENDER_SIZE;
	public static int SKIN_TEXTURE_WIDTH;
	public static int SKIN_TEXTURE_HEIGHT;
	public static void draw(DrawContext context, SkinTextures textures, int x, int y, int size) { throw new UnsupportedOperationException(); }
	public static void draw(DrawContext context, SkinTextures textures, int x, int y, int size, int color) { throw new UnsupportedOperationException(); }
	public static void draw(DrawContext context, Identifier texture, int x, int y, int size, boolean hatVisible, boolean upsideDown, int color) { throw new UnsupportedOperationException(); }
	private static void drawHat(DrawContext context, Identifier texture, int x, int y, int size, boolean upsideDown, int color) { throw new UnsupportedOperationException(); }
}
