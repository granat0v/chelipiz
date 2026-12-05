package net.minecraft.client.network;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.util.Util;

public class LanServerInfo {
	private String motd;
	private String addressPort;
	private long lastTimeMillis;
	public LanServerInfo(String motd, String addressPort) { throw new UnsupportedOperationException(); }
	public String getMotd() { throw new UnsupportedOperationException(); }
	public String getAddressPort() { throw new UnsupportedOperationException(); }
	public void updateLastTime() { throw new UnsupportedOperationException(); }
	public LanServerInfo() {}
}
