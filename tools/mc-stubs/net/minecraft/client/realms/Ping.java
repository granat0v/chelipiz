package net.minecraft.client.realms;

import com.google.common.collect.Lists;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.realms.dto.RegionPingResult;
import net.minecraft.util.Util;
import org.apache.commons.io.IOUtils;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.net.SocketAddress;
import java.util.Comparator;
import java.util.List;

public class Ping {
	private static int PING_ATTEMPTS;
	private static int TIMEOUT_MS;
	private static int HTTP_PORT;
	public static List<RegionPingResult> ping(Ping.Region... regions) { throw new UnsupportedOperationException(); }
	public static List<RegionPingResult> pingAllRegions() { throw new UnsupportedOperationException(); }
	private static int pingHost(String host) { throw new UnsupportedOperationException(); }
	private static long now() { throw new UnsupportedOperationException(); }
	enum Region {
		US_EAST_1, US_WEST_2, US_WEST_1, EU_WEST_1, AP_SOUTHEAST_1, AP_SOUTHEAST_2, AP_NORTHEAST_1, SA_EAST_1;
		Region() {}
		public String name;
		public String endpoint;
		Region(String name, String endpoint) { throw new UnsupportedOperationException(); }
	}
}
