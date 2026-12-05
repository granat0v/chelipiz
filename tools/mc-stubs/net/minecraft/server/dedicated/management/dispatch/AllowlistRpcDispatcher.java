package net.minecraft.server.dedicated.management.dispatch;

import net.minecraft.server.PlayerConfigEntry;
import net.minecraft.server.ServerConfigEntry;
import net.minecraft.server.WhitelistEntry;
import net.minecraft.server.dedicated.management.RpcPlayer;
import net.minecraft.server.dedicated.management.network.ManagementConnectionId;
import net.minecraft.util.Util;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.concurrent.CompletableFuture;
import java.util.stream.Collectors;

public class AllowlistRpcDispatcher {
	public static List<RpcPlayer> get(ManagementHandlerDispatcher dispatcher) { throw new UnsupportedOperationException(); }
	public static List<RpcPlayer> add(ManagementHandlerDispatcher dispatcher, List<RpcPlayer> players, ManagementConnectionId remote) { throw new UnsupportedOperationException(); }
	public static List<RpcPlayer> clear(ManagementHandlerDispatcher dispatcher, ManagementConnectionId remote) { throw new UnsupportedOperationException(); }
	public static List<RpcPlayer> remove(ManagementHandlerDispatcher dispatcher, List<RpcPlayer> players, ManagementConnectionId remote) { throw new UnsupportedOperationException(); }
	public static List<RpcPlayer> set(ManagementHandlerDispatcher dispatcher, List<RpcPlayer> players, ManagementConnectionId remote) { throw new UnsupportedOperationException(); }
}
