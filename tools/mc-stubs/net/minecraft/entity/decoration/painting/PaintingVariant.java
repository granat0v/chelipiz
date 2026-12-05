package net.minecraft.entity.decoration.painting;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.registry.entry.RegistryFixedCodec;
import net.minecraft.text.Text;
import net.minecraft.text.TextCodecs;
import net.minecraft.util.Identifier;
import net.minecraft.util.dynamic.Codecs;
import java.util.Optional;

public record PaintingVariant(int width, int height, Identifier assetId, Optional<Text> title, Optional<Text> author) {
	public static Codec<PaintingVariant> CODEC;
	public static PacketCodec<RegistryByteBuf, PaintingVariant> PACKET_CODEC;
	public static Codec<RegistryEntry<PaintingVariant>> ENTRY_CODEC;
	public static PacketCodec<RegistryByteBuf, RegistryEntry<PaintingVariant>> ENTRY_PACKET_CODEC;
	public int getArea() { throw new UnsupportedOperationException(); }
}
