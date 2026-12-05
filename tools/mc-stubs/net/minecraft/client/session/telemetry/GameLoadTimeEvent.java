package net.minecraft.client.session.telemetry;

import com.google.common.base.Stopwatch;
import com.google.common.base.Ticker;
import com.mojang.logging.LogUtils;
import com.mojang.serialization.Codec;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import org.slf4j.Logger;
import java.util.HashMap;
import java.util.Map;
import java.util.OptionalLong;
import java.util.concurrent.TimeUnit;
import java.util.function.Function;

public class GameLoadTimeEvent {
	public static GameLoadTimeEvent INSTANCE;
	private static Logger LOGGER;
	private Ticker ticker;
	private Map<TelemetryEventProperty<GameLoadTimeEvent.Measurement>, Stopwatch> stopwatches;
	private OptionalLong bootstrapTime;
	public GameLoadTimeEvent(Ticker ticker) { throw new UnsupportedOperationException(); }
	public synchronized void startTimer(TelemetryEventProperty<GameLoadTimeEvent.Measurement> property) { throw new UnsupportedOperationException(); }
	public synchronized void addTimer(TelemetryEventProperty<GameLoadTimeEvent.Measurement> property, Stopwatch stopwatch) { throw new UnsupportedOperationException(); }
	private synchronized void addTimer(TelemetryEventProperty<GameLoadTimeEvent.Measurement> property, Function<TelemetryEventProperty<GameLoadTimeEvent.Measurement>, Stopwatch> stopwatchProvider) { throw new UnsupportedOperationException(); }
	public synchronized void stopTimer(TelemetryEventProperty<GameLoadTimeEvent.Measurement> property) { throw new UnsupportedOperationException(); }
	public void send(TelemetrySender sender) { throw new UnsupportedOperationException(); }
	public synchronized void setBootstrapTime(long bootstrapTime) { throw new UnsupportedOperationException(); }
	public record Measurement(int millis) {
		public static Codec<GameLoadTimeEvent.Measurement> CODEC;
	}
	public GameLoadTimeEvent() {}
}
