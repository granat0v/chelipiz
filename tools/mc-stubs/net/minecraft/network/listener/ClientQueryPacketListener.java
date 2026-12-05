package net.minecraft.network.listener;

import net.minecraft.network.NetworkPhase;
import net.minecraft.network.packet.s2c.query.QueryResponseS2CPacket;

public interface ClientQueryPacketListener extends ClientPingResultPacketListener, ClientPacketListener {
	default NetworkPhase getPhase() { throw new UnsupportedOperationException(); }
	void onResponse(QueryResponseS2CPacket packet);
}
