package net.minecraft.network.packet.s2c.play;

import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.listener.ClientPlayPacketListener;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.PacketType;
import net.minecraft.network.packet.PlayPackets;
import net.minecraft.scoreboard.ScoreboardCriterion;
import net.minecraft.scoreboard.ScoreboardObjective;
import net.minecraft.scoreboard.number.NumberFormat;
import net.minecraft.scoreboard.number.NumberFormatTypes;
import net.minecraft.screen.ScreenTexts;
import net.minecraft.text.Text;
import net.minecraft.text.TextCodecs;
import java.util.Optional;

public class ScoreboardObjectiveUpdateS2CPacket implements Packet<ClientPlayPacketListener> {
	public static PacketCodec<RegistryByteBuf, ScoreboardObjectiveUpdateS2CPacket> CODEC;
	public static int ADD_MODE;
	public static int REMOVE_MODE;
	public static int UPDATE_MODE;
	private String name;
	private Text displayName;
	private ScoreboardCriterion.RenderType type;
	private Optional<NumberFormat> numberFormat;
	private int mode;
	public ScoreboardObjectiveUpdateS2CPacket(ScoreboardObjective objective, int mode) { throw new UnsupportedOperationException(); }
	public ScoreboardObjectiveUpdateS2CPacket(RegistryByteBuf buf) { throw new UnsupportedOperationException(); }
	private void write(RegistryByteBuf buf) { throw new UnsupportedOperationException(); }
	public PacketType<ScoreboardObjectiveUpdateS2CPacket> getPacketType() { throw new UnsupportedOperationException(); }
	public void apply(ClientPlayPacketListener clientPlayPacketListener) { throw new UnsupportedOperationException(); }
	public String getName() { throw new UnsupportedOperationException(); }
	public Text getDisplayName() { throw new UnsupportedOperationException(); }
	public int getMode() { throw new UnsupportedOperationException(); }
	public ScoreboardCriterion.RenderType getType() { throw new UnsupportedOperationException(); }
	public Optional<NumberFormat> getNumberFormat() { throw new UnsupportedOperationException(); }
	public ScoreboardObjectiveUpdateS2CPacket() {}
}
