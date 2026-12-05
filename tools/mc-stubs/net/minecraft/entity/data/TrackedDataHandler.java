package net.minecraft.entity.data;

import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;

public interface TrackedDataHandler<T> {
	PacketCodec<? super RegistryByteBuf, T> codec();
	default TrackedData<T> create(int id) { throw new UnsupportedOperationException(); }
	T copy(T value);
	static <T>TrackedDataHandler<T> create(PacketCodec<? super RegistryByteBuf, T> codec) { throw new UnsupportedOperationException(); }
	interface ImmutableHandler<T> extends TrackedDataHandler<T> {
		default T copy(T object) { throw new UnsupportedOperationException(); }
	}
}
