package net.minecraft.registry.tag;

import com.google.common.collect.Interner;
import com.google.common.collect.Interners;
import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import io.netty.buffer.ByteBuf;
import net.fabricmc.fabric.api.tag.FabricTagKey;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.util.Identifier;
import java.util.Optional;

public record TagKey<T>(RegistryKey<? extends Registry<T>> registryRef, Identifier id) implements FabricTagKey {
	private static Interner<TagKey<?>> INTERNER;
	public static <T>Codec<TagKey<T>> unprefixedCodec(RegistryKey<? extends Registry<T>> registryRef) { throw new UnsupportedOperationException(); }
	public static <T>Codec<TagKey<T>> codec(RegistryKey<? extends Registry<T>> registryRef) { throw new UnsupportedOperationException(); }
	public static <T>PacketCodec<ByteBuf, TagKey<T>> packetCodec(RegistryKey<? extends Registry<T>> registryRef) { throw new UnsupportedOperationException(); }
	public static <T>TagKey<T> of(RegistryKey<? extends Registry<T>> registryRef, Identifier id) { throw new UnsupportedOperationException(); }
	public boolean isOf(RegistryKey<? extends Registry<?>> registryRef) { throw new UnsupportedOperationException(); }
	public <E>Optional<TagKey<E>> tryCast(RegistryKey<? extends Registry<E>> registryRef) { throw new UnsupportedOperationException(); }
	public String toString() { throw new UnsupportedOperationException(); }
}
