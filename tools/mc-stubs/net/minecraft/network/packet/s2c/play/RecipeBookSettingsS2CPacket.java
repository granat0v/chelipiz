package net.minecraft.network.packet.s2c.play;

import net.minecraft.network.PacketByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.listener.ClientPlayPacketListener;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.PacketType;
import net.minecraft.network.packet.PlayPackets;
import net.minecraft.recipe.book.RecipeBookOptions;

public record RecipeBookSettingsS2CPacket(RecipeBookOptions bookSettings) implements Packet<ClientPlayPacketListener> {
	public static PacketCodec<PacketByteBuf, RecipeBookSettingsS2CPacket> CODEC;
	public PacketType<RecipeBookSettingsS2CPacket> getPacketType() { throw new UnsupportedOperationException(); }
	public void apply(ClientPlayPacketListener clientPlayPacketListener) { throw new UnsupportedOperationException(); }
}
