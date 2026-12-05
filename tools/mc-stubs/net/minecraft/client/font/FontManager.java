package net.minecraft.client.font;

import com.google.common.collect.Lists;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonElement;
import com.google.gson.JsonParseException;
import com.mojang.datafixers.util.Either;
import com.mojang.datafixers.util.Pair;
import com.mojang.logging.LogUtils;
import com.mojang.serialization.Codec;
import com.mojang.serialization.JsonOps;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import it.unimi.dsi.fastutil.ints.IntOpenHashSet;
import it.unimi.dsi.fastutil.ints.IntSet;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.GameOptions;
import net.minecraft.client.texture.AtlasManager;
import net.minecraft.client.texture.PlayerSkinCache;
import net.minecraft.client.texture.SpriteAtlasGlyphs;
import net.minecraft.client.texture.TextureManager;
import net.minecraft.resource.*;
import net.minecraft.text.StyleSpriteSource;
import net.minecraft.util.Identifier;
import net.minecraft.util.Util;
import net.minecraft.util.profiler.Profiler;
import net.minecraft.util.profiler.Profilers;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import java.io.Reader;
import java.util.*;
import java.util.Map.Entry;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executor;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.stream.Stream;

public class FontManager implements ResourceReloader, AutoCloseable {
	static Logger LOGGER;
	private static String FONTS_JSON;
	public static Identifier MISSING_STORAGE_ID;
	private static ResourceFinder FINDER;
	private static Gson GSON;
	public FontStorage missingStorage;
	private List<Font> fonts;
	private Map<Identifier, FontStorage> fontStorages;
	private TextureManager textureManager;
	private FontManager.Fonts anyFonts;
	private FontManager.Fonts advanceValidatedFonts;
	private AtlasManager atlasManager;
	private Map<Identifier, SpriteAtlasGlyphs> spriteGlyphs;
	public PlayerHeadGlyphs playerHeadGlyphs;
	public FontManager(TextureManager textureManager, AtlasManager atlasManager, PlayerSkinCache playerSkinCache) { throw new UnsupportedOperationException(); }
	private FontStorage createFontStorage(Identifier fontId, List<Font.FontFilterPair> allFonts, Set<FontFilterType> filters) { throw new UnsupportedOperationException(); }
	private static Font.FontFilterPair createEmptyFont() { throw new UnsupportedOperationException(); }
	public CompletableFuture<Void> reload(ResourceReloader.Store store, Executor executor, ResourceReloader.Synchronizer synchronizer, Executor executor2) { throw new UnsupportedOperationException(); }
	private CompletableFuture<FontManager.ProviderIndex> loadIndex(ResourceManager resourceManager, Executor executor) { throw new UnsupportedOperationException(); }
	private CompletableFuture<Optional<Font>> load(FontManager.FontKey key, FontLoader.Loadable loadable, ResourceManager resourceManager, Executor executor) { throw new UnsupportedOperationException(); }
	private Map<Identifier, List<Font.FontFilterPair>> getRequiredFontProviders(List<FontManager.FontEntry> entries) { throw new UnsupportedOperationException(); }
	private void insertFont(List<Font.FontFilterPair> fonts, Font.FontFilterPair font) { throw new UnsupportedOperationException(); }
	private static Set<FontFilterType> getActiveFilters(GameOptions options) { throw new UnsupportedOperationException(); }
	private void reload(FontManager.ProviderIndex index, Profiler profiler) { throw new UnsupportedOperationException(); }
	public void setActiveFilters(GameOptions options) { throw new UnsupportedOperationException(); }
	private static List<Pair<FontManager.FontKey, FontLoader.Provider>> loadFontProviders(List<Resource> fontResources, Identifier id) { throw new UnsupportedOperationException(); }
	public TextRenderer createTextRenderer() { throw new UnsupportedOperationException(); }
	public TextRenderer createAdvanceValidatingTextRenderer() { throw new UnsupportedOperationException(); }
	FontStorage getStorageInternal(Identifier id) { throw new UnsupportedOperationException(); }
	GlyphProvider getSpriteGlyphs(StyleSpriteSource.Sprite description) { throw new UnsupportedOperationException(); }
	public void close() { throw new UnsupportedOperationException(); }
	record Builder(FontManager.FontKey id, FontFilterType.FilterMap filter, Either<CompletableFuture<Optional<Font>>, Identifier> result) {
		public Optional<List<Font.FontFilterPair>> build(Function<Identifier, List<Font.FontFilterPair>> fontRetriever) { throw new UnsupportedOperationException(); }
		private Font.FontFilterPair applyFilter(Font.FontFilterPair font) { throw new UnsupportedOperationException(); }
	}
	record FontEntry(Identifier fontId, List<FontManager.Builder> builders, Set<Identifier> dependencies) implements DependencyTracker.Dependencies<Identifier> {
		public void addReferenceBuilder(FontManager.FontKey key, FontFilterType.FilterMap filters, FontLoader.Reference reference) { throw new UnsupportedOperationException(); }
		public void addBuilder(FontManager.FontKey key, FontFilterType.FilterMap filters, CompletableFuture<Optional<Font>> fontFuture) { throw new UnsupportedOperationException(); }
		private Stream<CompletableFuture<Optional<Font>>> getImmediateProviders() { throw new UnsupportedOperationException(); }
		public Optional<List<Font.FontFilterPair>> getRequiredFontProviders(Function<Identifier, List<Font.FontFilterPair>> fontRetriever) { throw new UnsupportedOperationException(); }
		public void forDependencies(Consumer<Identifier> callback) { throw new UnsupportedOperationException(); }
		public void forOptionalDependencies(Consumer<Identifier> callback) { throw new UnsupportedOperationException(); }
	}
	record FontKey(Identifier fontId, String pack, int index) {
		public String toString() { throw new UnsupportedOperationException(); }
	}
	class Fonts implements TextRenderer.GlyphsProvider, AutoCloseable {
		private boolean advanceValidating;
		private FontManager.Fonts.Cached cached;
		private EffectGlyph rectangle;
		public Fonts(boolean advanceValidating) { throw new UnsupportedOperationException(); }
		public void clear() { throw new UnsupportedOperationException(); }
		public void close() { throw new UnsupportedOperationException(); }
		private GlyphProvider getGlyphsImpl(StyleSpriteSource source) { throw new UnsupportedOperationException(); }
		public GlyphProvider getGlyphs(StyleSpriteSource source) { throw new UnsupportedOperationException(); }
		public EffectGlyph getRectangleGlyph() { throw new UnsupportedOperationException(); }
		record Cached(StyleSpriteSource source, GlyphProvider glyphs) {
		}
		public Fonts() {}
	}
	record ProviderIndex(Map<Identifier, List<Font.FontFilterPair>> fontSets, List<Font> allProviders) {
	}
	record Providers(List<FontLoader.Provider> providers) {
		public static Codec<FontManager.Providers> CODEC;
	}
	public FontManager() {}
}
