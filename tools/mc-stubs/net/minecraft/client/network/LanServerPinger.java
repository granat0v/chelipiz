package net.minecraft.client.network;

import com.mojang.logging.LogUtils;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.util.logging.UncaughtExceptionLogger;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.nio.charset.StandardCharsets;
import java.util.concurrent.atomic.AtomicInteger;

public class LanServerPinger extends Thread {
	public static String PING_ADDRESS;
	public static int PING_PORT;
	private static long PING_INTERVAL_MS;
	private static AtomicInteger THREAD_ID;
	private static Logger LOGGER;
	private String motd;
	private String addressPort;
	private DatagramSocket socket;
	private boolean running;
	public LanServerPinger(String motd, String addressPort) throws IOException { throw new UnsupportedOperationException(); }
	public void run() { throw new UnsupportedOperationException(); }
	public void interrupt() { throw new UnsupportedOperationException(); }
	public static String createAnnouncement(String motd, String addressPort) { throw new UnsupportedOperationException(); }
	public static String parseAnnouncementMotd(String announcement) { throw new UnsupportedOperationException(); }
	public static String parseAnnouncementAddressPort(String announcement) { throw new UnsupportedOperationException(); }
	public LanServerPinger() {}
}
