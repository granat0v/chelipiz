package net.minecraft.server.dedicated.management;

import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.server.dedicated.management.dispatch.*;
import net.minecraft.server.dedicated.management.schema.RpcSchema;

public class OutgoingRpcMethods {
	public static RegistryEntry.Reference<OutgoingRpcMethod<Void, Void>> SERVER_STARTED;
	public static RegistryEntry.Reference<OutgoingRpcMethod<Void, Void>> SERVER_STOPPING;
	public static RegistryEntry.Reference<OutgoingRpcMethod<Void, Void>> SERVER_SAVING;
	public static RegistryEntry.Reference<OutgoingRpcMethod<Void, Void>> SERVER_SAVED;
	public static RegistryEntry.Reference<OutgoingRpcMethod<Void, Void>> SERVER_ACTIVITY;
	public static RegistryEntry.Reference<OutgoingRpcMethod<RpcPlayer, Void>> PLAYER_JOINED;
	public static RegistryEntry.Reference<OutgoingRpcMethod<RpcPlayer, Void>> PLAYER_LEFT;
	public static RegistryEntry.Reference<OutgoingRpcMethod<OperatorsRpcDispatcher.RpcEntry, Void>> OPERATOR_ADDED;
	public static RegistryEntry.Reference<OutgoingRpcMethod<OperatorsRpcDispatcher.RpcEntry, Void>> OPERATOR_REMOVED;
	public static RegistryEntry.Reference<OutgoingRpcMethod<RpcPlayer, Void>> ALLOWLIST_ADDED;
	public static RegistryEntry.Reference<OutgoingRpcMethod<RpcPlayer, Void>> ALLOWLIST_REMOVED;
	public static RegistryEntry.Reference<OutgoingRpcMethod<IpBansRpcDispatcher.IpBanData, Void>> IP_BAN_ADDED;
	public static RegistryEntry.Reference<OutgoingRpcMethod<String, Void>> IP_BAN_REMOVED;
	public static RegistryEntry.Reference<OutgoingRpcMethod<PlayerBansRpcDispatcher.RpcEntry, Void>> BAN_ADDED;
	public static RegistryEntry.Reference<OutgoingRpcMethod<RpcPlayer, Void>> BAN_REMOVED;
	public static RegistryEntry.Reference<OutgoingRpcMethod<GameRuleRpcDispatcher.RuleEntry<?>, Void>> GAMERULE_UPDATED;
	public static RegistryEntry.Reference<OutgoingRpcMethod<ServerRpcDispatcher.RpcStatus, Void>> SERVER_STATUS_HEARTBEAT;
}
