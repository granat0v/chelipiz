package net.minecraft.server.dedicated.management.dispatch;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.server.dedicated.management.RpcKickReason;
import net.minecraft.server.dedicated.management.RpcPlayer;
import net.minecraft.server.dedicated.management.network.ManagementConnectionId;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.text.Text;
import org.jspecify.annotations.Nullable;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class PlayersRpcDispatcher {
	private static Text DEFAULT_KICK_REASON;
	public static List<RpcPlayer> get(ManagementHandlerDispatcher dispatcher) { throw new UnsupportedOperationException(); }
	public static List<RpcPlayer> kick(ManagementHandlerDispatcher dispatcher, List<PlayersRpcDispatcher.RpcEntry> list, ManagementConnectionId remote) { throw new UnsupportedOperationException(); }
	private static ServerPlayerEntity getPlayer(ManagementHandlerDispatcher dispatcher, RpcPlayer player) { throw new UnsupportedOperationException(); }
	public record RpcEntry(RpcPlayer player, Optional<RpcKickReason> message) {
		public static MapCodec<PlayersRpcDispatcher.RpcEntry> CODEC;
	}
}
