package net.minecraft.server.dedicated.management.handler;

import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.server.dedicated.MinecraftDedicatedServer;
import net.minecraft.server.dedicated.management.ManagementLogger;
import net.minecraft.server.dedicated.management.network.ManagementConnectionId;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.text.Text;
import java.util.Collection;
import java.util.List;

public class ServerManagementHandlerImpl implements ServerManagementHandler {
	private MinecraftDedicatedServer server;
	private ManagementLogger logger;
	public ServerManagementHandlerImpl(MinecraftDedicatedServer server, ManagementLogger logger) { throw new UnsupportedOperationException(); }
	public boolean isLoading() { throw new UnsupportedOperationException(); }
	public boolean save(boolean suppressLogs, boolean flush, boolean force, ManagementConnectionId remote) { throw new UnsupportedOperationException(); }
	public void stop(boolean waitForShutdown, ManagementConnectionId remote) { throw new UnsupportedOperationException(); }
	public void broadcastMessage(Text message, ManagementConnectionId remote) { throw new UnsupportedOperationException(); }
	public void sendMessageTo(Text message, boolean overlay, Collection<ServerPlayerEntity> players, ManagementConnectionId remote) { throw new UnsupportedOperationException(); }
	public void broadcastMessage(Text message, boolean overlay, ManagementConnectionId remote) { throw new UnsupportedOperationException(); }
	public ServerManagementHandlerImpl() {}
}
