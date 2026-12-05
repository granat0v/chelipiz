package net.minecraft.client.session.telemetry;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import java.util.function.Consumer;

public interface TelemetrySender {
	public static final TelemetrySender NOOP = null;
	default TelemetrySender decorate(Consumer<PropertyMap.Builder> decorationAdder) { throw new UnsupportedOperationException(); }
	void send(TelemetryEventType eventType, Consumer<PropertyMap.Builder> propertyAdder);
}
