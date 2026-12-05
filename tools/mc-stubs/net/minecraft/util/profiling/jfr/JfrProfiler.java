package net.minecraft.util.profiling.jfr;

import com.mojang.logging.LogUtils;
import jdk.jfr.*;
import net.minecraft.SharedConstants;
import net.minecraft.network.NetworkPhase;
import net.minecraft.network.packet.PacketType;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.util.Util;
import net.minecraft.util.function.Finishable;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.path.PathUtil;
import net.minecraft.util.profiling.jfr.event.*;
import net.minecraft.world.World;
import net.minecraft.world.gen.structure.Structure;
import net.minecraft.world.storage.ChunkCompressionFormat;
import net.minecraft.world.storage.StorageKey;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.Reader;
import java.net.SocketAddress;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.text.ParseException;
import java.time.Instant;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeFormatterBuilder;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class JfrProfiler implements FlightProfiler {
	private static Logger LOGGER;
	public static String MINECRAFT;
	public static String WORLD_GENERATION;
	public static String TICKING;
	public static String NETWORK;
	public static String STORAGE;
	private static List<Class<? extends Event>> EVENTS;
	private static String CONFIG_PATH;
	private static DateTimeFormatter DATE_TIME_FORMAT;
	private static JfrProfiler INSTANCE;
	public Recording currentRecording;
	private int fps;
	private float tickTime;
	private Map<String, NetworkSummaryEvent.Recorder> summaryRecorderByAddress;
	private Runnable fpsEventRecorder;
	private Runnable tickTimeEventRecorder;
	private Runnable networkSummaryEventRecorder;
	public JfrProfiler() { throw new UnsupportedOperationException(); }
	void addPeriodicEvents() { throw new UnsupportedOperationException(); }
	private static void addPeriodicEvent(Class<? extends Event> clazz, Runnable recorder) { throw new UnsupportedOperationException(); }
	public static JfrProfiler getInstance() { throw new UnsupportedOperationException(); }
	public boolean start(InstanceType instanceType) { throw new UnsupportedOperationException(); }
	public Path stop() { throw new UnsupportedOperationException(); }
	public boolean isProfiling() { throw new UnsupportedOperationException(); }
	public boolean isAvailable() { throw new UnsupportedOperationException(); }
	private boolean start(Reader reader, InstanceType instanceType) { throw new UnsupportedOperationException(); }
	private void addListener() { throw new UnsupportedOperationException(); }
	public void onClientFps(int fps) { throw new UnsupportedOperationException(); }
	public void onTick(float tickTime) { throw new UnsupportedOperationException(); }
	public void onPacketReceived(NetworkPhase state, PacketType<?> type, SocketAddress remoteAddress, int bytes) { throw new UnsupportedOperationException(); }
	public void onPacketSent(NetworkPhase state, PacketType<?> type, SocketAddress remoteAddress, int bytes) { throw new UnsupportedOperationException(); }
	private NetworkSummaryEvent.Recorder getOrCreateSummaryRecorder(SocketAddress address) { throw new UnsupportedOperationException(); }
	public void onChunkRegionRead(StorageKey key, ChunkPos chunkPos, ChunkCompressionFormat format, int bytes) { throw new UnsupportedOperationException(); }
	public void onChunkRegionWrite(StorageKey key, ChunkPos chunkPos, ChunkCompressionFormat format, int bytes) { throw new UnsupportedOperationException(); }
	public Finishable startWorldLoadProfiling() { throw new UnsupportedOperationException(); }
	public Finishable startChunkGenerationProfiling(ChunkPos chunkPos, RegistryKey<World> world, String targetStatus) { throw new UnsupportedOperationException(); }
	public Finishable startStructureGenerationProfiling(ChunkPos chunkPos, RegistryKey<World> world, RegistryEntry<Structure> structure) { throw new UnsupportedOperationException(); }
}
