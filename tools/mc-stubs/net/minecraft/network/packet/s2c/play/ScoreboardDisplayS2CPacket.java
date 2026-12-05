package net.minecraft.network.packet.s2c.play;

import net.minecraft.network.PacketByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.listener.ClientPlayPacketListener;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.PacketType;
import net.minecraft.network.packet.PlayPackets;
import net.minecraft.scoreboard.ScoreboardDisplaySlot;
import net.minecraft.scoreboard.ScoreboardObjective;
import org.jspecify.annotations.Nullable;
import java.util.Objects;

public class ScoreboardDisplayS2CPacket implements Packet<ClientPlayPacketListener> {
	public static PacketCodec<PacketByteBuf, ScoreboardDisplayS2CPacket> CODEC;
	private ScoreboardDisplaySlot slot;
	private String name;
	public ScoreboardDisplayS2CPacket(ScoreboardDisplaySlot slot, ScoreboardObjective objective) { throw new UnsupportedOperationException(); }
	public ScoreboardDisplayS2CPacket(PacketByteBuf buf) { throw new UnsupportedOperationException(); }
	private void write(PacketByteBuf buf) { throw new UnsupportedOperationException(); }
	public PacketType<ScoreboardDisplayS2CPacket> getPacketType() { throw new UnsupportedOperationException(); }
	public void apply(ClientPlayPacketListener clientPlayPacketListener) { throw new UnsupportedOperationException(); }
	public ScoreboardDisplaySlot getSlot() { throw new UnsupportedOperationException(); }
	public String getName() { throw new UnsupportedOperationException(); }
	public ScoreboardDisplayS2CPacket() {}
}
