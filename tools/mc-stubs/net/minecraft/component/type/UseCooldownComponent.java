package net.minecraft.component.type;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.util.Identifier;
import net.minecraft.util.dynamic.Codecs;
import java.util.Optional;

public record UseCooldownComponent(float seconds, Optional<Identifier> cooldownGroup) {
	private static float TICKS_PER_SECOND;
	public static Codec<UseCooldownComponent> CODEC;
	public static PacketCodec<RegistryByteBuf, UseCooldownComponent> PACKET_CODEC;
	public int getCooldownTicks() { throw new UnsupportedOperationException(); }
	public void set(ItemStack stack, LivingEntity user) { throw new UnsupportedOperationException(); }
}
