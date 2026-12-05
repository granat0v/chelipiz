package net.minecraft.network.encryption;

import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.MessageToByteEncoder;
import javax.crypto.Cipher;

public class PacketEncryptor extends MessageToByteEncoder<ByteBuf> {
	private PacketEncryptionManager manager;
	public PacketEncryptor(Cipher cipher) { throw new UnsupportedOperationException(); }
	protected void encode(ChannelHandlerContext context, ByteBuf input, ByteBuf output) throws Exception { throw new UnsupportedOperationException(); }
	public PacketEncryptor() {}
}
