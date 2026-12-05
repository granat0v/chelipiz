package net.minecraft.server.dedicated.management.handler;

import net.minecraft.server.PlayerConfigEntry;
import net.minecraft.server.WhitelistEntry;
import net.minecraft.server.dedicated.MinecraftDedicatedServer;
import net.minecraft.server.dedicated.management.ManagementLogger;
import net.minecraft.server.dedicated.management.network.ManagementConnectionId;
import java.util.Collection;

public class AllowlistManagementHandlerImpl implements AllowlistManagementHandler {
	private MinecraftDedicatedServer server;
	private ManagementLogger logger;
	public AllowlistManagementHandlerImpl(MinecraftDedicatedServer server, ManagementLogger logger) { throw new UnsupportedOperationException(); }
	public Collection<WhitelistEntry> getAllowlist() { throw new UnsupportedOperationException(); }
	public boolean add(WhitelistEntry player, ManagementConnectionId remote) { throw new UnsupportedOperationException(); }
	public void clear(ManagementConnectionId remote) { throw new UnsupportedOperationException(); }
	public void remove(PlayerConfigEntry player, ManagementConnectionId remote) { throw new UnsupportedOperationException(); }
	public void kickUnlisted(ManagementConnectionId remote) { throw new UnsupportedOperationException(); }
	public AllowlistManagementHandlerImpl() {}
}
