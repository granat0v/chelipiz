package net.minecraft.network.encryption;

import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.MessageToMessageDecoder;
import javax.crypto.Cipher;
import java.util.List;

public class PacketDecryptor extends MessageToMessageDecoder<ByteBuf> {
	private PacketEncryptionManager manager;
	public PacketDecryptor(Cipher cipher) { throw new UnsupportedOperationException(); }
	protected void decode(ChannelHandlerContext context, ByteBuf buf, List<Object> out) throws Exception { throw new UnsupportedOperationException(); }
	public PacketDecryptor() {}
}
