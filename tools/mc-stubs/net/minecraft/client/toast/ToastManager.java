package net.minecraft.client.toast;

import com.google.common.collect.Queues;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.GameMenuScreen;
import net.minecraft.client.option.GameOptions;
import net.minecraft.client.option.MusicToastMode;
import net.minecraft.client.sound.PositionedSoundInstance;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvent;
import net.minecraft.util.Util;
import net.minecraft.util.math.MathHelper;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.jspecify.annotations.Nullable;
import java.util.*;

public class ToastManager {
	private static int SPACES;
	private static int NO_SLOT;
	public MinecraftClient client;
	private List<Entry<?>> visibleEntries;
	private BitSet occupiedSpaces;
	private Deque<Toast> toastQueue;
	private Set<SoundEvent> queuedToastSounds;
	private Entry<NowPlayingToast> nowPlayingToast;
	public ToastManager(MinecraftClient client, GameOptions gameOptions) { throw new UnsupportedOperationException(); }
	public void update() { throw new UnsupportedOperationException(); }
	public void draw(DrawContext context) { throw new UnsupportedOperationException(); }
	private int getTopIndex(int requiredSpaces) { throw new UnsupportedOperationException(); }
	private int getEmptySpaceCount() { throw new UnsupportedOperationException(); }
	public <T extends Toast>T getToast(Class<? extends T> toastClass, Object type) { throw new UnsupportedOperationException(); }
	public void clear() { throw new UnsupportedOperationException(); }
	public void add(Toast toast) { throw new UnsupportedOperationException(); }
	public void onMusicTrackStart() { throw new UnsupportedOperationException(); }
	public void onMusicTrackStop() { throw new UnsupportedOperationException(); }
	public MinecraftClient getClient() { throw new UnsupportedOperationException(); }
	public double getNotificationDisplayTimeMultiplier() { throw new UnsupportedOperationException(); }
	private void initMusicToast(MusicToastMode toastMode) { throw new UnsupportedOperationException(); }
	public void onMusicToastModeUpdated(MusicToastMode toastMode) { throw new UnsupportedOperationException(); }
	class Entry<T> {
		private static long SLIDE_DURATION_MS;
		private T instance;
		public int topIndex;
		public int requiredSpaceCount;
		private long startTime;
		private long fullyVisibleTime;
		public Toast.Visibility visibility;
		private long showTime;
		private float visibleWidthPortion;
		protected boolean finishedRendering;
		public Entry(T instance, int topIndex, int requiredSpaceCount) { throw new UnsupportedOperationException(); }
		public T getInstance() { throw new UnsupportedOperationException(); }
		public void init() { throw new UnsupportedOperationException(); }
		public boolean isFinishedRendering() { throw new UnsupportedOperationException(); }
		private void updateVisibleWidthPortion(long time) { throw new UnsupportedOperationException(); }
		public void update() { throw new UnsupportedOperationException(); }
		public void draw(DrawContext context, int scaledWindowWidth) { throw new UnsupportedOperationException(); }
		public Entry() {}
	}
	public ToastManager() {}
}
