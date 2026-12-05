package net.minecraft.world.event;

import com.mojang.serialization.MapCodec;
import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;

public interface PositionSourceType<T> {
	public static final PositionSourceType<BlockPositionSource> BLOCK = null;
	public static final PositionSourceType<EntityPositionSource> ENTITY = null;
	MapCodec<T> getCodec();
	PacketCodec<? super RegistryByteBuf, T> getPacketCodec();
	static <S extends PositionSourceType<T>, T extends PositionSource>S register(String id, S positionSourceType) { throw new UnsupportedOperationException(); }
}
