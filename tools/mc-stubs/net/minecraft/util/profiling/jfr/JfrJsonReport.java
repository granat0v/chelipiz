package net.minecraft.util.profiling.jfr;

import com.google.gson.*;
import org.apache.commons.lang3.tuple.Pair;
import net.minecraft.util.Util;
import net.minecraft.util.math.Quantiles;
import net.minecraft.util.profiling.jfr.sample.*;
import net.minecraft.world.chunk.ChunkStatus;
import java.time.Duration;
import java.util.*;
import java.util.function.BiConsumer;
import java.util.function.BiFunction;
import java.util.function.Function;
import java.util.function.ToDoubleFunction;
import java.util.stream.Collectors;
import java.util.stream.DoubleStream;
import java.util.stream.IntStream;

public class JfrJsonReport {
	private static String BYTES_PER_SECOND;
	private static String COUNT;
	private static String DURATION_NANOS_TOTAL;
	private static String TOTAL_BYTES;
	private static String COUNT_PER_SECOND;
	public Gson gson;
	private static void addPacketData(PacketSample packet, JsonObject json) { throw new UnsupportedOperationException(); }
	private static void addChunkData(ChunkRegionSample chunk, JsonObject json) { throw new UnsupportedOperationException(); }
	public String toString(JfrProfile profile) { throw new UnsupportedOperationException(); }
	private JsonElement collectHeapSection(GcHeapSummarySample.Statistics statistics) { throw new UnsupportedOperationException(); }
	private JsonElement collectStructureGenSection(List<StructureGenerationSample> structureGenerationSamples) { throw new UnsupportedOperationException(); }
	private JsonElement collectChunkGenSection(List<Pair<ChunkStatus, LongRunningSampleStatistics<ChunkGenerationSample>>> statistics) { throw new UnsupportedOperationException(); }
	private JsonElement collectThreadAllocationSection(ThreadAllocationStatisticsSample.AllocationMap statistics) { throw new UnsupportedOperationException(); }
	private JsonElement collectServerTickSection(List<ServerTickTimeSample> samples) { throw new UnsupportedOperationException(); }
	private JsonElement collectClientFpsSection(List<ClientFpsSample> samples) { throw new UnsupportedOperationException(); }
	private JsonElement collectFileIoSection(JfrProfile profile) { throw new UnsupportedOperationException(); }
	private JsonElement collectFileIoSection(FileIoSample.Statistics statistics) { throw new UnsupportedOperationException(); }
	private JsonElement collectNetworkSection(JfrProfile profile) { throw new UnsupportedOperationException(); }
	private <T>JsonElement collectPacketSection(NetworkIoStatistics<T> statistics, BiConsumer<T, JsonObject> callback) { throw new UnsupportedOperationException(); }
	private JsonElement collectCpuPercentSection(List<CpuLoadSample> samples) { throw new UnsupportedOperationException(); }
}
