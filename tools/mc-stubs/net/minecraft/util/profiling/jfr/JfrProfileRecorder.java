package net.minecraft.util.profiling.jfr;

import com.mojang.datafixers.util.Pair;
import jdk.jfr.consumer.RecordedEvent;
import jdk.jfr.consumer.RecordingFile;
import net.minecraft.util.profiling.jfr.sample.*;
import org.jspecify.annotations.Nullable;
import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.Path;
import java.time.Duration;
import java.time.Instant;
import java.util.*;
import java.util.stream.Stream;
import java.util.stream.StreamSupport;

public class JfrProfileRecorder {
	private Instant startTime;
	private Instant endTime;
	private List<ChunkGenerationSample> chunkGenerationSamples;
	private List<StructureGenerationSample> structureGenerationSamples;
	private List<CpuLoadSample> cpuLoadSamples;
	private Map<PacketSample, JfrProfileRecorder.Counter> receivedPacketsToCounter;
	private Map<PacketSample, JfrProfileRecorder.Counter> sentPacketsToCounter;
	private Map<ChunkRegionSample, JfrProfileRecorder.Counter> chunkRegionReadCounter;
	private Map<ChunkRegionSample, JfrProfileRecorder.Counter> chunkRegionWriteCounter;
	private List<FileIoSample> fileWriteSamples;
	private List<FileIoSample> fileReadSamples;
	private int gcCount;
	private Duration gcDuration;
	private List<GcHeapSummarySample> gcHeapSummarySamples;
	private List<ThreadAllocationStatisticsSample> threadAllocationStatisticsSamples;
	private List<ClientFpsSample> clientFpsSamples;
	private List<ServerTickTimeSample> serverTickTimeSamples;
	private Duration worldGenDuration;
	public JfrProfileRecorder(Stream<RecordedEvent> events) { throw new UnsupportedOperationException(); }
	public static JfrProfile readProfile(Path path) { throw new UnsupportedOperationException(); }
	private JfrProfile createProfile() { throw new UnsupportedOperationException(); }
	private void handleEvents(Stream<RecordedEvent> events) { throw new UnsupportedOperationException(); }
	private void addPacket(RecordedEvent event, int bytes, Map<PacketSample, JfrProfileRecorder.Counter> packetsToCounter) { throw new UnsupportedOperationException(); }
	private void addChunkRegionEvent(RecordedEvent event, int bytes, Map<ChunkRegionSample, JfrProfileRecorder.Counter> chunksToCounter) { throw new UnsupportedOperationException(); }
	private void addFileIoSample(RecordedEvent event, List<FileIoSample> samples, String bytesKey) { throw new UnsupportedOperationException(); }
	private static <T>NetworkIoStatistics<T> createNetworkIoStatistics(Duration duration, Map<T, JfrProfileRecorder.Counter> packetsToCounter) { throw new UnsupportedOperationException(); }
	public static final class Counter {
		private long totalCount;
		private long totalBytes;
		public void add(int bytes) { throw new UnsupportedOperationException(); }
		public NetworkIoStatistics.PacketStatistics toStatistics() { throw new UnsupportedOperationException(); }
	}
	public JfrProfileRecorder() {}
}
