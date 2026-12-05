package net.minecraft.world.debug.data;

import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.util.math.BlockBox;
import java.util.List;

public record StructureDebugData(BlockBox boundingBox, List<StructureDebugData.Piece> pieces) {
	public static PacketCodec<ByteBuf, StructureDebugData> PACKET_CODEC;
	public record Piece(BlockBox boundingBox, boolean isStart) {
		public static PacketCodec<ByteBuf, Piece> PACKET_CODEC;
	}
}
