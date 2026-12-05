package net.minecraft.network.state;

import io.netty.buffer.ByteBuf;
import net.minecraft.network.NetworkPhase;
import net.minecraft.network.PacketByteBuf;
import net.minecraft.network.listener.ClientQueryPacketListener;
import net.minecraft.network.listener.ServerQueryPacketListener;
import net.minecraft.network.packet.PingPackets;
import net.minecraft.network.packet.StatusPackets;
import net.minecraft.network.packet.c2s.query.QueryPingC2SPacket;
import net.minecraft.network.packet.c2s.query.QueryRequestC2SPacket;
import net.minecraft.network.packet.s2c.query.PingResultS2CPacket;
import net.minecraft.network.packet.s2c.query.QueryResponseS2CPacket;

public class QueryStates {
	public static NetworkStateFactory<ServerQueryPacketListener, ByteBuf> C2S_FACTORY;
	public static NetworkState<ServerQueryPacketListener> C2S;
	public static NetworkStateFactory<ClientQueryPacketListener, PacketByteBuf> S2C_FACTORY;
	public static NetworkState<ClientQueryPacketListener> S2C;
}
