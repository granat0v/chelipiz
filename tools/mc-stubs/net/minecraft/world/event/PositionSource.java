package net.minecraft.world.event;

import com.mojang.serialization.Codec;
import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.registry.Registries;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import java.util.Optional;

public interface PositionSource {
	public static final Codec<PositionSource> CODEC = null;
	public static final PacketCodec<RegistryByteBuf, PositionSource> PACKET_CODEC = null;
	Optional<Vec3d> getPos(World world);
	PositionSourceType<? extends PositionSource> getType();
}
