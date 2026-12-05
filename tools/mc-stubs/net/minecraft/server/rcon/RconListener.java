package net.minecraft.server.rcon;

import com.google.common.collect.Lists;
import com.mojang.logging.LogUtils;
import net.minecraft.server.dedicated.DedicatedServer;
import net.minecraft.server.dedicated.ServerPropertiesHandler;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import java.io.IOException;
import java.net.InetAddress;
import java.net.ServerSocket;
import java.net.Socket;
import java.net.SocketTimeoutException;
import java.util.List;

public class RconListener extends RconBase {
	private static Logger SERVER_LOGGER;
	private ServerSocket listener;
	private String password;
	private List<RconClient> clients;
	private DedicatedServer server;
	public RconListener(DedicatedServer server, ServerSocket listener, String password) { throw new UnsupportedOperationException(); }
	private void removeStoppedClients() { throw new UnsupportedOperationException(); }
	public void run() { throw new UnsupportedOperationException(); }
	public static RconListener create(DedicatedServer server) { throw new UnsupportedOperationException(); }
	public void stop() { throw new UnsupportedOperationException(); }
	private void closeSocket(ServerSocket socket) { throw new UnsupportedOperationException(); }
	public RconListener() {}
}
