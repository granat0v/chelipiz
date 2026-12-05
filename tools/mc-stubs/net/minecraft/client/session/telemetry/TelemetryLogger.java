package net.minecraft.client.session.telemetry;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;

public interface TelemetryLogger {
	void log(SentTelemetryEvent event);
}
