package net.minecraft.client.particle;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.Maps;
import com.mojang.logging.LogUtils;
import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.texture.AtlasManager;
import net.minecraft.client.texture.Sprite;
import net.minecraft.client.texture.SpriteLoader;
import net.minecraft.particle.ParticleEffect;
import net.minecraft.particle.ParticleType;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.registry.Registries;
import net.minecraft.resource.Resource;
import net.minecraft.resource.ResourceFinder;
import net.minecraft.resource.ResourceManager;
import net.minecraft.resource.ResourceReloader;
import net.minecraft.util.Atlases;
import net.minecraft.util.Identifier;
import net.minecraft.util.JsonHelper;
import net.minecraft.util.Util;
import net.minecraft.util.math.random.Random;
import net.minecraft.util.profiler.Profiler;
import net.minecraft.util.profiler.Profilers;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import java.io.IOException;
import java.io.Reader;
import java.util.*;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executor;
import java.util.stream.Collectors;

public class ParticleSpriteManager implements ResourceReloader {
	private static Logger LOGGER;
	private static ResourceFinder PARTICLE_RESOURCE_FINDER;
	private Map<Identifier, ParticleSpriteManager.SimpleSpriteProvider> spriteAwareParticleFactories;
	private Int2ObjectMap<ParticleFactory<?>> particleFactories;
	private Runnable onPreparedTask;
	public ParticleSpriteManager() { throw new UnsupportedOperationException(); }
	public void setOnPreparedTask(Runnable onPreparedTask) { throw new UnsupportedOperationException(); }
	private void init() { throw new UnsupportedOperationException(); }
	private <T extends ParticleEffect>void register(ParticleType<T> type, ParticleFactory<T> factory) { throw new UnsupportedOperationException(); }
	private <T extends ParticleEffect>void register(ParticleType<T> type, ParticleSpriteManager.SpriteAwareFactory<T> factory) { throw new UnsupportedOperationException(); }
	public CompletableFuture<Void> reload(ResourceReloader.Store store, Executor executor, ResourceReloader.Synchronizer synchronizer, Executor executor2) { throw new UnsupportedOperationException(); }
	private Optional<List<Identifier>> load(Identifier id, Resource resource) { throw new UnsupportedOperationException(); }
	public Int2ObjectMap<ParticleFactory<?>> getParticleFactories() { throw new UnsupportedOperationException(); }
	static class SimpleSpriteProvider implements SpriteProvider {
		private List<Sprite> sprites;
		public Sprite getSprite(int age, int maxAge) { throw new UnsupportedOperationException(); }
		public Sprite getSprite(Random random) { throw new UnsupportedOperationException(); }
		public Sprite getFirst() { throw new UnsupportedOperationException(); }
		public void setSprites(List<Sprite> sprites) { throw new UnsupportedOperationException(); }
	}
	interface SpriteAwareFactory<T> {
		ParticleFactory<T> create(SpriteProvider spriteProvider);
	}
}
