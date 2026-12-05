package net.minecraft.resource;

import com.google.gson.JsonElement;
import com.google.gson.JsonParseException;
import com.mojang.logging.LogUtils;
import com.mojang.serialization.Codec;
import com.mojang.serialization.DynamicOps;
import com.mojang.serialization.JsonOps;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.util.Identifier;
import net.minecraft.util.StrictJsonParser;
import net.minecraft.util.profiler.Profiler;
import org.slf4j.Logger;
import java.io.IOException;
import java.io.Reader;
import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;

public abstract class JsonDataLoader<T> extends SinglePreparationResourceReloader<Map<Identifier, T>> {
	private static Logger LOGGER;
	private DynamicOps<JsonElement> ops;
	private Codec<T> codec;
	private ResourceFinder finder;
	public JsonDataLoader(RegistryWrapper.WrapperLookup registries, Codec<T> codec, RegistryKey<? extends Registry<T>> registryRef) { throw new UnsupportedOperationException(); }
	public JsonDataLoader(Codec<T> codec, ResourceFinder finder) { throw new UnsupportedOperationException(); }
	public JsonDataLoader(DynamicOps<JsonElement> ops, Codec<T> codec, ResourceFinder finder) { throw new UnsupportedOperationException(); }
	protected Map<Identifier, T> prepare(ResourceManager resourceManager, Profiler profiler) { throw new UnsupportedOperationException(); }
	public static <T>void load(ResourceManager manager, RegistryKey<? extends Registry<T>> registryRef, DynamicOps<JsonElement> ops, Codec<T> codec, Map<Identifier, T> results) { throw new UnsupportedOperationException(); }
	public static <T>void load(ResourceManager manager, ResourceFinder finder, DynamicOps<JsonElement> ops, Codec<T> codec, Map<Identifier, T> results) { throw new UnsupportedOperationException(); }
	public JsonDataLoader() {}
}
