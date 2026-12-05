package net.minecraft.component;

import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.DynamicOps;
import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import java.util.Map.Entry;

public record Component<T>(ComponentType<T> type, T value) {
	public static PacketCodec<RegistryByteBuf, Component<?>> PACKET_CODEC;
	static Component<?> of(Entry<ComponentType<?>, Object> entry) { throw new UnsupportedOperationException(); }
	public static <T>Component<T> of(ComponentType<T> type, Object value) { throw new UnsupportedOperationException(); }
	public void apply(MergedComponentMap components) { throw new UnsupportedOperationException(); }
	public <D>DataResult<D> encode(DynamicOps<D> ops) { throw new UnsupportedOperationException(); }
	public String toString() { throw new UnsupportedOperationException(); }
}
