package net.minecraft.network.packet.c2s.login;

import net.minecraft.network.PacketByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.encryption.NetworkEncryptionException;
import net.minecraft.network.encryption.NetworkEncryptionUtils;
import net.minecraft.network.listener.ServerLoginPacketListener;
import net.minecraft.network.packet.LoginPackets;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.PacketType;
import javax.crypto.SecretKey;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.util.Arrays;

public class LoginKeyC2SPacket implements Packet<ServerLoginPacketListener> {
	public static PacketCodec<PacketByteBuf, LoginKeyC2SPacket> CODEC;
	private byte[] encryptedSecretKey;
	private byte[] nonce;
	public LoginKeyC2SPacket(SecretKey secretKey, PublicKey publicKey, byte[] nonce) throws NetworkEncryptionException { throw new UnsupportedOperationException(); }
	public LoginKeyC2SPacket(PacketByteBuf buf) { throw new UnsupportedOperationException(); }
	private void write(PacketByteBuf buf) { throw new UnsupportedOperationException(); }
	public PacketType<LoginKeyC2SPacket> getPacketType() { throw new UnsupportedOperationException(); }
	public void apply(ServerLoginPacketListener serverLoginPacketListener) { throw new UnsupportedOperationException(); }
	public SecretKey decryptSecretKey(PrivateKey privateKey) throws NetworkEncryptionException { throw new UnsupportedOperationException(); }
	public boolean verifySignedNonce(byte[] nonce, PrivateKey privateKey) { throw new UnsupportedOperationException(); }
	public LoginKeyC2SPacket() {}
}
