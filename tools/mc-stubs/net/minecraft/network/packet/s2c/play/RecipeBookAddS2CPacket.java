package net.minecraft.network.packet.s2c.play;

import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.network.listener.ClientPlayPacketListener;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.PacketType;
import net.minecraft.network.packet.PlayPackets;
import net.minecraft.recipe.RecipeDisplayEntry;
import java.util.List;

public record RecipeBookAddS2CPacket(List<RecipeBookAddS2CPacket.Entry> entries, boolean replace) implements Packet<ClientPlayPacketListener> {
	public static PacketCodec<RegistryByteBuf, RecipeBookAddS2CPacket> CODEC;
	public PacketType<RecipeBookAddS2CPacket> getPacketType() { throw new UnsupportedOperationException(); }
	public void apply(ClientPlayPacketListener clientPlayPacketListener) { throw new UnsupportedOperationException(); }
	public record Entry(RecipeDisplayEntry contents, byte flags) {
		public static byte SHOW_NOTIFICATION;
		public static byte HIGHLIGHTED;
		public static PacketCodec<RegistryByteBuf, RecipeBookAddS2CPacket.Entry> PACKET_CODEC;
		public boolean shouldShowNotification() { throw new UnsupportedOperationException(); }
		public boolean isHighlighted() { throw new UnsupportedOperationException(); }
	}
}
