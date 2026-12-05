package net.minecraft.network.encoding;

import io.netty.buffer.ByteBuf;

public class VarLongs {
	private static int MAX_BYTES;
	private static int DATA_BITS_MASK;
	private static int MORE_BITS_MASK;
	private static int DATA_BITS_PER_BYTE;
	public static int getSizeInBytes(long value) { throw new UnsupportedOperationException(); }
	public static boolean shouldContinueRead(byte b) { throw new UnsupportedOperationException(); }
	public static long read(ByteBuf buf) { throw new UnsupportedOperationException(); }
	public static ByteBuf write(ByteBuf buf, long value) { throw new UnsupportedOperationException(); }
}
