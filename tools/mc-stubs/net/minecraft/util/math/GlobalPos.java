package net.minecraft.util.math;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.world.World;

public record GlobalPos(RegistryKey<World> dimension, BlockPos pos) {
	public static MapCodec<GlobalPos> MAP_CODEC;
	public static Codec<GlobalPos> CODEC;
	public static PacketCodec<ByteBuf, GlobalPos> PACKET_CODEC;
	public static GlobalPos create(RegistryKey<World> dimension, BlockPos pos) { throw new UnsupportedOperationException(); }
	public String toString() { throw new UnsupportedOperationException(); }
	public boolean isWithinRange(RegistryKey<World> dimension, BlockPos otherPos, int maxDistance) { throw new UnsupportedOperationException(); }
}
