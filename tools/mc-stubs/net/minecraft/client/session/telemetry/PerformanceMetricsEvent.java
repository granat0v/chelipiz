package net.minecraft.client.session.telemetry;

import it.unimi.dsi.fastutil.longs.LongArrayList;
import it.unimi.dsi.fastutil.longs.LongList;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;

public final class PerformanceMetricsEvent extends SampleEvent {
	private static long MAX_MEMORY_KB;
	private LongList fpsSamples;
	private LongList renderTimeSamples;
	private LongList usedMemorySamples;
	public void tick(TelemetrySender sender) { throw new UnsupportedOperationException(); }
	private void clearSamples() { throw new UnsupportedOperationException(); }
	public void sample() { throw new UnsupportedOperationException(); }
	private void sampleUsedMemory() { throw new UnsupportedOperationException(); }
	public void send(TelemetrySender sender) { throw new UnsupportedOperationException(); }
	private static long toKilos(long bytes) { throw new UnsupportedOperationException(); }
}
