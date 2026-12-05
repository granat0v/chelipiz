package net.minecraft.server.dedicated.management;

import net.minecraft.registry.Registry;
import net.minecraft.server.dedicated.management.dispatch.*;
import net.minecraft.server.dedicated.management.network.ManagementConnectionId;
import net.minecraft.server.dedicated.management.schema.RpcSchema;

public class IncomingRpcMethods {
	public static IncomingRpcMethod<?, ?> registerAndGetDefault(Registry<IncomingRpcMethod<?, ?>> registry) { throw new UnsupportedOperationException(); }
	private static void registerAllowlist(Registry<IncomingRpcMethod<?, ?>> registry) { throw new UnsupportedOperationException(); }
	private static void registerBans(Registry<IncomingRpcMethod<?, ?>> registry) { throw new UnsupportedOperationException(); }
	private static void registerIpBans(Registry<IncomingRpcMethod<?, ?>> registry) { throw new UnsupportedOperationException(); }
	private static void registerPlayers(Registry<IncomingRpcMethod<?, ?>> registry) { throw new UnsupportedOperationException(); }
	private static void registerOperators(Registry<IncomingRpcMethod<?, ?>> registry) { throw new UnsupportedOperationException(); }
	private static void registerServer(Registry<IncomingRpcMethod<?, ?>> registry) { throw new UnsupportedOperationException(); }
	private static void registerProperties(Registry<IncomingRpcMethod<?, ?>> registry) { throw new UnsupportedOperationException(); }
	private static void registerGameRule(Registry<IncomingRpcMethod<?, ?>> registry) { throw new UnsupportedOperationException(); }
	private static GameRuleRpcDispatcher.RuleEntry<?> updateGameRule(ManagementHandlerDispatcher dispatcher, GameRuleRpcDispatcher.RuleEntry<?> rule, ManagementConnectionId remote) { throw new UnsupportedOperationException(); }
}
