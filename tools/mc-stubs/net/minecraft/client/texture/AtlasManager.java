package net.minecraft.client.texture;

import com.mojang.logging.LogUtils;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.render.TexturedRenderLayers;
import net.minecraft.client.resource.metadata.GuiResourceMetadata;
import net.minecraft.client.util.SpriteIdentifier;
import net.minecraft.resource.ResourceManager;
import net.minecraft.resource.ResourceReloader;
import net.minecraft.resource.metadata.ResourceMetadataSerializer;
import net.minecraft.util.Atlases;
import net.minecraft.util.Identifier;
import org.slf4j.Logger;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executor;
import java.util.function.BiConsumer;

public class AtlasManager implements ResourceReloader, SpriteHolder, AutoCloseable {
	private static Logger LOGGER;
	private static List<AtlasManager.Metadata> ATLAS_METADATA;
	public static ResourceReloader.Key<AtlasManager.Stitch> stitchKey;
	private Map<Identifier, AtlasManager.Entry> entriesByTextureId;
	private Map<Identifier, AtlasManager.Entry> entriesByDefinitionId;
	private Map<SpriteIdentifier, Sprite> sprites;
	private int mipmapLevels;
	public AtlasManager(TextureManager textureManager, int mipmapLevels) { throw new UnsupportedOperationException(); }
	public SpriteAtlasTexture getAtlasTexture(Identifier id) { throw new UnsupportedOperationException(); }
	public void acceptAtlasTextures(BiConsumer<Identifier, SpriteAtlasTexture> consumer) { throw new UnsupportedOperationException(); }
	public void setMipmapLevels(int mipmapLevels) { throw new UnsupportedOperationException(); }
	public void close() { throw new UnsupportedOperationException(); }
	public Sprite getSprite(SpriteIdentifier id) { throw new UnsupportedOperationException(); }
	public void prepareSharedState(ResourceReloader.Store store) { throw new UnsupportedOperationException(); }
	public CompletableFuture<Void> reload(ResourceReloader.Store store, Executor executor, ResourceReloader.Synchronizer synchronizer, Executor mainExecutor) { throw new UnsupportedOperationException(); }
	private void logDuplicates(AtlasManager.Stitch stitch) { throw new UnsupportedOperationException(); }
	record CompletableEntry(AtlasManager.Entry entry, CompletableFuture<SpriteLoader.StitchResult> preparations) {
		public void fillSpriteMap(Map<SpriteIdentifier, Sprite> sprites) { throw new UnsupportedOperationException(); }
	}
	record Entry(SpriteAtlasTexture atlas, AtlasManager.Metadata metadata) implements AutoCloseable {
		public void close() { throw new UnsupportedOperationException(); }
		CompletableFuture<SpriteLoader.StitchResult> load(ResourceManager manager, Executor executor, int mipLevel) { throw new UnsupportedOperationException(); }
	}
	public record Metadata(Identifier textureId, Identifier definitionId, boolean createMipmaps, Set<ResourceMetadataSerializer<?>> additionalMetadata) {
	}
	public static class Stitch {
		public List<AtlasManager.CompletableEntry> entries;
		private Map<Identifier, CompletableFuture<SpriteLoader.StitchResult>> preparations;
		public CompletableFuture<?> readyForUpload;
		public Stitch(List<AtlasManager.CompletableEntry> entries, Map<Identifier, CompletableFuture<SpriteLoader.StitchResult>> preparations, CompletableFuture<?> readyForUpload) { throw new UnsupportedOperationException(); }
		public Map<SpriteIdentifier, Sprite> createSpriteMap() { throw new UnsupportedOperationException(); }
		public CompletableFuture<SpriteLoader.StitchResult> getPreparations(Identifier atlasTextureId) { throw new UnsupportedOperationException(); }
		public Stitch() {}
	}
	public AtlasManager() {}
}
