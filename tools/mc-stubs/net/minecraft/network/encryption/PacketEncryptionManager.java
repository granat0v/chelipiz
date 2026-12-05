package net.minecraft.network.encryption;

import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import javax.crypto.Cipher;
import javax.crypto.ShortBufferException;

public class PacketEncryptionManager {
	private Cipher cipher;
	private byte[] conversionBuffer;
	private byte[] encryptionBuffer;
	public PacketEncryptionManager(Cipher cipher) { throw new UnsupportedOperationException(); }
	private byte[] toByteArray(ByteBuf buf) { throw new UnsupportedOperationException(); }
	protected ByteBuf decrypt(ChannelHandlerContext context, ByteBuf buf) throws ShortBufferException { throw new UnsupportedOperationException(); }
	protected void encrypt(ByteBuf buf, ByteBuf result) throws ShortBufferException { throw new UnsupportedOperationException(); }
	public PacketEncryptionManager() {}
}
