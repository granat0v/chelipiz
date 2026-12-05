package net.minecraft.registry.entry;

import com.mojang.datafixers.util.Either;
import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryWrapper;
import java.util.Optional;
import java.util.function.Function;

public record LazyRegistryEntryReference<T>(Either<RegistryEntry<T>, RegistryKey<T>> contents) {
	public static <T>Codec<LazyRegistryEntryReference<T>> createCodec(RegistryKey<Registry<T>> registryRef, Codec<RegistryEntry<T>> entryCodec) { throw new UnsupportedOperationException(); }
	public static <T>PacketCodec<RegistryByteBuf, LazyRegistryEntryReference<T>> createPacketCodec(RegistryKey<Registry<T>> registryRef, PacketCodec<RegistryByteBuf, RegistryEntry<T>> entryPacketCodec) { throw new UnsupportedOperationException(); }
	public Optional<T> resolveValue(Registry<T> registry) { throw new UnsupportedOperationException(); }
	public Optional<RegistryEntry<T>> resolveEntry(RegistryWrapper.WrapperLookup registries) { throw new UnsupportedOperationException(); }
	public Optional<RegistryKey<T>> getKey() { throw new UnsupportedOperationException(); }
}
