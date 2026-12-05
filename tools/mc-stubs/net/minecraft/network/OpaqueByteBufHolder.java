package net.minecraft.network;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufUtil;
import io.netty.util.ReferenceCounted;

public record OpaqueByteBufHolder(ByteBuf contents) implements ReferenceCounted {
	public static Object pack(Object buf) { throw new UnsupportedOperationException(); }
	public static Object unpack(Object holder) { throw new UnsupportedOperationException(); }
	public int refCnt() { throw new UnsupportedOperationException(); }
	public OpaqueByteBufHolder retain() { throw new UnsupportedOperationException(); }
	public OpaqueByteBufHolder retain(int increment) { throw new UnsupportedOperationException(); }
	public OpaqueByteBufHolder touch() { throw new UnsupportedOperationException(); }
	public OpaqueByteBufHolder touch(Object hint) { throw new UnsupportedOperationException(); }
	public boolean release() { throw new UnsupportedOperationException(); }
	public boolean release(int decrement) { throw new UnsupportedOperationException(); }
}
