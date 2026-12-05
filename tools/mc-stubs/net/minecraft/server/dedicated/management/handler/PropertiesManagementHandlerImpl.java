package net.minecraft.server.dedicated.management.handler;

import net.minecraft.command.permission.LeveledPermissionPredicate;
import net.minecraft.server.dedicated.MinecraftDedicatedServer;
import net.minecraft.server.dedicated.management.ManagementLogger;
import net.minecraft.server.dedicated.management.network.ManagementConnectionId;
import net.minecraft.world.Difficulty;
import net.minecraft.world.GameMode;

public class PropertiesManagementHandlerImpl implements PropertiesManagementHandler {
	private MinecraftDedicatedServer server;
	private ManagementLogger logger;
	public PropertiesManagementHandlerImpl(MinecraftDedicatedServer server, ManagementLogger logger) { throw new UnsupportedOperationException(); }
	public boolean getAutosave() { throw new UnsupportedOperationException(); }
	public boolean setAutosave(boolean autosaveEnabled, ManagementConnectionId remote) { throw new UnsupportedOperationException(); }
	public Difficulty getDifficulty() { throw new UnsupportedOperationException(); }
	public Difficulty setDifficulty(Difficulty difficulty, ManagementConnectionId remote) { throw new UnsupportedOperationException(); }
	public boolean getEnforceAllowlist() { throw new UnsupportedOperationException(); }
	public boolean setEnforceAllowlist(boolean enforceAllowlist, ManagementConnectionId remote) { throw new UnsupportedOperationException(); }
	public boolean getUseAllowlist() { throw new UnsupportedOperationException(); }
	public boolean setUseAllowlist(boolean useAllowlist, ManagementConnectionId remote) { throw new UnsupportedOperationException(); }
	public int getMaxPlayers() { throw new UnsupportedOperationException(); }
	public int setMaxPlayers(int maxPlayers, ManagementConnectionId remote) { throw new UnsupportedOperationException(); }
	public int getPauseWhenEmptySeconds() { throw new UnsupportedOperationException(); }
	public int setPauseWhenEmptySeconds(int pauseWhenEmptySeconds, ManagementConnectionId remote) { throw new UnsupportedOperationException(); }
	public int getPlayerIdleTimeout() { throw new UnsupportedOperationException(); }
	public int setPlayerIdleTimeout(int playerIdleTimeout, ManagementConnectionId remote) { throw new UnsupportedOperationException(); }
	public boolean getAllowFlight() { throw new UnsupportedOperationException(); }
	public boolean setAllowFlight(boolean allowFlight, ManagementConnectionId remote) { throw new UnsupportedOperationException(); }
	public int getSpawnProtectionRadius() { throw new UnsupportedOperationException(); }
	public int setSpawnProtectionRadius(int spawnProtectionRadius, ManagementConnectionId remote) { throw new UnsupportedOperationException(); }
	public String getMotd() { throw new UnsupportedOperationException(); }
	public String setMotd(String motd, ManagementConnectionId remote) { throw new UnsupportedOperationException(); }
	public boolean getForceGameMode() { throw new UnsupportedOperationException(); }
	public boolean setForceGameMode(boolean forceGameMode, ManagementConnectionId remote) { throw new UnsupportedOperationException(); }
	public GameMode getGameMode() { throw new UnsupportedOperationException(); }
	public GameMode setGameMode(GameMode gameMode, ManagementConnectionId remote) { throw new UnsupportedOperationException(); }
	public int getViewDistance() { throw new UnsupportedOperationException(); }
	public int setViewDistance(int viewDistance, ManagementConnectionId remote) { throw new UnsupportedOperationException(); }
	public int getSimulationDistance() { throw new UnsupportedOperationException(); }
	public int setSimulationDistance(int simulationDistance, ManagementConnectionId remote) { throw new UnsupportedOperationException(); }
	public boolean getAcceptTransfers() { throw new UnsupportedOperationException(); }
	public boolean setAcceptTransfers(boolean acceptTransfers, ManagementConnectionId remote) { throw new UnsupportedOperationException(); }
	public int getStatusHeartbeatInterval() { throw new UnsupportedOperationException(); }
	public int setStatusHeartbeatInterval(int statusHeartbeatInterval, ManagementConnectionId remote) { throw new UnsupportedOperationException(); }
	public LeveledPermissionPredicate getOperatorUserPermissionLevel() { throw new UnsupportedOperationException(); }
	public LeveledPermissionPredicate setOperatorUserPermissionLevel(LeveledPermissionPredicate operatorUserPermissionLevel, ManagementConnectionId remote) { throw new UnsupportedOperationException(); }
	public boolean getHideOnlinePlayers() { throw new UnsupportedOperationException(); }
	public boolean setHideOnlinePlayers(boolean hideOnlinePlayers, ManagementConnectionId remote) { throw new UnsupportedOperationException(); }
	public boolean getStatusReplies() { throw new UnsupportedOperationException(); }
	public boolean setStatusReplies(boolean repliesToStatus, ManagementConnectionId remote) { throw new UnsupportedOperationException(); }
	public int getEntityBroadcastRange() { throw new UnsupportedOperationException(); }
	public int setEntityBroadcastRange(int entityBroadcastRange, ManagementConnectionId remote) { throw new UnsupportedOperationException(); }
	public PropertiesManagementHandlerImpl() {}
}
