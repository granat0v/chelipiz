package net.minecraft.registry;

import com.mojang.serialization.DynamicOps;
import io.netty.buffer.ByteBuf;
import net.minecraft.nbt.NbtElement;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.registry.entry.RegistryEntryInfo;
import net.minecraft.util.Identifier;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.function.BiConsumer;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class SerializableRegistries {
	private static Set<RegistryKey<? extends Registry<?>>> SYNCED_REGISTRIES;
	public static void forEachSyncedRegistry(DynamicOps<NbtElement> nbtOps, DynamicRegistryManager registryManager, Set<VersionedIdentifier> knownPacks, BiConsumer<RegistryKey<? extends Registry<?>>, List<SerializedRegistryEntry>> callback) { throw new UnsupportedOperationException(); }
	private static <T>void serialize(DynamicOps<NbtElement> nbtOps, RegistryLoader.Entry<T> entry, DynamicRegistryManager registryManager, Set<VersionedIdentifier> knownPacks, BiConsumer<RegistryKey<? extends Registry<?>>, List<SerializedRegistryEntry>> callback) { throw new UnsupportedOperationException(); }
	private static Stream<DynamicRegistryManager.Entry<?>> stream(DynamicRegistryManager dynamicRegistryManager) { throw new UnsupportedOperationException(); }
	public static Stream<DynamicRegistryManager.Entry<?>> streamDynamicEntries(CombinedDynamicRegistries<ServerDynamicRegistryType> combinedRegistries) { throw new UnsupportedOperationException(); }
	public static Stream<DynamicRegistryManager.Entry<?>> streamRegistryManagerEntries(CombinedDynamicRegistries<ServerDynamicRegistryType> combinedRegistries) { throw new UnsupportedOperationException(); }
	public static boolean isSynced(RegistryKey<? extends Registry<?>> key) { throw new UnsupportedOperationException(); }
	public record SerializedRegistryEntry(Identifier id, Optional<NbtElement> data) {
		public static PacketCodec<ByteBuf, SerializedRegistryEntry> PACKET_CODEC;
	}
}
