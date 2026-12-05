package net.minecraft.client.texture;

import com.google.common.cache.CacheBuilder;
import com.google.common.cache.CacheLoader;
import com.google.common.cache.LoadingCache;
import com.google.common.hash.Hashing;
import com.mojang.authlib.GameProfile;
import com.mojang.authlib.SignatureState;
import com.mojang.authlib.minecraft.MinecraftProfileTexture;
import com.mojang.authlib.minecraft.MinecraftProfileTexture.Type;
import com.mojang.authlib.minecraft.MinecraftProfileTextures;
import com.mojang.authlib.properties.Property;
import com.mojang.logging.LogUtils;
import it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.SharedConstants;
import net.minecraft.client.util.DefaultSkinHelper;
import net.minecraft.entity.player.PlayerSkinType;
import net.minecraft.entity.player.SkinTextures;
import net.minecraft.util.ApiServices;
import net.minecraft.util.AssetInfo;
import net.minecraft.util.Identifier;
import net.minecraft.util.Util;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import java.nio.file.Path;
import java.time.Duration;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executor;
import java.util.function.Supplier;

public class PlayerSkinProvider {
	static Logger LOGGER;
	private ApiServices apiServices;
	public PlayerSkinTextureDownloader downloader;
	private LoadingCache<Key, CompletableFuture<Optional<SkinTextures>>> cache;
	private FileCache skinCache;
	private FileCache capeCache;
	private FileCache elytraCache;
	public PlayerSkinProvider(Path cacheDirectory, ApiServices apiServices, PlayerSkinTextureDownloader downloader, Executor executor) { throw new UnsupportedOperationException(); }
	public Supplier<SkinTextures> supplySkinTextures(GameProfile profile, boolean requireSecure) { throw new UnsupportedOperationException(); }
	public CompletableFuture<Optional<SkinTextures>> fetchSkinTextures(GameProfile profile) { throw new UnsupportedOperationException(); }
	CompletableFuture<SkinTextures> fetchSkinTextures(UUID uuid, MinecraftProfileTextures textures) { throw new UnsupportedOperationException(); }
	class FileCache {
		private Path directory;
		private Type type;
		private Map<String, CompletableFuture<AssetInfo.TextureAsset>> hashToTexture;
		public FileCache(Path directory, Type type) { throw new UnsupportedOperationException(); }
		public CompletableFuture<AssetInfo.TextureAsset> get(MinecraftProfileTexture texture) { throw new UnsupportedOperationException(); }
		private CompletableFuture<AssetInfo.TextureAsset> store(MinecraftProfileTexture texture) { throw new UnsupportedOperationException(); }
		private Identifier getTexturePath(String hash) { throw new UnsupportedOperationException(); }
		public FileCache() {}
	}
	record Key(UUID profileId, Property packedTextures) {
	}
	public PlayerSkinProvider() {}
}
