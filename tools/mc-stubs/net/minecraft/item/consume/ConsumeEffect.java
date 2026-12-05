package net.minecraft.item.consume;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import net.minecraft.entity.LivingEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.world.World;

public interface ConsumeEffect {
	public static final Codec<ConsumeEffect> CODEC = null;
	public static final PacketCodec<RegistryByteBuf, ConsumeEffect> PACKET_CODEC = null;
	ConsumeEffect.Type<? extends ConsumeEffect> getType();
	boolean onConsume(World world, ItemStack stack, LivingEntity user);
	public record Type<T>(MapCodec<T> codec, PacketCodec<RegistryByteBuf, T> streamCodec) {
		public static ConsumeEffect.Type<ApplyEffectsConsumeEffect> APPLY_EFFECTS;
		public static ConsumeEffect.Type<RemoveEffectsConsumeEffect> REMOVE_EFFECTS;
		public static ConsumeEffect.Type<ClearAllEffectsConsumeEffect> CLEAR_ALL_EFFECTS;
		public static ConsumeEffect.Type<TeleportRandomlyConsumeEffect> TELEPORT_RANDOMLY;
		public static ConsumeEffect.Type<PlaySoundConsumeEffect> PLAY_SOUND;
		private static <T extends ConsumeEffect>ConsumeEffect.Type<T> register(String id, MapCodec<T> codec, PacketCodec<RegistryByteBuf, T> packetCodec) { throw new UnsupportedOperationException(); }
	}
}
