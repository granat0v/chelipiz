package net.minecraft.server.rcon;

import com.mojang.logging.LogUtils;
import net.minecraft.server.dedicated.DedicatedServer;
import org.slf4j.Logger;
import java.io.BufferedInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.Socket;
import java.nio.charset.StandardCharsets;
import java.util.Locale;

public class RconClient extends RconBase {
	private static Logger LOGGER;
	private static int PACKET_TYPE_LOGIN;
	private static int PACKET_TYPE_COMMAND;
	private static int PACKET_TYPE_RESPONSE;
	private static int RESPONSE_TYPE_AUTH_SUCCESS;
	private static int RESPONSE_TYPE_AUTH_FAILURE;
	private boolean authenticated;
	private Socket socket;
	private byte[] packetBuffer;
	private String password;
	private DedicatedServer server;
	public RconClient(DedicatedServer server, String password, Socket socket) { throw new UnsupportedOperationException(); }
	public void run() { throw new UnsupportedOperationException(); }
	private void respond(int sessionToken, int responseType, String message) throws IOException { throw new UnsupportedOperationException(); }
	private void fail() throws IOException { throw new UnsupportedOperationException(); }
	private void respond(int sessionToken, String message) throws IOException { throw new UnsupportedOperationException(); }
	public void stop() { throw new UnsupportedOperationException(); }
	private void close() { throw new UnsupportedOperationException(); }
	public RconClient() {}
}
