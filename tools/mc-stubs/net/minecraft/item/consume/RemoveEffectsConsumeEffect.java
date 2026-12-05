package net.minecraft.item.consume;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.item.ItemStack;
import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.registry.RegistryCodecs;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.registry.entry.RegistryEntryList;
import net.minecraft.world.World;

public record RemoveEffectsConsumeEffect(RegistryEntryList<StatusEffect> effects) implements ConsumeEffect {
	public static MapCodec<RemoveEffectsConsumeEffect> CODEC;
	public static PacketCodec<RegistryByteBuf, RemoveEffectsConsumeEffect> PACKET_CODEC;
	public ConsumeEffect.Type<RemoveEffectsConsumeEffect> getType() { throw new UnsupportedOperationException(); }
	public boolean onConsume(World world, ItemStack stack, LivingEntity user) { throw new UnsupportedOperationException(); }
}
