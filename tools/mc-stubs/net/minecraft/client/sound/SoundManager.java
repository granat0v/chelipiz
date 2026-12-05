package net.minecraft.client.sound;

import com.google.common.collect.Maps;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;
import com.mojang.logging.LogUtils;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.SharedConstants;
import net.minecraft.client.option.GameOptions;
import net.minecraft.client.render.Camera;
import net.minecraft.registry.Registries;
import net.minecraft.resource.Resource;
import net.minecraft.resource.ResourceFactory;
import net.minecraft.resource.ResourceManager;
import net.minecraft.resource.SinglePreparationResourceReloader;
import net.minecraft.sound.SoundCategory;
import net.minecraft.text.Texts;
import net.minecraft.util.Identifier;
import net.minecraft.util.JsonHelper;
import net.minecraft.util.math.floatprovider.ConstantFloatProvider;
import net.minecraft.util.math.floatprovider.MultipliedFloatSupplier;
import net.minecraft.util.math.random.Random;
import net.minecraft.util.profiler.Profiler;
import net.minecraft.util.profiler.ScopedProfiler;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import java.io.IOException;
import java.io.Reader;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;

public class SoundManager extends SinglePreparationResourceReloader<SoundManager.SoundList> {
	public static Identifier EMPTY_ID;
	public static Sound MISSING_SOUND;
	public static Identifier INTENTIONALLY_EMPTY_ID;
	public static WeightedSoundSet INTENTIONALLY_EMPTY_SOUND_SET;
	public static Sound INTENTIONALLY_EMPTY_SOUND;
	static Logger LOGGER;
	private static String SOUNDS_JSON;
	private static Gson GSON;
	private static TypeToken<Map<String, SoundEntry>> TYPE;
	private Map<Identifier, WeightedSoundSet> sounds;
	private SoundSystem soundSystem;
	private Map<Identifier, Resource> soundResources;
	public SoundManager(GameOptions gameOptions) { throw new UnsupportedOperationException(); }
	protected SoundManager.SoundList prepare(ResourceManager resourceManager, Profiler profiler) { throw new UnsupportedOperationException(); }
	protected void apply(SoundManager.SoundList soundList, ResourceManager resourceManager, Profiler profiler) { throw new UnsupportedOperationException(); }
	public List<String> getSoundDevices() { throw new UnsupportedOperationException(); }
	public SoundListenerTransform getListenerTransform() { throw new UnsupportedOperationException(); }
	static boolean isSoundResourcePresent(Sound sound, Identifier id, ResourceFactory resourceFactory) { throw new UnsupportedOperationException(); }
	public WeightedSoundSet get(Identifier id) { throw new UnsupportedOperationException(); }
	public Collection<Identifier> getKeys() { throw new UnsupportedOperationException(); }
	public void playNextTick(TickableSoundInstance sound) { throw new UnsupportedOperationException(); }
	public SoundSystem.PlayResult play(SoundInstance sound) { throw new UnsupportedOperationException(); }
	public void play(SoundInstance sound, int delay) { throw new UnsupportedOperationException(); }
	public void updateListenerPosition(Camera camera) { throw new UnsupportedOperationException(); }
	public void pauseAllExcept(SoundCategory... categories) { throw new UnsupportedOperationException(); }
	public void stopAll() { throw new UnsupportedOperationException(); }
	public void close() { throw new UnsupportedOperationException(); }
	public void stopAbruptly() { throw new UnsupportedOperationException(); }
	public void tick(boolean paused) { throw new UnsupportedOperationException(); }
	public void resumeAll() { throw new UnsupportedOperationException(); }
	public void refreshSoundVolumes(SoundCategory category) { throw new UnsupportedOperationException(); }
	public void stop(SoundInstance sound) { throw new UnsupportedOperationException(); }
	public void setVolume(SoundCategory category, float volume) { throw new UnsupportedOperationException(); }
	public boolean isPlaying(SoundInstance sound) { throw new UnsupportedOperationException(); }
	public void registerListener(SoundInstanceListener listener) { throw new UnsupportedOperationException(); }
	public void unregisterListener(SoundInstanceListener listener) { throw new UnsupportedOperationException(); }
	public void stopSounds(Identifier id, SoundCategory soundCategory) { throw new UnsupportedOperationException(); }
	public String getDebugString() { throw new UnsupportedOperationException(); }
	public void reloadSounds() { throw new UnsupportedOperationException(); }
	protected static class SoundList {
		public Map<Identifier, WeightedSoundSet> loadedSounds;
		private Map<Identifier, Resource> foundSounds;
		void findSounds(ResourceManager resourceManager) { throw new UnsupportedOperationException(); }
		void register(Identifier id, SoundEntry entry) { throw new UnsupportedOperationException(); }
		public void reload(Map<Identifier, WeightedSoundSet> sounds, Map<Identifier, Resource> soundResources, SoundSystem system) { throw new UnsupportedOperationException(); }
	}
	public SoundManager() {}
}
