package net.minecraft.particle;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;

public class ItemStackParticleEffect implements ParticleEffect {
	private static Codec<ItemStack> ITEM_STACK_CODEC;
	private ParticleType<ItemStackParticleEffect> type;
	private ItemStack stack;
	public static MapCodec<ItemStackParticleEffect> createCodec(ParticleType<ItemStackParticleEffect> type) { throw new UnsupportedOperationException(); }
	public static PacketCodec<? super RegistryByteBuf, ItemStackParticleEffect> createPacketCodec(ParticleType<ItemStackParticleEffect> type) { throw new UnsupportedOperationException(); }
	public ItemStackParticleEffect(ParticleType<ItemStackParticleEffect> type, ItemStack stack) { throw new UnsupportedOperationException(); }
	public ParticleType<ItemStackParticleEffect> getType() { throw new UnsupportedOperationException(); }
	public ItemStack getItemStack() { throw new UnsupportedOperationException(); }
	public ItemStackParticleEffect() {}
}
