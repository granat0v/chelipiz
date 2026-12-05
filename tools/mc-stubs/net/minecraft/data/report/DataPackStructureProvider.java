package net.minecraft.data.report;

import com.google.gson.JsonElement;
import com.mojang.serialization.Codec;
import com.mojang.serialization.JsonOps;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.data.DataOutput;
import net.minecraft.data.DataProvider;
import net.minecraft.data.DataWriter;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.RegistryLoader;
import net.minecraft.util.Identifier;
import net.minecraft.util.StringIdentifiable;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.CompletableFuture;

public class DataPackStructureProvider implements DataProvider {
	private static Entry RELOADABLE_REGISTRY;
	private static Entry RELOADABLE_REGISTRY_WITH_TAGS;
	private static Entry DYNAMIC_REGISTRY;
	private static Entry STATIC_REGISTRY;
	private static Map<RegistryKey<? extends Registry<?>>, Entry> RELOADABLE_REGISTRIES;
	private static Map<String, FakeRegistry> FAKE_REGISTRIES;
	static Codec<RegistryKey<? extends Registry<?>>> REGISTRY_KEY_CODEC;
	private DataOutput output;
	public DataPackStructureProvider(DataOutput output) { throw new UnsupportedOperationException(); }
	public CompletableFuture<?> run(DataWriter writer) { throw new UnsupportedOperationException(); }
	public String getName() { throw new UnsupportedOperationException(); }
	private void addEntry(Map<RegistryKey<? extends Registry<?>>, Entry> map, RegistryKey<? extends Registry<?>> key, Entry entry) { throw new UnsupportedOperationException(); }
	private Map<RegistryKey<? extends Registry<?>>, Entry> buildEntries() { throw new UnsupportedOperationException(); }
	record Entry(boolean elements, boolean tags, boolean stable) {
		public static MapCodec<Entry> MAP_CODEC;
		public static Codec<Entry> CODEC;
	}
	record FakeRegistry(Format format, Entry entry) {
		public static Codec<FakeRegistry> CODEC;
	}
	enum Format implements StringIdentifiable {
		STRUCTURE, MCFUNCTION;
		Format() {}
		public static Codec<Format> CODEC;
		private String id;
		Format(String id) { throw new UnsupportedOperationException(); }
		public String asString() { throw new UnsupportedOperationException(); }
	}
	record Registries(Map<RegistryKey<? extends Registry<?>>, Entry> registries, Map<String, FakeRegistry> others) {
		public static Codec<Registries> CODEC;
	}
	public DataPackStructureProvider() {}
}
