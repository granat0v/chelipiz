package net.minecraft.server.chase;

import com.mojang.logging.LogUtils;
import net.minecraft.server.PlayerManager;
import net.minecraft.server.command.ChaseCommand;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.util.Util;
import org.apache.commons.io.IOUtils;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import java.io.IOException;
import java.io.OutputStream;
import java.net.InetAddress;
import java.net.ServerSocket;
import java.net.Socket;
import java.nio.channels.ClosedByInterruptException;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.stream.Collectors;

public class ChaseServer {
	private static Logger LOGGER;
	private static int BACKLOG;
	private String ip;
	private int port;
	private PlayerManager playerManager;
	private int interval;
	private boolean running;
	private ServerSocket socket;
	private CopyOnWriteArrayList<Socket> clientSockets;
	public ChaseServer(String ip, int port, PlayerManager playerManager, int interval) { throw new UnsupportedOperationException(); }
	public void start() throws IOException { throw new UnsupportedOperationException(); }
	public void stop() { throw new UnsupportedOperationException(); }
	private void runSender() { throw new UnsupportedOperationException(); }
	private void runAcceptor() { throw new UnsupportedOperationException(); }
	private TeleportPos getTeleportPosition() { throw new UnsupportedOperationException(); }
	record TeleportPos(String dimensionName, double x, double y, double z, float yaw, float pitch) {
		String getTeleportCommand() { throw new UnsupportedOperationException(); }
	}
	public ChaseServer() {}
}
