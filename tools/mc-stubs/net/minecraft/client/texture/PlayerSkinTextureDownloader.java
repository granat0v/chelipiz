package net.minecraft.client.texture;

import com.mojang.logging.LogUtils;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.util.AssetInfo;
import net.minecraft.util.Identifier;
import net.minecraft.util.Util;
import net.minecraft.util.math.ColorHelper;
import net.minecraft.util.path.PathUtil;
import org.slf4j.Logger;
import java.io.IOException;
import java.io.InputStream;
import java.io.UncheckedIOException;
import java.net.HttpURLConnection;
import java.net.Proxy;
import java.net.URI;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executor;

public class PlayerSkinTextureDownloader {
	private static Logger LOGGER;
	private static int SKIN_WIDTH;
	private static int SKIN_HEIGHT;
	private static int OLD_SKIN_HEIGHT;
	private Proxy proxy;
	private TextureManager textureManager;
	private Executor executor;
	public PlayerSkinTextureDownloader(Proxy proxy, TextureManager textureManager, Executor executor) { throw new UnsupportedOperationException(); }
	public CompletableFuture<AssetInfo.TextureAsset> downloadAndRegisterTexture(Identifier id, Path path, String url, boolean remap) { throw new UnsupportedOperationException(); }
	private NativeImage download(Path path, String url) throws IOException { throw new UnsupportedOperationException(); }
	private CompletableFuture<AssetInfo.TextureAsset> registerTexture(AssetInfo.TextureAsset textureAsset, NativeImage image) { throw new UnsupportedOperationException(); }
	private static NativeImage remapTexture(NativeImage image, String uri) { throw new UnsupportedOperationException(); }
	private static void stripColor(NativeImage image, int x1, int y1, int x2, int y2) { throw new UnsupportedOperationException(); }
	private static void stripAlpha(NativeImage image, int x1, int y1, int x2, int y2) { throw new UnsupportedOperationException(); }
	public PlayerSkinTextureDownloader() {}
}
