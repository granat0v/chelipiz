package net.minecraft.network.state;

import net.minecraft.network.NetworkPhase;
import net.minecraft.network.PacketByteBuf;
import net.minecraft.network.listener.ServerHandshakePacketListener;
import net.minecraft.network.packet.HandshakePackets;
import net.minecraft.network.packet.c2s.handshake.HandshakeC2SPacket;

public class HandshakeStates {
	public static NetworkStateFactory<ServerHandshakePacketListener, PacketByteBuf> C2S_FACTORY;
	public static NetworkState<ServerHandshakePacketListener> C2S;
}
