package net.minecraft.client.sound;

import com.google.common.collect.*;
import com.mojang.logging.LogUtils;
import it.unimi.dsi.fastutil.objects.Object2FloatMap;
import it.unimi.dsi.fastutil.objects.Object2FloatOpenHashMap;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.SharedConstants;
import net.minecraft.client.option.GameOptions;
import net.minecraft.client.render.Camera;
import net.minecraft.registry.Registries;
import net.minecraft.resource.ResourceFactory;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.Identifier;
import net.minecraft.util.Util;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.Marker;
import org.slf4j.MarkerFactory;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.atomic.AtomicReference;

public class SoundSystem {
	private static Marker MARKER;
	private static Logger LOGGER;
	private static float MIN_PITCH;
	private static float MAX_PITCH;
	private static float MIN_VOLUME;
	private static float MAX_VOLUME;
	private static int FADE_TICKS;
	private static long MIN_TIME_INTERVAL_TO_RELOAD_SOUNDS;
	public static String FOR_THE_DEBUG;
	public static String OPENAL_SOFT_ON;
	public static int OPENAL_SOFT_ON_LENGTH;
	private static Set<Identifier> UNKNOWN_SOUNDS;
	private SoundManager soundManager;
	private GameOptions options;
	private boolean started;
	private SoundEngine soundEngine;
	private SoundListener listener;
	private SoundLoader soundLoader;
	private SoundExecutor taskQueue;
	private Channel channel;
	private int ticks;
	private long lastSoundDeviceCheckTime;
	private AtomicReference<SoundSystem.DeviceChangeStatus> deviceChangeStatus;
	private Map<SoundInstance, Channel.SourceManager> sources;
	private Multimap<SoundCategory, SoundInstance> sounds;
	private Object2FloatMap<SoundCategory> volumes;
	private List<TickableSoundInstance> tickingSounds;
	private Map<SoundInstance, Integer> soundStartTicks;
	private Map<SoundInstance, Integer> soundEndTicks;
	private List<SoundInstanceListener> listeners;
	private List<TickableSoundInstance> soundsToPlayNextTick;
	private List<Sound> preloadedSounds;
	public SoundSystem(SoundManager soundManager, GameOptions options, ResourceFactory resourceFactory) { throw new UnsupportedOperationException(); }
	public void reloadSounds() { throw new UnsupportedOperationException(); }
	private synchronized void start() { throw new UnsupportedOperationException(); }
	public void refreshSoundVolumes(SoundCategory category) { throw new UnsupportedOperationException(); }
	public void stop() { throw new UnsupportedOperationException(); }
	public void stopAbruptly() { throw new UnsupportedOperationException(); }
	public void stop(SoundInstance sound) { throw new UnsupportedOperationException(); }
	public void setVolume(SoundCategory category, float volume) { throw new UnsupportedOperationException(); }
	public void stopAll() { throw new UnsupportedOperationException(); }
	public void registerListener(SoundInstanceListener listener) { throw new UnsupportedOperationException(); }
	public void unregisterListener(SoundInstanceListener listener) { throw new UnsupportedOperationException(); }
	private boolean shouldReloadSounds() { throw new UnsupportedOperationException(); }
	public void tick(boolean paused) { throw new UnsupportedOperationException(); }
	private void tick() { throw new UnsupportedOperationException(); }
	private void tickPaused() { throw new UnsupportedOperationException(); }
	private static boolean hasRepeatDelay(SoundInstance sound) { throw new UnsupportedOperationException(); }
	private static boolean shouldDelayRepeat(SoundInstance sound) { throw new UnsupportedOperationException(); }
	private static boolean shouldRepeatInstantly(SoundInstance sound) { throw new UnsupportedOperationException(); }
	public boolean isPlaying(SoundInstance sound) { throw new UnsupportedOperationException(); }
	public SoundSystem.PlayResult play(SoundInstance sound) { throw new UnsupportedOperationException(); }
	public void playNextTick(TickableSoundInstance sound) { throw new UnsupportedOperationException(); }
	public void addPreloadedSound(Sound sound) { throw new UnsupportedOperationException(); }
	private float getAdjustedPitch(SoundInstance sound) { throw new UnsupportedOperationException(); }
	private float getAdjustedVolume(SoundInstance sound) { throw new UnsupportedOperationException(); }
	private float getAdjustedVolume(float volume, SoundCategory category) { throw new UnsupportedOperationException(); }
	public void pauseAllExcept(SoundCategory... categories) { throw new UnsupportedOperationException(); }
	public void resumeAll() { throw new UnsupportedOperationException(); }
	public void play(SoundInstance sound, int delay) { throw new UnsupportedOperationException(); }
	public void updateListenerPosition(Camera camera) { throw new UnsupportedOperationException(); }
	public void stopSounds(Identifier id, SoundCategory category) { throw new UnsupportedOperationException(); }
	public String getDebugString() { throw new UnsupportedOperationException(); }
	public List<String> getSoundDevices() { throw new UnsupportedOperationException(); }
	public SoundListenerTransform getListenerTransform() { throw new UnsupportedOperationException(); }
	enum DeviceChangeStatus {
		ONGOING, CHANGE_DETECTED, NO_CHANGE;
	}
	public enum PlayResult {
		STARTED, STARTED_SILENTLY, NOT_STARTED;
	}
	public SoundSystem() {}
}
