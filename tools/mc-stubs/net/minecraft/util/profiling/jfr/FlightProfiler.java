package net.minecraft.util.profiling.jfr;

import com.mojang.logging.LogUtils;
import jdk.jfr.FlightRecorder;
import net.minecraft.network.NetworkPhase;
import net.minecraft.network.packet.PacketType;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.util.function.Finishable;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.world.World;
import net.minecraft.world.gen.structure.Structure;
import net.minecraft.world.storage.ChunkCompressionFormat;
import net.minecraft.world.storage.StorageKey;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import java.net.SocketAddress;
import java.nio.file.Path;

public interface FlightProfiler {
	public static final FlightProfiler INSTANCE = null;
	boolean start(InstanceType instanceType);
	Path stop();
	boolean isProfiling();
	boolean isAvailable();
	void onTick(float tickTime);
	void onClientFps(int fps);
	void onPacketReceived(NetworkPhase state, PacketType<?> type, SocketAddress remoteAddress, int bytes);
	void onPacketSent(NetworkPhase state, PacketType<?> type, SocketAddress remoteAddress, int bytes);
	void onChunkRegionRead(StorageKey key, ChunkPos chunkPos, ChunkCompressionFormat format, int bytes);
	void onChunkRegionWrite(StorageKey key, ChunkPos chunkPos, ChunkCompressionFormat format, int bytes);
	Finishable startWorldLoadProfiling();
	Finishable startChunkGenerationProfiling(ChunkPos chunkPos, RegistryKey<World> world, String targetStatus);
	Finishable startStructureGenerationProfiling(ChunkPos chunkPos, RegistryKey<World> world, RegistryEntry<Structure> structure);
	public static class NoopProfiler implements FlightProfiler {
		private static Logger LOGGER;
		static Finishable NOOP;
		public boolean start(InstanceType instanceType) { throw new UnsupportedOperationException(); }
		public Path stop() { throw new UnsupportedOperationException(); }
		public boolean isProfiling() { throw new UnsupportedOperationException(); }
		public boolean isAvailable() { throw new UnsupportedOperationException(); }
		public void onPacketReceived(NetworkPhase state, PacketType<?> type, SocketAddress remoteAddress, int bytes) { throw new UnsupportedOperationException(); }
		public void onPacketSent(NetworkPhase state, PacketType<?> type, SocketAddress remoteAddress, int bytes) { throw new UnsupportedOperationException(); }
		public void onChunkRegionRead(StorageKey key, ChunkPos chunkPos, ChunkCompressionFormat format, int bytes) { throw new UnsupportedOperationException(); }
		public void onChunkRegionWrite(StorageKey key, ChunkPos chunkPos, ChunkCompressionFormat format, int bytes) { throw new UnsupportedOperationException(); }
		public void onTick(float tickTime) { throw new UnsupportedOperationException(); }
		public void onClientFps(int fps) { throw new UnsupportedOperationException(); }
		public Finishable startWorldLoadProfiling() { throw new UnsupportedOperationException(); }
		public Finishable startChunkGenerationProfiling(ChunkPos chunkPos, RegistryKey<World> world, String targetStatus) { throw new UnsupportedOperationException(); }
		public Finishable startStructureGenerationProfiling(ChunkPos chunkPos, RegistryKey<World> world, RegistryEntry<Structure> structure) { throw new UnsupportedOperationException(); }
	}
}
