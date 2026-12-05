package net.minecraft.registry;

import com.google.common.collect.MapMaker;
import com.mojang.serialization.Codec;
import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.util.Identifier;
import java.util.Optional;
import java.util.concurrent.ConcurrentMap;

public class RegistryKey<T> {
	private static ConcurrentMap<RegistryKey.RegistryIdPair, RegistryKey<?>> INSTANCES;
	private Identifier registry;
	private Identifier value;
	public static <T>Codec<RegistryKey<T>> createCodec(RegistryKey<? extends Registry<T>> registry) { throw new UnsupportedOperationException(); }
	public static <T>PacketCodec<ByteBuf, RegistryKey<T>> createPacketCodec(RegistryKey<? extends Registry<T>> registry) { throw new UnsupportedOperationException(); }
	public static <T>RegistryKey<T> of(RegistryKey<? extends Registry<T>> registry, Identifier value) { throw new UnsupportedOperationException(); }
	public static <T>RegistryKey<Registry<T>> ofRegistry(Identifier registry) { throw new UnsupportedOperationException(); }
	private static <T>RegistryKey<T> of(Identifier registry, Identifier value) { throw new UnsupportedOperationException(); }
	public RegistryKey(Identifier registry, Identifier value) { throw new UnsupportedOperationException(); }
	public String toString() { throw new UnsupportedOperationException(); }
	public boolean isOf(RegistryKey<? extends Registry<?>> registryRef) { throw new UnsupportedOperationException(); }
	public <E>Optional<RegistryKey<E>> tryCast(RegistryKey<? extends Registry<E>> registryRef) { throw new UnsupportedOperationException(); }
	public Identifier getValue() { throw new UnsupportedOperationException(); }
	public Identifier getRegistry() { throw new UnsupportedOperationException(); }
	public RegistryKey<Registry<T>> getRegistryRef() { throw new UnsupportedOperationException(); }
	record RegistryIdPair(Identifier registry, Identifier id) {
	}
	public RegistryKey() {}
}
