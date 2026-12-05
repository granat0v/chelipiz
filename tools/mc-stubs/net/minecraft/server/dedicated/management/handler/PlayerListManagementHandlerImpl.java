package net.minecraft.server.dedicated.management.handler;

import net.minecraft.server.PlayerConfigEntry;
import net.minecraft.server.dedicated.MinecraftDedicatedServer;
import net.minecraft.server.dedicated.management.ManagementLogger;
import net.minecraft.server.dedicated.management.network.ManagementConnectionId;
import net.minecraft.server.network.ServerPlayerEntity;
import org.jspecify.annotations.Nullable;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public class PlayerListManagementHandlerImpl implements PlayerListManagementHandler {
	private ManagementLogger logger;
	private MinecraftDedicatedServer server;
	public PlayerListManagementHandlerImpl(MinecraftDedicatedServer server, ManagementLogger logger) { throw new UnsupportedOperationException(); }
	public List<ServerPlayerEntity> getPlayerList() { throw new UnsupportedOperationException(); }
	public ServerPlayerEntity getPlayer(UUID uuid) { throw new UnsupportedOperationException(); }
	public Optional<PlayerConfigEntry> findByName(String name) { throw new UnsupportedOperationException(); }
	public Optional<PlayerConfigEntry> fetchPlayer(UUID uuid) { throw new UnsupportedOperationException(); }
	public Optional<PlayerConfigEntry> getByUuid(UUID uuid) { throw new UnsupportedOperationException(); }
	public Optional<ServerPlayerEntity> getPlayer(Optional<UUID> uuid, Optional<String> name) { throw new UnsupportedOperationException(); }
	public List<ServerPlayerEntity> getPlayersByIpAddress(String ipAddress) { throw new UnsupportedOperationException(); }
	public void removePlayer(ServerPlayerEntity player, ManagementConnectionId remote) { throw new UnsupportedOperationException(); }
	public ServerPlayerEntity getPlayer(String name) { throw new UnsupportedOperationException(); }
	public PlayerListManagementHandlerImpl() {}
}
