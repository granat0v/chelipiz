package net.minecraft.server.network;

import net.minecraft.SharedConstants;
import net.minecraft.network.ClientConnection;
import net.minecraft.network.DisconnectionInfo;
import net.minecraft.network.listener.ServerHandshakePacketListener;
import net.minecraft.network.packet.c2s.handshake.HandshakeC2SPacket;
import net.minecraft.network.packet.s2c.login.LoginDisconnectS2CPacket;
import net.minecraft.network.state.LoginStates;
import net.minecraft.network.state.QueryStates;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.ServerMetadata;
import net.minecraft.text.Text;

public class ServerHandshakeNetworkHandler implements ServerHandshakePacketListener {
	private static Text IGNORING_STATUS_REQUEST_MESSAGE;
	private MinecraftServer server;
	private ClientConnection connection;
	public ServerHandshakeNetworkHandler(MinecraftServer server, ClientConnection connection) { throw new UnsupportedOperationException(); }
	public void onHandshake(HandshakeC2SPacket packet) { throw new UnsupportedOperationException(); }
	private void login(HandshakeC2SPacket packet, boolean transfer) { throw new UnsupportedOperationException(); }
	public void onDisconnected(DisconnectionInfo info) { throw new UnsupportedOperationException(); }
	public boolean isConnectionOpen() { throw new UnsupportedOperationException(); }
	public ServerHandshakeNetworkHandler() {}
}
