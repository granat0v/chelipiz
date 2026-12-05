package net.minecraft.client.network;

import com.google.common.collect.Lists;
import com.mojang.logging.LogUtils;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.util.logging.UncaughtExceptionLogger;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import java.io.IOException;
import java.net.DatagramPacket;
import java.net.InetAddress;
import java.net.MulticastSocket;
import java.net.SocketTimeoutException;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

public class LanServerQueryManager {
	static AtomicInteger THREAD_ID;
	static Logger LOGGER;
	public static class LanServerDetector extends Thread {
		private static String MULTICAST_GROUP;
		private static int MULTICAST_PORT;
		private static int SOCKET_TIMEOUT_MS;
		private static int BUFFER_SIZE;
		private LanServerQueryManager.LanServerEntryList entryList;
		private InetAddress multicastAddress;
		private MulticastSocket socket;
		public LanServerDetector(LanServerQueryManager.LanServerEntryList entryList) throws IOException { throw new UnsupportedOperationException(); }
		public void run() { throw new UnsupportedOperationException(); }
		public LanServerDetector() {}
	}
	public static class LanServerEntryList {
		private List<LanServerInfo> serverEntries;
		private boolean dirty;
		public synchronized List<LanServerInfo> getEntriesIfUpdated() { throw new UnsupportedOperationException(); }
		public synchronized void addServer(String announcement, InetAddress address) { throw new UnsupportedOperationException(); }
	}
}
