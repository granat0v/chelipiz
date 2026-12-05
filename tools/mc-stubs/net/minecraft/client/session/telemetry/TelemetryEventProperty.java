package net.minecraft.client.session.telemetry;

import com.mojang.authlib.minecraft.TelemetryPropertyContainer;
import com.mojang.serialization.Codec;
import it.unimi.dsi.fastutil.longs.LongArrayList;
import it.unimi.dsi.fastutil.longs.LongList;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.text.MutableText;
import net.minecraft.text.Text;
import net.minecraft.util.StringIdentifiable;
import net.minecraft.util.Uuids;
import net.minecraft.util.dynamic.Codecs;
import java.time.Instant;
import java.time.ZoneId;
import java.time.ZoneOffset;
import java.time.format.DateTimeFormatter;
import java.util.UUID;
import java.util.function.Function;
import java.util.stream.Collectors;

public record TelemetryEventProperty<T>(String id, String exportKey, Codec<T> codec, TelemetryEventProperty.PropertyExporter<T> exporter) {
	private static DateTimeFormatter DATE_TIME_FORMATTER;
	public static TelemetryEventProperty<String> USER_ID;
	public static TelemetryEventProperty<String> CLIENT_ID;
	public static TelemetryEventProperty<UUID> MINECRAFT_SESSION_ID;
	public static TelemetryEventProperty<String> GAME_VERSION;
	public static TelemetryEventProperty<String> OPERATING_SYSTEM;
	public static TelemetryEventProperty<String> PLATFORM;
	public static TelemetryEventProperty<Boolean> CLIENT_MODDED;
	public static TelemetryEventProperty<String> LAUNCHER_NAME;
	public static TelemetryEventProperty<UUID> WORLD_SESSION_ID;
	public static TelemetryEventProperty<Boolean> SERVER_MODDED;
	public static TelemetryEventProperty<TelemetryEventProperty.ServerType> SERVER_TYPE;
	public static TelemetryEventProperty<Boolean> OPT_IN;
	public static TelemetryEventProperty<Instant> EVENT_TIMESTAMP_UTC;
	public static TelemetryEventProperty<TelemetryEventProperty.GameMode> GAME_MODE;
	public static TelemetryEventProperty<String> REALMS_MAP_CONTENT;
	public static TelemetryEventProperty<Integer> SECONDS_SINCE_LOAD;
	public static TelemetryEventProperty<Integer> TICKS_SINCE_LOAD;
	public static TelemetryEventProperty<LongList> FRAME_RATE_SAMPLES;
	public static TelemetryEventProperty<LongList> RENDER_TIME_SAMPLES;
	public static TelemetryEventProperty<LongList> USED_MEMORY_SAMPLES;
	public static TelemetryEventProperty<Integer> NUMBER_OF_SAMPLES;
	public static TelemetryEventProperty<Integer> RENDER_DISTANCE;
	public static TelemetryEventProperty<Integer> DEDICATED_MEMORY_KB;
	public static TelemetryEventProperty<Integer> WORLD_LOAD_TIME_MS;
	public static TelemetryEventProperty<Boolean> NEW_WORLD;
	public static TelemetryEventProperty<GameLoadTimeEvent.Measurement> LOAD_TIME_TOTAL_TIME_MS;
	public static TelemetryEventProperty<GameLoadTimeEvent.Measurement> LOAD_TIME_PRE_WINDOW_MS;
	public static TelemetryEventProperty<GameLoadTimeEvent.Measurement> LOAD_TIME_BOOTSTRAP_MS;
	public static TelemetryEventProperty<GameLoadTimeEvent.Measurement> LOAD_TIME_LOADING_OVERLAY_MS;
	public static TelemetryEventProperty<String> ADVANCEMENT_ID;
	public static TelemetryEventProperty<Long> ADVANCEMENT_GAME_TIME;
	public static <T>TelemetryEventProperty<T> of(String id, String exportKey, Codec<T> codec, TelemetryEventProperty.PropertyExporter<T> exporter) { throw new UnsupportedOperationException(); }
	public static TelemetryEventProperty<Boolean> ofBoolean(String id, String exportKey) { throw new UnsupportedOperationException(); }
	public static TelemetryEventProperty<String> ofString(String id, String exportKey) { throw new UnsupportedOperationException(); }
	public static TelemetryEventProperty<Integer> ofInteger(String id, String exportKey) { throw new UnsupportedOperationException(); }
	public static TelemetryEventProperty<Long> ofLong(String id, String exportKey) { throw new UnsupportedOperationException(); }
	public static TelemetryEventProperty<UUID> ofUuid(String id, String exportKey) { throw new UnsupportedOperationException(); }
	public static TelemetryEventProperty<GameLoadTimeEvent.Measurement> ofTimeMeasurement(String id, String exportKey) { throw new UnsupportedOperationException(); }
	public static TelemetryEventProperty<LongList> ofLongList(String id, String exportKey) { throw new UnsupportedOperationException(); }
	public void addTo(PropertyMap map, TelemetryPropertyContainer container) { throw new UnsupportedOperationException(); }
	public MutableText getTitle() { throw new UnsupportedOperationException(); }
	public String toString() { throw new UnsupportedOperationException(); }
	public enum GameMode implements StringIdentifiable {
		SURVIVAL, CREATIVE, ADVENTURE, SPECTATOR, HARDCORE;
		GameMode() {}
		public static Codec<TelemetryEventProperty.GameMode> CODEC;
		private String id;
		private int rawId;
		GameMode(String id, int rawId) { throw new UnsupportedOperationException(); }
		public int getRawId() { throw new UnsupportedOperationException(); }
		public String asString() { throw new UnsupportedOperationException(); }
	}
	public interface PropertyExporter<T> {
		void apply(TelemetryPropertyContainer container, String key, T value);
	}
	public enum ServerType implements StringIdentifiable {
		REALM, LOCAL, OTHER;
		ServerType() {}
		public static Codec<TelemetryEventProperty.ServerType> CODEC;
		private String id;
		ServerType(String id) { throw new UnsupportedOperationException(); }
		public String asString() { throw new UnsupportedOperationException(); }
	}
}
