package net.minecraft.client.texture;

import com.mojang.logging.LogUtils;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.realms.gui.screen.BuyRealmsScreen;
import net.minecraft.resource.ResourceManager;
import net.minecraft.resource.ResourceReloader;
import net.minecraft.util.Identifier;
import net.minecraft.util.crash.CrashException;
import net.minecraft.util.crash.CrashReport;
import net.minecraft.util.crash.CrashReportSection;
import org.slf4j.Logger;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executor;

public class TextureManager implements ResourceReloader, AutoCloseable {
	private static Logger LOGGER;
	public static Identifier MISSING_IDENTIFIER;
	private Map<Identifier, AbstractTexture> textures;
	private Set<TextureTickListener> tickListeners;
	private ResourceManager resourceContainer;
	public TextureManager(ResourceManager resourceManager) { throw new UnsupportedOperationException(); }
	public void registerTexture(Identifier id, ReloadableTexture texture) { throw new UnsupportedOperationException(); }
	private TextureContents loadTexture(Identifier id, ReloadableTexture texture) { throw new UnsupportedOperationException(); }
	public void registerTexture(Identifier id) { throw new UnsupportedOperationException(); }
	public void registerTexture(Identifier id, AbstractTexture texture) { throw new UnsupportedOperationException(); }
	private void closeTexture(Identifier id, AbstractTexture texture) { throw new UnsupportedOperationException(); }
	public AbstractTexture getTexture(Identifier id) { throw new UnsupportedOperationException(); }
	public void tick() { throw new UnsupportedOperationException(); }
	public void destroyTexture(Identifier id) { throw new UnsupportedOperationException(); }
	public void close() { throw new UnsupportedOperationException(); }
	public CompletableFuture<Void> reload(ResourceReloader.Store store, Executor executor, ResourceReloader.Synchronizer synchronizer, Executor executor2) { throw new UnsupportedOperationException(); }
	public void dumpDynamicTextures(Path path) { throw new UnsupportedOperationException(); }
	private static TextureContents loadTexture(ResourceManager resourceManager, Identifier textureId, ReloadableTexture texture) throws IOException { throw new UnsupportedOperationException(); }
	private static TextureManager.ReloadedTexture reloadTexture(ResourceManager resourceManager, Identifier textureId, ReloadableTexture texture, Executor prepareExecutor) { throw new UnsupportedOperationException(); }
	record ReloadedTexture(ReloadableTexture texture, CompletableFuture<TextureContents> newContents) {
	}
	public TextureManager() {}
}
