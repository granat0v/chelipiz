package net.minecraft.server.dedicated.management.handler;

import net.minecraft.server.BannedIpEntry;
import net.minecraft.server.BannedPlayerEntry;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.PlayerConfigEntry;
import net.minecraft.server.dedicated.management.ManagementLogger;
import net.minecraft.server.dedicated.management.network.ManagementConnectionId;
import java.util.Collection;

public class BanManagementHandlerImpl implements BanManagementHandler {
	private MinecraftServer server;
	private ManagementLogger logger;
	public BanManagementHandlerImpl(MinecraftServer server, ManagementLogger logger) { throw new UnsupportedOperationException(); }
	public void addPlayer(BannedPlayerEntry entry, ManagementConnectionId remote) { throw new UnsupportedOperationException(); }
	public void removePlayer(PlayerConfigEntry entry, ManagementConnectionId remote) { throw new UnsupportedOperationException(); }
	public void clearBanList(ManagementConnectionId remote) { throw new UnsupportedOperationException(); }
	public Collection<BannedPlayerEntry> getUserBanList() { throw new UnsupportedOperationException(); }
	public Collection<BannedIpEntry> getIpBanList() { throw new UnsupportedOperationException(); }
	public void addIpAddress(BannedIpEntry entry, ManagementConnectionId remote) { throw new UnsupportedOperationException(); }
	public void clearIpBanList(ManagementConnectionId remote) { throw new UnsupportedOperationException(); }
	public void removeIpAddress(String ipAddress, ManagementConnectionId remote) { throw new UnsupportedOperationException(); }
	public BanManagementHandlerImpl() {}
}
