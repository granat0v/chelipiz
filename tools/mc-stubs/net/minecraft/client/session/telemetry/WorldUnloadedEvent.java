package net.minecraft.client.session.telemetry;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import java.time.Duration;
import java.time.Instant;
import java.util.Optional;

public class WorldUnloadedEvent {
	private static int ABSENT_LAST_TICK;
	private Optional<Instant> startTime;
	private long ticksSinceLoad;
	private long lastTick;
	public void start() { throw new UnsupportedOperationException(); }
	public void setTick(long tick) { throw new UnsupportedOperationException(); }
	private int getSecondsSinceLoad(Instant startTime) { throw new UnsupportedOperationException(); }
	public void send(TelemetrySender sender) { throw new UnsupportedOperationException(); }
}
