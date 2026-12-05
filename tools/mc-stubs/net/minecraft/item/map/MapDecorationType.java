package net.minecraft.item.map;

import com.mojang.serialization.Codec;
import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.registry.Registries;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.util.Identifier;

public record MapDecorationType(Identifier assetId, boolean showOnItemFrame, int mapColor, boolean explorationMapElement, boolean trackCount) {
	public static int NO_MAP_COLOR;
	public static Codec<RegistryEntry<MapDecorationType>> CODEC;
	public static PacketCodec<RegistryByteBuf, RegistryEntry<MapDecorationType>> PACKET_CODEC;
	public boolean hasMapColor() { throw new UnsupportedOperationException(); }
}
