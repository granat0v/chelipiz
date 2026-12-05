package net.minecraft.server;

import com.google.gson.JsonObject;
import net.minecraft.server.dedicated.management.listener.ManagementListener;
import org.jspecify.annotations.Nullable;
import java.io.File;
import java.net.SocketAddress;

public class BannedIpList extends ServerConfigList<String, BannedIpEntry> {
	public BannedIpList(File file, ManagementListener managementListener) { throw new UnsupportedOperationException(); }
	protected ServerConfigEntry<String> fromJson(JsonObject json) { throw new UnsupportedOperationException(); }
	public boolean isBanned(SocketAddress address) { throw new UnsupportedOperationException(); }
	public boolean isBanned(String ip) { throw new UnsupportedOperationException(); }
	public BannedIpEntry get(SocketAddress address) { throw new UnsupportedOperationException(); }
	public boolean add(BannedIpEntry entry) { throw new UnsupportedOperationException(); }
	public boolean remove(String ip) { throw new UnsupportedOperationException(); }
	public void clear() { throw new UnsupportedOperationException(); }
	private String stringifyAddress(SocketAddress address) { throw new UnsupportedOperationException(); }
	public BannedIpList() {}
}
