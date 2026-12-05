package net.minecraft.advancement;

import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.util.Identifier;
import java.util.List;

public record AdvancementEntry(Identifier id, Advancement value) {
	public static PacketCodec<RegistryByteBuf, AdvancementEntry> PACKET_CODEC;
	public static PacketCodec<RegistryByteBuf, List<AdvancementEntry>> LIST_PACKET_CODEC;
	public boolean equals(Object o) { throw new UnsupportedOperationException(); }
	public int hashCode() { throw new UnsupportedOperationException(); }
	public String toString() { throw new UnsupportedOperationException(); }
}
