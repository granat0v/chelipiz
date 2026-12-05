package net.minecraft.world.debug.data;

import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.util.math.BlockPos;
import java.util.Optional;

public record BreezeDebugData(Optional<Integer> attackTarget, Optional<BlockPos> jumpTarget) {
	public static PacketCodec<ByteBuf, BreezeDebugData> PACKET_CODEC;
}
