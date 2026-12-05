package net.minecraft.network.packet.s2c.play;

import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.network.listener.ClientPlayPacketListener;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.PacketType;
import net.minecraft.network.packet.PlayPackets;
import net.minecraft.text.Text;
import net.minecraft.text.TextCodecs;
import net.minecraft.util.math.Vec3i;
import java.util.Optional;

public record TestInstanceBlockStatusS2CPacket(Text status, Optional<Vec3i> size) implements Packet<ClientPlayPacketListener> {
	public static PacketCodec<RegistryByteBuf, TestInstanceBlockStatusS2CPacket> CODEC;
	public PacketType<TestInstanceBlockStatusS2CPacket> getPacketType() { throw new UnsupportedOperationException(); }
	public void apply(ClientPlayPacketListener clientPlayPacketListener) { throw new UnsupportedOperationException(); }
}
