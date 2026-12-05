package net.minecraft.item.map;

import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.text.Text;
import net.minecraft.text.TextCodecs;
import net.minecraft.util.Identifier;
import java.util.Optional;

public record MapDecoration(RegistryEntry<MapDecorationType> type, byte x, byte z, byte rotation, Optional<Text> name) {
	public static PacketCodec<RegistryByteBuf, MapDecoration> CODEC;
	public Identifier getAssetId() { throw new UnsupportedOperationException(); }
	public boolean isAlwaysRendered() { throw new UnsupportedOperationException(); }
}
