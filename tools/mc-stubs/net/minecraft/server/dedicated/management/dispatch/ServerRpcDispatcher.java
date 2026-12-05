package net.minecraft.server.dedicated.management.dispatch;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.server.ServerMetadata;
import net.minecraft.server.dedicated.management.RpcKickReason;
import net.minecraft.server.dedicated.management.RpcPlayer;
import net.minecraft.server.dedicated.management.network.ManagementConnectionId;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.text.Text;
import java.util.List;
import java.util.Optional;

public class ServerRpcDispatcher {
	public static ServerRpcDispatcher.RpcStatus status(ManagementHandlerDispatcher dispatcher) { throw new UnsupportedOperationException(); }
	public static boolean save(ManagementHandlerDispatcher dispatcher, boolean flush, ManagementConnectionId remote) { throw new UnsupportedOperationException(); }
	public static boolean stop(ManagementHandlerDispatcher dispatcher, ManagementConnectionId remote) { throw new UnsupportedOperationException(); }
	public static boolean systemMessage(ManagementHandlerDispatcher dispatcher, ServerRpcDispatcher.RpcSystemMessage message, ManagementConnectionId remote) { throw new UnsupportedOperationException(); }
	public record RpcStatus(boolean started, List<RpcPlayer> players, ServerMetadata.Version version) {
		public static Codec<ServerRpcDispatcher.RpcStatus> CODEC;
		public static ServerRpcDispatcher.RpcStatus EMPTY;
	}
	public record RpcSystemMessage(RpcKickReason message, boolean overlay, Optional<List<RpcPlayer>> receivingPlayers) {
		public static Codec<ServerRpcDispatcher.RpcSystemMessage> CODEC;
	}
}
