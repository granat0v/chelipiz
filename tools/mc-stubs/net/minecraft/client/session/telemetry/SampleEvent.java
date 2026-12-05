package net.minecraft.client.session.telemetry;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import org.jspecify.annotations.Nullable;
import java.time.Duration;
import java.time.Instant;

public abstract class SampleEvent {
	private static int INTERVAL_IN_MILLIS;
	private static int BATCH_SIZE;
	private int sampleCount;
	private boolean enabled;
	private Instant lastSampleTime;
	public void start() { throw new UnsupportedOperationException(); }
	public void tick(TelemetrySender sender) { throw new UnsupportedOperationException(); }
	public boolean shouldSample() { throw new UnsupportedOperationException(); }
	public boolean shouldSend() { throw new UnsupportedOperationException(); }
	public void disableSampling() { throw new UnsupportedOperationException(); }
	protected int getSampleCount() { throw new UnsupportedOperationException(); }
	public abstract void sample();
	public abstract void send(TelemetrySender sender);
}
