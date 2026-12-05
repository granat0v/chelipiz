package net.minecraft.client.session.telemetry;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import org.jspecify.annotations.Nullable;
import java.time.Duration;

public class WorldLoadTimesEvent {
	private boolean newWorld;
	private Duration worldLoadTime;
	public WorldLoadTimesEvent(boolean newWorld, Duration worldLoadTime) { throw new UnsupportedOperationException(); }
	public void send(TelemetrySender sender) { throw new UnsupportedOperationException(); }
	public WorldLoadTimesEvent() {}
}
