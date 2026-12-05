package net.minecraft.client.texture;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.util.Identifier;

public final class MissingSprite {
	private static int WIDTH;
	private static int HEIGHT;
	private static String MISSINGNO_ID;
	private static Identifier MISSINGNO;
	public static NativeImage createImage() { throw new UnsupportedOperationException(); }
	public static NativeImage createImage(int width, int height) { throw new UnsupportedOperationException(); }
	public static SpriteContents createSpriteContents() { throw new UnsupportedOperationException(); }
	public static Identifier getMissingSpriteId() { throw new UnsupportedOperationException(); }
}
