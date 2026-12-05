package net.minecraft.server.dedicated.management.handler;

import net.minecraft.command.permission.LeveledPermissionPredicate;
import net.minecraft.command.permission.PermissionLevel;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.OperatorEntry;
import net.minecraft.server.PlayerConfigEntry;
import net.minecraft.server.dedicated.management.ManagementLogger;
import net.minecraft.server.dedicated.management.network.ManagementConnectionId;
import java.util.Collection;
import java.util.Optional;

public class OperatorManagementHandlerImpl implements OperatorManagementHandler {
	private MinecraftServer server;
	private ManagementLogger logger;
	public OperatorManagementHandlerImpl(MinecraftServer server, ManagementLogger logger) { throw new UnsupportedOperationException(); }
	public Collection<OperatorEntry> getOperators() { throw new UnsupportedOperationException(); }
	public void addToOperators(PlayerConfigEntry player, Optional<PermissionLevel> permissionLevel, Optional<Boolean> canBypassPlayerLimit, ManagementConnectionId remote) { throw new UnsupportedOperationException(); }
	public void addToOperators(PlayerConfigEntry player, ManagementConnectionId remote) { throw new UnsupportedOperationException(); }
	public void removeFromOperators(PlayerConfigEntry player, ManagementConnectionId remote) { throw new UnsupportedOperationException(); }
	public void clearOperators(ManagementConnectionId remote) { throw new UnsupportedOperationException(); }
	public OperatorManagementHandlerImpl() {}
}
