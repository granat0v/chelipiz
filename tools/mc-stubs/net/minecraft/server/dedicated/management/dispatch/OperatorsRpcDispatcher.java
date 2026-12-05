package net.minecraft.server.dedicated.management.dispatch;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.command.permission.PermissionLevel;
import net.minecraft.server.OperatorEntry;
import net.minecraft.server.PlayerConfigEntry;
import net.minecraft.server.dedicated.management.RpcPlayer;
import net.minecraft.server.dedicated.management.network.ManagementConnectionId;
import net.minecraft.util.Util;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.concurrent.CompletableFuture;
import java.util.stream.Collectors;

public class OperatorsRpcDispatcher {
	public static List<OperatorsRpcDispatcher.RpcEntry> get(ManagementHandlerDispatcher dispatcher) { throw new UnsupportedOperationException(); }
	public static List<OperatorsRpcDispatcher.RpcEntry> clear(ManagementHandlerDispatcher dispatcher, ManagementConnectionId remote) { throw new UnsupportedOperationException(); }
	public static List<OperatorsRpcDispatcher.RpcEntry> remove(ManagementHandlerDispatcher dispatcher, List<RpcPlayer> players, ManagementConnectionId remote) { throw new UnsupportedOperationException(); }
	public static List<OperatorsRpcDispatcher.RpcEntry> add(ManagementHandlerDispatcher dispatcher, List<OperatorsRpcDispatcher.RpcEntry> operators, ManagementConnectionId remote) { throw new UnsupportedOperationException(); }
	public static List<OperatorsRpcDispatcher.RpcEntry> set(ManagementHandlerDispatcher dispatcher, List<OperatorsRpcDispatcher.RpcEntry> operators, ManagementConnectionId remote) { throw new UnsupportedOperationException(); }
	record ConfigEntry(PlayerConfigEntry user, Optional<PermissionLevel> permissionLevel, Optional<Boolean> bypassesPlayerLimit) {
	}
	public record RpcEntry(RpcPlayer player, Optional<PermissionLevel> permissionLevel, Optional<Boolean> bypassesPlayerLimit) {
		public static MapCodec<OperatorsRpcDispatcher.RpcEntry> CODEC;
		public static OperatorsRpcDispatcher.RpcEntry of(OperatorEntry operator) { throw new UnsupportedOperationException(); }
	}
}
