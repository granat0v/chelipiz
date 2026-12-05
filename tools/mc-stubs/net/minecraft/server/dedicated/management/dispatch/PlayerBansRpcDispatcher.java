package net.minecraft.server.dedicated.management.dispatch;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.server.BannedPlayerEntry;
import net.minecraft.server.PlayerConfigEntry;
import net.minecraft.server.dedicated.management.RpcPlayer;
import net.minecraft.server.dedicated.management.network.ManagementConnectionId;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.text.Text;
import net.minecraft.util.Util;
import net.minecraft.util.dynamic.Codecs;
import org.jspecify.annotations.Nullable;
import java.time.Instant;
import java.util.*;
import java.util.concurrent.CompletableFuture;
import java.util.stream.Collectors;

public class PlayerBansRpcDispatcher {
	private static String DEFAULT_SOURCE;
	public static List<PlayerBansRpcDispatcher.RpcEntry> get(ManagementHandlerDispatcher dispatcher) { throw new UnsupportedOperationException(); }
	public static List<PlayerBansRpcDispatcher.RpcEntry> add(ManagementHandlerDispatcher dispatcher, List<PlayerBansRpcDispatcher.RpcEntry> players, ManagementConnectionId remote) { throw new UnsupportedOperationException(); }
	public static List<PlayerBansRpcDispatcher.RpcEntry> clear(ManagementHandlerDispatcher dispatcher, ManagementConnectionId remote) { throw new UnsupportedOperationException(); }
	public static List<PlayerBansRpcDispatcher.RpcEntry> remove(ManagementHandlerDispatcher dispatcher, List<RpcPlayer> players, ManagementConnectionId remote) { throw new UnsupportedOperationException(); }
	public static List<PlayerBansRpcDispatcher.RpcEntry> set(ManagementHandlerDispatcher dispatcher, List<PlayerBansRpcDispatcher.RpcEntry> players, ManagementConnectionId remote) { throw new UnsupportedOperationException(); }
	record ConfigEntry(PlayerConfigEntry player, String reason, String source, Optional<Instant> expires) {
		static PlayerBansRpcDispatcher.ConfigEntry of(BannedPlayerEntry entry) { throw new UnsupportedOperationException(); }
		BannedPlayerEntry toBannedPlayerEntry() { throw new UnsupportedOperationException(); }
	}
	public record RpcEntry(RpcPlayer player, Optional<String> reason, Optional<String> source, Optional<Instant> expires) {
		public static MapCodec<PlayerBansRpcDispatcher.RpcEntry> CODEC;
		private static PlayerBansRpcDispatcher.RpcEntry of(PlayerBansRpcDispatcher.ConfigEntry entry) { throw new UnsupportedOperationException(); }
		public static PlayerBansRpcDispatcher.RpcEntry of(BannedPlayerEntry entry) { throw new UnsupportedOperationException(); }
		private PlayerBansRpcDispatcher.ConfigEntry toConfigEntry(PlayerConfigEntry player) { throw new UnsupportedOperationException(); }
	}
}
