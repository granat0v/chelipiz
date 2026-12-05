package net.minecraft.network.encoding;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufUtil;
import io.netty.handler.codec.DecoderException;
import io.netty.handler.codec.EncoderException;
import java.nio.charset.StandardCharsets;

public class StringEncoding {
	public static String decode(ByteBuf buf, int maxLength) { throw new UnsupportedOperationException(); }
	public static void encode(ByteBuf buf, CharSequence string, int maxLength) { throw new UnsupportedOperationException(); }
}
