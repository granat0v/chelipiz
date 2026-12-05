package net.minecraft.component.type;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.item.ItemStack;
import net.minecraft.item.consume.ApplyEffectsConsumeEffect;
import net.minecraft.item.consume.ClearAllEffectsConsumeEffect;
import net.minecraft.item.consume.ConsumeEffect;
import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import java.util.List;

public record DeathProtectionComponent(List<ConsumeEffect> deathEffects) {
	public static Codec<DeathProtectionComponent> CODEC;
	public static PacketCodec<RegistryByteBuf, DeathProtectionComponent> PACKET_CODEC;
	public static DeathProtectionComponent TOTEM_OF_UNDYING;
	public void applyDeathEffects(ItemStack stack, LivingEntity entity) { throw new UnsupportedOperationException(); }
}
