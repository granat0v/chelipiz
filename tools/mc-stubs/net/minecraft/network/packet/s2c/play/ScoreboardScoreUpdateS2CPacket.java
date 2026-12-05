package net.minecraft.network.packet.s2c.play;

import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.network.listener.ClientPlayPacketListener;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.PacketType;
import net.minecraft.network.packet.PlayPackets;
import net.minecraft.scoreboard.number.NumberFormat;
import net.minecraft.scoreboard.number.NumberFormatTypes;
import net.minecraft.text.Text;
import net.minecraft.text.TextCodecs;
import java.util.Optional;

public record ScoreboardScoreUpdateS2CPacket(String scoreHolderName, String objectiveName, int score, Optional<Text> display, Optional<NumberFormat> numberFormat) implements Packet<ClientPlayPacketListener> {
	public static PacketCodec<RegistryByteBuf, ScoreboardScoreUpdateS2CPacket> CODEC;
	public PacketType<ScoreboardScoreUpdateS2CPacket> getPacketType() { throw new UnsupportedOperationException(); }
	public void apply(ClientPlayPacketListener clientPlayPacketListener) { throw new UnsupportedOperationException(); }
}
