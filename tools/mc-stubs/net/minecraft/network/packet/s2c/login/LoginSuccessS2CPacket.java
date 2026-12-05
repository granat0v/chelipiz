package net.minecraft.network.packet.s2c.login;

import com.mojang.authlib.GameProfile;
import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.network.listener.ClientLoginPacketListener;
import net.minecraft.network.packet.LoginPackets;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.PacketType;

public record LoginSuccessS2CPacket(GameProfile profile) implements Packet<ClientLoginPacketListener> {
	public static PacketCodec<ByteBuf, LoginSuccessS2CPacket> CODEC;
	public PacketType<LoginSuccessS2CPacket> getPacketType() { throw new UnsupportedOperationException(); }
	public void apply(ClientLoginPacketListener clientLoginPacketListener) { throw new UnsupportedOperationException(); }
	public boolean transitionsNetworkState() { throw new UnsupportedOperationException(); }
}
