package net.minecraft.item.consume;

import com.mojang.serialization.MapCodec;
import net.minecraft.entity.LivingEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.world.World;

public record ClearAllEffectsConsumeEffect() implements ConsumeEffect {
	public static ClearAllEffectsConsumeEffect INSTANCE;
	public static MapCodec<ClearAllEffectsConsumeEffect> CODEC;
	public static PacketCodec<RegistryByteBuf, ClearAllEffectsConsumeEffect> PACKET_CODEC;
	public ConsumeEffect.Type<ClearAllEffectsConsumeEffect> getType() { throw new UnsupportedOperationException(); }
	public boolean onConsume(World world, ItemStack stack, LivingEntity user) { throw new UnsupportedOperationException(); }
}
