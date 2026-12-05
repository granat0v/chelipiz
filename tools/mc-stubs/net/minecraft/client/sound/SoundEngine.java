package net.minecraft.client.sound;

import com.google.common.collect.Sets;
import com.mojang.logging.LogUtils;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.SharedConstants;
import net.minecraft.util.math.MathHelper;
import org.jspecify.annotations.Nullable;
import org.lwjgl.openal.*;
import org.lwjgl.system.MemoryStack;
import org.slf4j.Logger;
import java.nio.IntBuffer;
import java.util.*;

public class SoundEngine {
	static Logger LOGGER;
	private static int INITIAL_CHANNEL_INDEX;
	private static int FADE_TICKS;
	private static int ALC_HRTF_SOFT;
	private static int ALC_NUM_HRTF_SPECIFIERS_SOFT;
	private static int ALC_HRTF_SPECIFIER_SOFT;
	private static int ALC_OUTPUT_LIMITER_SOFT;
	private static int ALC_CONNECTED;
	private static int AL_SOURCE_DISTANCE_MODEL;
	private long devicePointer;
	private long contextPointer;
	private boolean disconnectExtensionPresent;
	private String deviceSpecifier;
	private static SoundEngine.SourceSet EMPTY_SOURCE_SET;
	private SoundEngine.SourceSet streamingSources;
	private SoundEngine.SourceSet staticSources;
	private SoundListener listener;
	public SoundEngine() { throw new UnsupportedOperationException(); }
	public void init(String deviceSpecifier, boolean directionalAudio) { throw new UnsupportedOperationException(); }
	private IntBuffer createAttributes(MemoryStack stack, boolean directionalAudio) { throw new UnsupportedOperationException(); }
	private int getMonoSourceCount() { throw new UnsupportedOperationException(); }
	public static String findAvailableDeviceSpecifier() { throw new UnsupportedOperationException(); }
	public String getCurrentDeviceName() { throw new UnsupportedOperationException(); }
	public synchronized boolean updateDeviceSpecifier() { throw new UnsupportedOperationException(); }
	private static long openDeviceOrFallback(String deviceSpecifier) { throw new UnsupportedOperationException(); }
	private static OptionalLong openDevice(String deviceSpecifier) { throw new UnsupportedOperationException(); }
	public void close() { throw new UnsupportedOperationException(); }
	public SoundListener getListener() { throw new UnsupportedOperationException(); }
	public Source createSource(SoundEngine.RunMode mode) { throw new UnsupportedOperationException(); }
	public void release(Source source) { throw new UnsupportedOperationException(); }
	public String getDebugString() { throw new UnsupportedOperationException(); }
	public List<String> getSoundDevices() { throw new UnsupportedOperationException(); }
	public boolean isDeviceUnavailable() { throw new UnsupportedOperationException(); }
	public enum RunMode {
		STATIC, STREAMING;
	}
	interface SourceSet {
		Source createSource();
		boolean release(Source source);
		void close();
		int getMaxSourceCount();
		int getSourceCount();
	}
	static class SourceSetImpl implements SoundEngine.SourceSet {
		private int maxSourceCount;
		private Set<Source> sources;
		public SourceSetImpl(int maxSourceCount) { throw new UnsupportedOperationException(); }
		public Source createSource() { throw new UnsupportedOperationException(); }
		public boolean release(Source source) { throw new UnsupportedOperationException(); }
		public void close() { throw new UnsupportedOperationException(); }
		public int getMaxSourceCount() { throw new UnsupportedOperationException(); }
		public int getSourceCount() { throw new UnsupportedOperationException(); }
		public SourceSetImpl() {}
	}
}
