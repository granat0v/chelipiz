package net.minecraft.network.packet.s2c.play;

import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.network.listener.ClientPlayPacketListener;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.PacketType;
import net.minecraft.network.packet.PlayPackets;
import net.minecraft.recipe.display.RecipeDisplay;

public record CraftFailedResponseS2CPacket(int syncId, RecipeDisplay recipeDisplay) implements Packet<ClientPlayPacketListener> {
	public static PacketCodec<RegistryByteBuf, CraftFailedResponseS2CPacket> CODEC;
	public PacketType<CraftFailedResponseS2CPacket> getPacketType() { throw new UnsupportedOperationException(); }
	public void apply(ClientPlayPacketListener clientPlayPacketListener) { throw new UnsupportedOperationException(); }
}
