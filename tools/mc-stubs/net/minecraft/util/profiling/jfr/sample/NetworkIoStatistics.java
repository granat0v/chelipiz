package net.minecraft.util.profiling.jfr.sample;

import org.apache.commons.lang3.tuple.Pair;
import java.time.Duration;
import java.util.Comparator;
import java.util.List;

public final class NetworkIoStatistics<T> {
	private NetworkIoStatistics.PacketStatistics combinedStatistics;
	private List<Pair<T, NetworkIoStatistics.PacketStatistics>> topContributors;
	private Duration duration;
	public NetworkIoStatistics(Duration duration, List<Pair<T, NetworkIoStatistics.PacketStatistics>> packetsToStatistics) { throw new UnsupportedOperationException(); }
	public double getCountPerSecond() { throw new UnsupportedOperationException(); }
	public double getBytesPerSecond() { throw new UnsupportedOperationException(); }
	public long getTotalCount() { throw new UnsupportedOperationException(); }
	public long getTotalSize() { throw new UnsupportedOperationException(); }
	public List<Pair<T, NetworkIoStatistics.PacketStatistics>> getTopContributors() { throw new UnsupportedOperationException(); }
	public record PacketStatistics(long totalCount, long totalSize) {
		static Comparator<NetworkIoStatistics.PacketStatistics> COMPARATOR;
		NetworkIoStatistics.PacketStatistics add(NetworkIoStatistics.PacketStatistics statistics) { throw new UnsupportedOperationException(); }
		public float getAverageSize() { throw new UnsupportedOperationException(); }
	}
	public NetworkIoStatistics() {}
}
