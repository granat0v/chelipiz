package net.minecraft.entity.damage;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.registry.entry.RegistryFixedCodec;

public record DamageType(String msgId, DamageScaling scaling, float exhaustion, DamageEffects effects, DeathMessageType deathMessageType) {
	public static Codec<DamageType> CODEC;
	public static Codec<RegistryEntry<DamageType>> ENTRY_CODEC;
	public static PacketCodec<RegistryByteBuf, RegistryEntry<DamageType>> ENTRY_PACKET_CODEC;
}
