package net.minecraft.client.session.telemetry;

import com.mojang.authlib.minecraft.TelemetryEvent;
import com.mojang.authlib.minecraft.TelemetrySession;
import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.MapCodec;
import it.unimi.dsi.fastutil.objects.Object2ObjectLinkedOpenHashMap;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.text.MutableText;
import net.minecraft.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Stream;

public class TelemetryEventType {
	static Map<String, TelemetryEventType> TYPES;
	public static Codec<TelemetryEventType> CODEC;
	private static List<TelemetryEventProperty<?>> BASIC_PROPERTIES;
	private static List<TelemetryEventProperty<?>> REQUIRED_PROPERTIES;
	public static TelemetryEventType WORLD_LOADED;
	public static TelemetryEventType PERFORMANCE_METRICS;
	public static TelemetryEventType WORLD_LOAD_TIMES;
	public static TelemetryEventType WORLD_UNLOADED;
	public static TelemetryEventType ADVANCEMENT_MADE;
	public static TelemetryEventType GAME_LOAD_TIMES;
	private String id;
	private String exportKey;
	private List<TelemetryEventProperty<?>> properties;
	private boolean optional;
	private MapCodec<SentTelemetryEvent> codec;
	public TelemetryEventType(String id, String exportKey, List<TelemetryEventProperty<?>> properties, boolean optional) { throw new UnsupportedOperationException(); }
	public static TelemetryEventType.Builder builder(String id, String sentEventId) { throw new UnsupportedOperationException(); }
	public String getId() { throw new UnsupportedOperationException(); }
	public List<TelemetryEventProperty<?>> getProperties() { throw new UnsupportedOperationException(); }
	public MapCodec<SentTelemetryEvent> getCodec() { throw new UnsupportedOperationException(); }
	public boolean isOptional() { throw new UnsupportedOperationException(); }
	public TelemetryEvent createEvent(TelemetrySession session, PropertyMap properties) { throw new UnsupportedOperationException(); }
	public <T>boolean hasProperty(TelemetryEventProperty<T> property) { throw new UnsupportedOperationException(); }
	public String toString() { throw new UnsupportedOperationException(); }
	public MutableText getTitle() { throw new UnsupportedOperationException(); }
	public MutableText getDescription() { throw new UnsupportedOperationException(); }
	private MutableText getText(String key) { throw new UnsupportedOperationException(); }
	public static List<TelemetryEventType> getTypes() { throw new UnsupportedOperationException(); }
	public static class Builder {
		private String id;
		private String exportKey;
		private List<TelemetryEventProperty<?>> properties;
		private boolean optional;
		public Builder(String id, String exportKey) { throw new UnsupportedOperationException(); }
		public TelemetryEventType.Builder properties(List<TelemetryEventProperty<?>> properties) { throw new UnsupportedOperationException(); }
		public <T>TelemetryEventType.Builder properties(TelemetryEventProperty<T> property) { throw new UnsupportedOperationException(); }
		public TelemetryEventType.Builder optional() { throw new UnsupportedOperationException(); }
		public TelemetryEventType build() { throw new UnsupportedOperationException(); }
		public Builder() {}
	}
	public TelemetryEventType() {}
}
