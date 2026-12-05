package net.minecraft.server.network;

import net.minecraft.network.ClientConnection;
import net.minecraft.network.DisconnectionInfo;
import net.minecraft.network.listener.ServerHandshakePacketListener;
import net.minecraft.network.packet.c2s.handshake.ConnectionIntent;
import net.minecraft.network.packet.c2s.handshake.HandshakeC2SPacket;
import net.minecraft.network.state.LoginStates;
import net.minecraft.server.MinecraftServer;

public class LocalServerHandshakeNetworkHandler implements ServerHandshakePacketListener {
	private MinecraftServer server;
	private ClientConnection connection;
	public LocalServerHandshakeNetworkHandler(MinecraftServer server, ClientConnection connection) { throw new UnsupportedOperationException(); }
	public void onHandshake(HandshakeC2SPacket packet) { throw new UnsupportedOperationException(); }
	public void onDisconnected(DisconnectionInfo info) { throw new UnsupportedOperationException(); }
	public boolean isConnectionOpen() { throw new UnsupportedOperationException(); }
	public LocalServerHandshakeNetworkHandler() {}
}
