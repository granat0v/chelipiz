package net.minecraft.server.dedicated.management.dispatch;

import com.google.common.net.InetAddresses;
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.server.BannedIpEntry;
import net.minecraft.server.dedicated.management.RpcPlayer;
import net.minecraft.server.dedicated.management.network.ManagementConnectionId;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.text.Text;
import net.minecraft.util.dynamic.Codecs;
import org.jspecify.annotations.Nullable;
import java.time.Instant;
import java.util.*;
import java.util.stream.Collectors;

public class IpBansRpcDispatcher {
	private static String DEFAULT_SOURCE;
	public static List<IpBansRpcDispatcher.IpBanData> get(ManagementHandlerDispatcher dispatcher) { throw new UnsupportedOperationException(); }
	public static List<IpBansRpcDispatcher.IpBanData> add(ManagementHandlerDispatcher dispatcher, List<IpBansRpcDispatcher.IncomingRpcIpBanData> entries, ManagementConnectionId remote) { throw new UnsupportedOperationException(); }
	private static List<ServerPlayerEntity> banIpFromRpcEntry(ManagementHandlerDispatcher dispatcher, IpBansRpcDispatcher.IncomingRpcIpBanData entry, ManagementConnectionId remote) { throw new UnsupportedOperationException(); }
	private static List<ServerPlayerEntity> banIp(ManagementHandlerDispatcher dispatcher, IpBansRpcDispatcher.IpBanInfo ipBanInfo, ManagementConnectionId remote) { throw new UnsupportedOperationException(); }
	public static List<IpBansRpcDispatcher.IpBanData> clearIpBans(ManagementHandlerDispatcher dispatcher, ManagementConnectionId remote) { throw new UnsupportedOperationException(); }
	public static List<IpBansRpcDispatcher.IpBanData> remove(ManagementHandlerDispatcher dispatcher, List<String> ipAddresses, ManagementConnectionId remote) { throw new UnsupportedOperationException(); }
	public static List<IpBansRpcDispatcher.IpBanData> set(ManagementHandlerDispatcher dispatcher, List<IpBansRpcDispatcher.IpBanData> entries, ManagementConnectionId remote) { throw new UnsupportedOperationException(); }
	public record IncomingRpcIpBanData(Optional<RpcPlayer> player, Optional<String> ipAddress, Optional<String> reason, Optional<String> source, Optional<Instant> expires) {
		public static MapCodec<IpBansRpcDispatcher.IncomingRpcIpBanData> CODEC;
		IpBansRpcDispatcher.IpBanInfo toIpBanInfoFromPlayer(ServerPlayerEntity player) { throw new UnsupportedOperationException(); }
		IpBansRpcDispatcher.IpBanInfo toIpBanInfoOrNull() { throw new UnsupportedOperationException(); }
	}
	public record IpBanData(String ipAddress, Optional<String> reason, Optional<String> source, Optional<Instant> expires) {
		public static MapCodec<IpBansRpcDispatcher.IpBanData> CODEC;
		private static IpBansRpcDispatcher.IpBanData fromIpBanInfo(IpBansRpcDispatcher.IpBanInfo ipBanInfo) { throw new UnsupportedOperationException(); }
		public static IpBansRpcDispatcher.IpBanData fromBannedIpEntry(BannedIpEntry bannedIpEntry) { throw new UnsupportedOperationException(); }
		private IpBansRpcDispatcher.IpBanInfo toIpBanInfo() { throw new UnsupportedOperationException(); }
	}
	record IpBanInfo(String ipAddress, String reason, String source, Optional<Instant> expires) {
		static IpBansRpcDispatcher.IpBanInfo fromBannedIpEntry(BannedIpEntry bannedIpEntry) { throw new UnsupportedOperationException(); }
		BannedIpEntry toBannedIpEntry() { throw new UnsupportedOperationException(); }
	}
}
