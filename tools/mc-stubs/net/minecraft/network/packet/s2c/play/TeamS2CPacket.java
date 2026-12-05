package net.minecraft.network.packet.s2c.play;

import com.google.common.collect.ImmutableList;
import net.minecraft.network.PacketByteBuf;
import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.listener.ClientPlayPacketListener;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.PacketType;
import net.minecraft.network.packet.PlayPackets;
import net.minecraft.scoreboard.AbstractTeam;
import net.minecraft.scoreboard.Team;
import net.minecraft.text.Text;
import net.minecraft.text.TextCodecs;
import net.minecraft.util.Formatting;
import org.jspecify.annotations.Nullable;
import java.util.Collection;
import java.util.Optional;

public class TeamS2CPacket implements Packet<ClientPlayPacketListener> {
	public static PacketCodec<RegistryByteBuf, TeamS2CPacket> CODEC;
	private static int ADD;
	private static int REMOVE;
	private static int UPDATE;
	private static int ADD_PLAYERS;
	private static int REMOVE_PLAYERS;
	private static int FIRST_MAX_VISIBILITY_OR_COLLISION_RULE_LENGTH;
	private static int SECOND_MAX_VISIBILITY_OR_COLLISION_RULE_LENGTH;
	private int packetType;
	private String teamName;
	private Collection<String> playerNames;
	private Optional<TeamS2CPacket.SerializableTeam> team;
	public TeamS2CPacket(String teamName, int packetType, Optional<TeamS2CPacket.SerializableTeam> team, Collection<String> playerNames) { throw new UnsupportedOperationException(); }
	public static TeamS2CPacket updateTeam(Team team, boolean updatePlayers) { throw new UnsupportedOperationException(); }
	public static TeamS2CPacket updateRemovedTeam(Team team) { throw new UnsupportedOperationException(); }
	public static TeamS2CPacket changePlayerTeam(Team team, String playerName, TeamS2CPacket.Operation operation) { throw new UnsupportedOperationException(); }
	public TeamS2CPacket(RegistryByteBuf buf) { throw new UnsupportedOperationException(); }
	private void write(RegistryByteBuf buf) { throw new UnsupportedOperationException(); }
	private static boolean containsPlayers(int packetType) { throw new UnsupportedOperationException(); }
	private static boolean containsTeamInfo(int packetType) { throw new UnsupportedOperationException(); }
	public TeamS2CPacket.Operation getPlayerListOperation() { throw new UnsupportedOperationException(); }
	public TeamS2CPacket.Operation getTeamOperation() { throw new UnsupportedOperationException(); }
	public PacketType<TeamS2CPacket> getPacketType() { throw new UnsupportedOperationException(); }
	public void apply(ClientPlayPacketListener clientPlayPacketListener) { throw new UnsupportedOperationException(); }
	public String getTeamName() { throw new UnsupportedOperationException(); }
	public Collection<String> getPlayerNames() { throw new UnsupportedOperationException(); }
	public Optional<TeamS2CPacket.SerializableTeam> getTeam() { throw new UnsupportedOperationException(); }
	public static enum Operation {
		ADD, REMOVE;
	}
	public static class SerializableTeam {
		private Text displayName;
		private Text prefix;
		private Text suffix;
		private AbstractTeam.VisibilityRule nameTagVisibilityRule;
		private AbstractTeam.CollisionRule collisionRule;
		private Formatting color;
		private int friendlyFlags;
		public SerializableTeam(Team team) { throw new UnsupportedOperationException(); }
		public SerializableTeam(RegistryByteBuf buf) { throw new UnsupportedOperationException(); }
		public Text getDisplayName() { throw new UnsupportedOperationException(); }
		public int getFriendlyFlagsBitwise() { throw new UnsupportedOperationException(); }
		public Formatting getColor() { throw new UnsupportedOperationException(); }
		public AbstractTeam.VisibilityRule getNameTagVisibilityRule() { throw new UnsupportedOperationException(); }
		public AbstractTeam.CollisionRule getCollisionRule() { throw new UnsupportedOperationException(); }
		public Text getPrefix() { throw new UnsupportedOperationException(); }
		public Text getSuffix() { throw new UnsupportedOperationException(); }
		public void write(RegistryByteBuf buf) { throw new UnsupportedOperationException(); }
		public SerializableTeam() {}
	}
	public TeamS2CPacket() {}
}
