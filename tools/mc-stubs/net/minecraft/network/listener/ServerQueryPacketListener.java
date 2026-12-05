package net.minecraft.network.listener;

import net.minecraft.network.NetworkPhase;
import net.minecraft.network.packet.c2s.query.QueryRequestC2SPacket;

public interface ServerQueryPacketListener extends ServerCrashSafePacketListener, ServerQueryPingPacketListener {
	default NetworkPhase getPhase() { throw new UnsupportedOperationException(); }
	void onRequest(QueryRequestC2SPacket packet);
}
