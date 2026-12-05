package net.minecraft.network.packet.s2c.play;

import com.google.common.base.MoreObjects;
import com.mojang.authlib.GameProfile;
import com.mojang.authlib.properties.PropertyMap;
import net.minecraft.entity.player.PlayerModelPart;
import net.minecraft.network.PacketByteBuf;
import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.network.encryption.PublicPlayerSession;
import net.minecraft.network.listener.ClientPlayPacketListener;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.PacketType;
import net.minecraft.network.packet.PlayPackets;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.text.Text;
import net.minecraft.text.TextCodecs;
import net.minecraft.util.Nullables;
import net.minecraft.world.GameMode;
import org.jspecify.annotations.Nullable;
import java.util.*;

public class PlayerListS2CPacket implements Packet<ClientPlayPacketListener> {
	public static PacketCodec<RegistryByteBuf, PlayerListS2CPacket> CODEC;
	private EnumSet<PlayerListS2CPacket.Action> actions;
	private List<PlayerListS2CPacket.Entry> entries;
	public PlayerListS2CPacket(EnumSet<PlayerListS2CPacket.Action> actions, Collection<ServerPlayerEntity> players) { throw new UnsupportedOperationException(); }
	public PlayerListS2CPacket(PlayerListS2CPacket.Action action, ServerPlayerEntity player) { throw new UnsupportedOperationException(); }
	public static PlayerListS2CPacket entryFromPlayer(Collection<ServerPlayerEntity> players) { throw new UnsupportedOperationException(); }
	public PlayerListS2CPacket(RegistryByteBuf buf) { throw new UnsupportedOperationException(); }
	private void write(RegistryByteBuf buf) { throw new UnsupportedOperationException(); }
	public PacketType<PlayerListS2CPacket> getPacketType() { throw new UnsupportedOperationException(); }
	public void apply(ClientPlayPacketListener clientPlayPacketListener) { throw new UnsupportedOperationException(); }
	public EnumSet<PlayerListS2CPacket.Action> getActions() { throw new UnsupportedOperationException(); }
	public List<PlayerListS2CPacket.Entry> getEntries() { throw new UnsupportedOperationException(); }
	public List<PlayerListS2CPacket.Entry> getPlayerAdditionEntries() { throw new UnsupportedOperationException(); }
	public String toString() { throw new UnsupportedOperationException(); }
	public enum Action {
		ADD_PLAYER, INITIALIZE_CHAT, UPDATE_GAME_MODE, UPDATE_LISTED, UPDATE_LATENCY, UPDATE_DISPLAY_NAME, UPDATE_LIST_ORDER, UPDATE_HAT;
		Action() {}
		public PlayerListS2CPacket.Action.Reader reader;
		public PlayerListS2CPacket.Action.Writer writer;
		Action(PlayerListS2CPacket.Action.Reader reader, PlayerListS2CPacket.Action.Writer writer) { throw new UnsupportedOperationException(); }
		public interface Reader {
			void read(PlayerListS2CPacket.Serialized serialized, RegistryByteBuf buf);
		}
		public interface Writer {
			void write(RegistryByteBuf buf, PlayerListS2CPacket.Entry entry);
		}
	}
	public record Entry(UUID profileId, GameProfile profile, boolean listed, int latency, GameMode gameMode, Text displayName, boolean showHat, int listOrder, PublicPlayerSession.Serialized chatSession) {
	}
	static class Serialized {
		public UUID profileId;
		public GameProfile gameProfile;
		public boolean listed;
		public int latency;
		public GameMode gameMode;
		public Text displayName;
		public boolean showHat;
		public int listOrder;
		public PublicPlayerSession.Serialized session;
		public Serialized(UUID profileId) { throw new UnsupportedOperationException(); }
		PlayerListS2CPacket.Entry toEntry() { throw new UnsupportedOperationException(); }
		public Serialized() {}
	}
	public PlayerListS2CPacket() {}
}
