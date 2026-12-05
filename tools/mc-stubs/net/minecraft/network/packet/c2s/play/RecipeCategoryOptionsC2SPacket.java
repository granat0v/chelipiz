package net.minecraft.network.packet.c2s.play;

import net.minecraft.network.PacketByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.listener.ServerPlayPacketListener;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.PacketType;
import net.minecraft.network.packet.PlayPackets;
import net.minecraft.recipe.book.RecipeBookType;

public class RecipeCategoryOptionsC2SPacket implements Packet<ServerPlayPacketListener> {
	public static PacketCodec<PacketByteBuf, RecipeCategoryOptionsC2SPacket> CODEC;
	private RecipeBookType category;
	private boolean guiOpen;
	private boolean filteringCraftable;
	public RecipeCategoryOptionsC2SPacket(RecipeBookType category, boolean guiOpen, boolean filteringCraftable) { throw new UnsupportedOperationException(); }
	public RecipeCategoryOptionsC2SPacket(PacketByteBuf buf) { throw new UnsupportedOperationException(); }
	private void write(PacketByteBuf buf) { throw new UnsupportedOperationException(); }
	public PacketType<RecipeCategoryOptionsC2SPacket> getPacketType() { throw new UnsupportedOperationException(); }
	public void apply(ServerPlayPacketListener serverPlayPacketListener) { throw new UnsupportedOperationException(); }
	public RecipeBookType getCategory() { throw new UnsupportedOperationException(); }
	public boolean isGuiOpen() { throw new UnsupportedOperationException(); }
	public boolean isFilteringCraftable() { throw new UnsupportedOperationException(); }
	public RecipeCategoryOptionsC2SPacket() {}
}
