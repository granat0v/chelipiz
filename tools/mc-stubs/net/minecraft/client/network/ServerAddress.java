package net.minecraft.client.network;

import com.google.common.net.HostAndPort;
import com.mojang.logging.LogUtils;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import java.net.IDN;

public final class ServerAddress {
	public static int DEFAULT_PORT;
	private static Logger LOGGER;
	private static ServerAddress INVALID;
	private HostAndPort hostAndPort;
	public ServerAddress(String host, int port) { throw new UnsupportedOperationException(); }
	public ServerAddress(HostAndPort hostAndPort) { throw new UnsupportedOperationException(); }
	public String getAddress() { throw new UnsupportedOperationException(); }
	public int getPort() { throw new UnsupportedOperationException(); }
	public static ServerAddress parse(String address) { throw new UnsupportedOperationException(); }
	public static boolean isValid(String address) { throw new UnsupportedOperationException(); }
	static int portOrDefault(String port) { throw new UnsupportedOperationException(); }
	public String toString() { throw new UnsupportedOperationException(); }
	public boolean equals(Object o) { throw new UnsupportedOperationException(); }
	public int hashCode() { throw new UnsupportedOperationException(); }
	public ServerAddress() {}
}
