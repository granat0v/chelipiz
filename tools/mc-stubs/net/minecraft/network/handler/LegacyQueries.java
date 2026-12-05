package net.minecraft.network.handler;

import io.netty.buffer.ByteBuf;
import java.nio.charset.StandardCharsets;

public class LegacyQueries {
	public static int HEADER;
	public static String PING_HOST;
	public static int QUERY_PACKET_ID;
	public static int LEGACY_PING_BYTE;
	public static int BUFFER_SIZE;
	public static int PROTOCOL_VERSION;
	public static void write(ByteBuf buf, String string) { throw new UnsupportedOperationException(); }
	public static String read(ByteBuf buf) { throw new UnsupportedOperationException(); }
}
