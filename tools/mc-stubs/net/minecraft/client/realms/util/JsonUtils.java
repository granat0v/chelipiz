package net.minecraft.client.realms.util;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.mojang.util.UndashedUuid;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import org.jetbrains.annotations.Contract;
import org.jspecify.annotations.Nullable;
import java.time.Instant;
import java.util.UUID;
import java.util.function.Function;

public class JsonUtils {
	public static <T>T get(String key, JsonObject node, Function<JsonObject, T> deserializer) { throw new UnsupportedOperationException(); }
	public static <T>T getNullable(String key, JsonObject node, Function<JsonObject, T> deserializer) { throw new UnsupportedOperationException(); }
	public static String getString(String key, JsonObject node) { throw new UnsupportedOperationException(); }
	public static String getNullableStringOr(String key, JsonObject node, String defaultValue) { throw new UnsupportedOperationException(); }
	public static UUID getUuidOr(String key, JsonObject node, UUID defaultValue) { throw new UnsupportedOperationException(); }
	public static int getIntOr(String key, JsonObject node, int defaultValue) { throw new UnsupportedOperationException(); }
	public static long getLongOr(String key, JsonObject node, long defaultValue) { throw new UnsupportedOperationException(); }
	public static boolean getBooleanOr(String key, JsonObject node, boolean defaultValue) { throw new UnsupportedOperationException(); }
	public static Instant getInstantOr(String key, JsonObject node) { throw new UnsupportedOperationException(); }
}
