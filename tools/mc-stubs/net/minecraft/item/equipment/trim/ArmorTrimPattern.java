package net.minecraft.item.equipment.trim;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.entry.RegistryElementCodec;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.text.Text;
import net.minecraft.text.TextCodecs;
import net.minecraft.util.Identifier;

public record ArmorTrimPattern(Identifier assetId, Text description, boolean decal) {
	public static Codec<ArmorTrimPattern> CODEC;
	public static PacketCodec<RegistryByteBuf, ArmorTrimPattern> PACKET_CODEC;
	public static Codec<RegistryEntry<ArmorTrimPattern>> ENTRY_CODEC;
	public static PacketCodec<RegistryByteBuf, RegistryEntry<ArmorTrimPattern>> ENTRY_PACKET_CODEC;
	public Text getDescription(RegistryEntry<ArmorTrimMaterial> material) { throw new UnsupportedOperationException(); }
}
