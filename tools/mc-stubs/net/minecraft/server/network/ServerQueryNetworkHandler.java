package net.minecraft.server.network;

import net.minecraft.network.ClientConnection;
import net.minecraft.network.DisconnectionInfo;
import net.minecraft.network.listener.ServerQueryPacketListener;
import net.minecraft.network.packet.c2s.query.QueryPingC2SPacket;
import net.minecraft.network.packet.c2s.query.QueryRequestC2SPacket;
import net.minecraft.network.packet.s2c.query.PingResultS2CPacket;
import net.minecraft.network.packet.s2c.query.QueryResponseS2CPacket;
import net.minecraft.server.ServerMetadata;
import net.minecraft.text.Text;

public class ServerQueryNetworkHandler implements ServerQueryPacketListener {
	private static Text REQUEST_HANDLED;
	private ServerMetadata metadata;
	private ClientConnection connection;
	private boolean responseSent;
	public ServerQueryNetworkHandler(ServerMetadata metadata, ClientConnection connection) { throw new UnsupportedOperationException(); }
	public void onDisconnected(DisconnectionInfo info) { throw new UnsupportedOperationException(); }
	public boolean isConnectionOpen() { throw new UnsupportedOperationException(); }
	public void onRequest(QueryRequestC2SPacket packet) { throw new UnsupportedOperationException(); }
	public void onQueryPing(QueryPingC2SPacket packet) { throw new UnsupportedOperationException(); }
	public ServerQueryNetworkHandler() {}
}
