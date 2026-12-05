package net.minecraft.client.gui.screen.world;

import com.google.common.hash.Hashing;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.texture.NativeImage;
import net.minecraft.client.texture.NativeImageBackedTexture;
import net.minecraft.client.texture.TextureManager;
import net.minecraft.util.Identifier;
import net.minecraft.util.Util;
import org.jspecify.annotations.Nullable;

public class WorldIcon implements AutoCloseable {
	private static Identifier UNKNOWN_SERVER_ID;
	private static int ICON_WIDTH;
	private static int ICON_HEIGHT;
	private TextureManager textureManager;
	private Identifier id;
	private NativeImageBackedTexture texture;
	private boolean closed;
	public WorldIcon(TextureManager textureManager, Identifier id) { throw new UnsupportedOperationException(); }
	public static WorldIcon forWorld(TextureManager textureManager, String worldName) { throw new UnsupportedOperationException(); }
	public static WorldIcon forServer(TextureManager textureManager, String serverAddress) { throw new UnsupportedOperationException(); }
	public void load(NativeImage image) { throw new UnsupportedOperationException(); }
	public void destroy() { throw new UnsupportedOperationException(); }
	public Identifier getTextureId() { throw new UnsupportedOperationException(); }
	public void close() { throw new UnsupportedOperationException(); }
	public boolean isClosed() { throw new UnsupportedOperationException(); }
	private void assertOpen() { throw new UnsupportedOperationException(); }
	public WorldIcon() {}
}
