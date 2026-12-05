package net.minecraft.network.packet.s2c.login;

import net.minecraft.network.PacketByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.encryption.NetworkEncryptionException;
import net.minecraft.network.encryption.NetworkEncryptionUtils;
import net.minecraft.network.listener.ClientLoginPacketListener;
import net.minecraft.network.packet.LoginPackets;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.PacketType;
import java.security.PublicKey;

public class LoginHelloS2CPacket implements Packet<ClientLoginPacketListener> {
	public static PacketCodec<PacketByteBuf, LoginHelloS2CPacket> CODEC;
	private String serverId;
	private byte[] publicKey;
	private byte[] nonce;
	private boolean needsAuthentication;
	public LoginHelloS2CPacket(String serverId, byte[] publicKey, byte[] nonce, boolean needsAuthentication) { throw new UnsupportedOperationException(); }
	public LoginHelloS2CPacket(PacketByteBuf buf) { throw new UnsupportedOperationException(); }
	private void write(PacketByteBuf buf) { throw new UnsupportedOperationException(); }
	public PacketType<LoginHelloS2CPacket> getPacketType() { throw new UnsupportedOperationException(); }
	public void apply(ClientLoginPacketListener clientLoginPacketListener) { throw new UnsupportedOperationException(); }
	public String getServerId() { throw new UnsupportedOperationException(); }
	public PublicKey getPublicKey() throws NetworkEncryptionException { throw new UnsupportedOperationException(); }
	public byte[] getNonce() { throw new UnsupportedOperationException(); }
	public boolean needsAuthentication() { throw new UnsupportedOperationException(); }
	public LoginHelloS2CPacket() {}
}
