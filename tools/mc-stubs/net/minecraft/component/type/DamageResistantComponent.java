package net.minecraft.component.type;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.damage.DamageType;
import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.tag.TagKey;

public record DamageResistantComponent(TagKey<DamageType> types) {
	public static Codec<DamageResistantComponent> CODEC;
	public static PacketCodec<RegistryByteBuf, DamageResistantComponent> PACKET_CODEC;
	public boolean resists(DamageSource damageSource) { throw new UnsupportedOperationException(); }
}
