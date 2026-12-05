package net.minecraft.component.type;

import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.util.function.ValueLists;
import java.util.function.IntFunction;

public enum MapPostProcessingComponent {
	LOCK, SCALE;
	MapPostProcessingComponent() {}
	public static IntFunction<MapPostProcessingComponent> ID_TO_VALUE;
	public static PacketCodec<ByteBuf, MapPostProcessingComponent> PACKET_CODEC;
	private int id;
	MapPostProcessingComponent(int id) { throw new UnsupportedOperationException(); }
	public int getId() { throw new UnsupportedOperationException(); }
}
