package net.minecraft.world.debug.data;

import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.util.math.BlockPos;
import java.util.List;
import java.util.Optional;

public record BeeDebugData(Optional<BlockPos> hivePos, Optional<BlockPos> flowerPos, int travelTicks, List<BlockPos> blacklistedHives) {
	public static PacketCodec<ByteBuf, BeeDebugData> PACKET_CODEC;
	public boolean hivePosEquals(BlockPos pos) { throw new UnsupportedOperationException(); }
}
