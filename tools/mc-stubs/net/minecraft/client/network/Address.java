package net.minecraft.client.network;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import java.net.InetSocketAddress;

public interface Address {
	String getHostName();
	String getHostAddress();
	int getPort();
	InetSocketAddress getInetSocketAddress();
	static Address create(InetSocketAddress address) { throw new UnsupportedOperationException(); }
}
