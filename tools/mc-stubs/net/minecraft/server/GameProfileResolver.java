package net.minecraft.server;

import com.google.common.cache.CacheBuilder;
import com.google.common.cache.CacheLoader;
import com.google.common.cache.LoadingCache;
import com.mojang.authlib.GameProfile;
import com.mojang.authlib.minecraft.MinecraftSessionService;
import com.mojang.authlib.yggdrasil.ProfileResult;
import com.mojang.datafixers.util.Either;
import net.minecraft.util.NameToIdCache;
import net.minecraft.util.StringHelper;
import java.time.Duration;
import java.util.Optional;
import java.util.UUID;

public interface GameProfileResolver {
	Optional<GameProfile> getProfileByName(String name);
	Optional<GameProfile> getProfileById(UUID id);
	default Optional<GameProfile> getProfile(Either<String, UUID> either) { throw new UnsupportedOperationException(); }
	class CachedSessionProfileResolver implements GameProfileResolver {
		private static Duration CACHE_EXPIRY;
		private static long CACHE_MAX_SIZE;
		private LoadingCache<String, Optional<GameProfile>> nameCache;
		public LoadingCache<UUID, Optional<GameProfile>> idCache;
		public CachedSessionProfileResolver(MinecraftSessionService sessionService, NameToIdCache cache) { throw new UnsupportedOperationException(); }
		public Optional<GameProfile> getProfileByName(String name) { throw new UnsupportedOperationException(); }
		public Optional<GameProfile> getProfileById(UUID id) { throw new UnsupportedOperationException(); }
		public CachedSessionProfileResolver() {}
	}
}
