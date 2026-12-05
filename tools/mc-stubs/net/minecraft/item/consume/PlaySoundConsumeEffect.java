package net.minecraft.item.consume;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.entity.LivingEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.sound.SoundEvent;
import net.minecraft.world.World;

public record PlaySoundConsumeEffect(RegistryEntry<SoundEvent> sound) implements ConsumeEffect {
	public static MapCodec<PlaySoundConsumeEffect> CODEC;
	public static PacketCodec<RegistryByteBuf, PlaySoundConsumeEffect> PACKET_CODEC;
	public ConsumeEffect.Type<PlaySoundConsumeEffect> getType() { throw new UnsupportedOperationException(); }
	public boolean onConsume(World world, ItemStack stack, LivingEntity user) { throw new UnsupportedOperationException(); }
}
