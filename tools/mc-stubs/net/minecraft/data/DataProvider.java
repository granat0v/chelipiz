package net.minecraft.data;

import com.google.common.hash.Hashing;
import com.google.common.hash.HashingOutputStream;
import com.google.gson.JsonElement;
import com.google.gson.stream.JsonWriter;
import com.mojang.logging.LogUtils;
import com.mojang.serialization.Codec;
import com.mojang.serialization.DynamicOps;
import com.mojang.serialization.JsonOps;
import it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap;
import net.minecraft.registry.RegistryOps;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.util.Identifier;
import net.minecraft.util.JsonHelper;
import net.minecraft.util.Util;
import org.slf4j.Logger;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import java.util.Comparator;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.function.Function;
import java.util.function.ToIntFunction;

public interface DataProvider {
	public static final ToIntFunction<String> JSON_KEY_SORT_ORDER = null;
	public static final Comparator<String> JSON_KEY_SORTING_COMPARATOR = null;
	public static final Logger LOGGER = null;
	CompletableFuture<?> run(DataWriter writer);
	String getName();
	static <T>CompletableFuture<?> writeAllToPath(DataWriter writer, Codec<T> codec, DataOutput.PathResolver pathResolver, Map<Identifier, T> idsToValues) { throw new UnsupportedOperationException(); }
	static <T, E>CompletableFuture<?> writeAllToPath(DataWriter writer, Codec<E> codec, Function<T, Path> pathResolver, Map<T, E> idsToValues) { throw new UnsupportedOperationException(); }
	static <T, E>CompletableFuture<?> writeAllToPath(DataWriter writer, Function<E, JsonElement> serializer, Function<T, Path> pathResolver, Map<T, E> idsToValues) { throw new UnsupportedOperationException(); }
	static <T>CompletableFuture<?> writeCodecToPath(DataWriter writer, RegistryWrapper.WrapperLookup registries, Codec<T> codec, T value, Path path) { throw new UnsupportedOperationException(); }
	static <T>CompletableFuture<?> writeCodecToPath(DataWriter writer, Codec<T> codec, T value, Path path) { throw new UnsupportedOperationException(); }
	private static <T>CompletableFuture<?> writeCodecToPath(DataWriter writer, DynamicOps<JsonElement> ops, Codec<T> codec, T value, Path path) { throw new UnsupportedOperationException(); }
	static CompletableFuture<?> writeToPath(DataWriter writer, JsonElement json, Path path) { throw new UnsupportedOperationException(); }
	interface Factory<T> {
		T create(DataOutput output);
	}
}
