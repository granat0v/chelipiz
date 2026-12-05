package net.minecraft.network.packet;

import net.minecraft.network.NetworkSide;
import net.minecraft.util.Identifier;

public record PacketType<T>(NetworkSide side, Identifier id) {
	public String toString() { throw new UnsupportedOperationException(); }
}
