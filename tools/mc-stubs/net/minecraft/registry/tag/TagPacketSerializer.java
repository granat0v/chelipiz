package net.minecraft.registry.tag;

import org.apache.commons.lang3.tuple.Pair;
import it.unimi.dsi.fastutil.ints.IntArrayList;
import it.unimi.dsi.fastutil.ints.IntList;
import net.minecraft.network.PacketByteBuf;
import net.minecraft.registry.*;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.util.Identifier;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

public class TagPacketSerializer {
	public static Map<RegistryKey<? extends Registry<?>>, Serialized> serializeTags(CombinedDynamicRegistries<ServerDynamicRegistryType> dynamicRegistryManager) { throw new UnsupportedOperationException(); }
	private static <T>Serialized serializeTags(Registry<T> registry) { throw new UnsupportedOperationException(); }
	static <T>TagGroupLoader.RegistryTags<T> toRegistryTags(Registry<T> registry, Serialized tags) { throw new UnsupportedOperationException(); }
	public static final class Serialized {
		public static Serialized NONE;
		public Map<Identifier, IntList> contents;
		public Serialized(Map<Identifier, IntList> contents) { throw new UnsupportedOperationException(); }
		public void writeBuf(PacketByteBuf buf) { throw new UnsupportedOperationException(); }
		public static Serialized fromBuf(PacketByteBuf buf) { throw new UnsupportedOperationException(); }
		public boolean isEmpty() { throw new UnsupportedOperationException(); }
		public int size() { throw new UnsupportedOperationException(); }
		public <T>TagGroupLoader.RegistryTags<T> toRegistryTags(Registry<T> registry) { throw new UnsupportedOperationException(); }
		public Serialized() {}
	}
}
