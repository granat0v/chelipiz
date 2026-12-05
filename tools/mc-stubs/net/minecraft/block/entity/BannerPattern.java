package net.minecraft.block.entity;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.entry.RegistryElementCodec;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.util.Identifier;

public record BannerPattern(Identifier assetId, String translationKey) {
	public static Codec<BannerPattern> CODEC;
	public static PacketCodec<RegistryByteBuf, BannerPattern> PACKET_CODEC;
	public static Codec<RegistryEntry<BannerPattern>> ENTRY_CODEC;
	public static PacketCodec<RegistryByteBuf, RegistryEntry<BannerPattern>> ENTRY_PACKET_CODEC;
}
