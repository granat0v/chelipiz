package net.minecraft.item.consume;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.item.ItemStack;
import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.world.World;
import java.util.List;

public record ApplyEffectsConsumeEffect(List<StatusEffectInstance> effects, float probability) implements ConsumeEffect {
	public static MapCodec<ApplyEffectsConsumeEffect> CODEC;
	public static PacketCodec<RegistryByteBuf, ApplyEffectsConsumeEffect> PACKET_CODEC;
	public ConsumeEffect.Type<ApplyEffectsConsumeEffect> getType() { throw new UnsupportedOperationException(); }
	public boolean onConsume(World world, ItemStack stack, LivingEntity user) { throw new UnsupportedOperationException(); }
}
