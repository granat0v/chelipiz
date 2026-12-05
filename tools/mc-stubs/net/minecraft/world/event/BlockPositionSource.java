package net.minecraft.world.event;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import java.util.Optional;

public record BlockPositionSource(BlockPos pos) implements PositionSource {
	public static MapCodec<BlockPositionSource> CODEC;
	public static PacketCodec<ByteBuf, BlockPositionSource> PACKET_CODEC;
	public Optional<Vec3d> getPos(World world) { throw new UnsupportedOperationException(); }
	public PositionSourceType<BlockPositionSource> getType() { throw new UnsupportedOperationException(); }
	public static class Type implements PositionSourceType<BlockPositionSource> {
		public MapCodec<BlockPositionSource> getCodec() { throw new UnsupportedOperationException(); }
		public PacketCodec<ByteBuf, BlockPositionSource> getPacketCodec() { throw new UnsupportedOperationException(); }
	}
}
