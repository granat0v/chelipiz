package net.minecraft.client.session.telemetry;

import com.mojang.authlib.minecraft.TelemetryEvent;
import com.mojang.authlib.minecraft.TelemetrySession;
import com.mojang.serialization.Codec;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;

public record SentTelemetryEvent(TelemetryEventType type, PropertyMap properties) {
	public static Codec<SentTelemetryEvent> CODEC;
	public TelemetryEvent createEvent(TelemetrySession session) { throw new UnsupportedOperationException(); }
}
