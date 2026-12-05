package net.minecraft.item.consume;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.passive.FoxEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.dynamic.Codecs;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import net.minecraft.world.event.GameEvent;

public record TeleportRandomlyConsumeEffect(float diameter) implements ConsumeEffect {
	private static float DEFAULT_DIAMETER;
	public static MapCodec<TeleportRandomlyConsumeEffect> CODEC;
	public static PacketCodec<RegistryByteBuf, TeleportRandomlyConsumeEffect> PACKET_CODEC;
	public ConsumeEffect.Type<TeleportRandomlyConsumeEffect> getType() { throw new UnsupportedOperationException(); }
	public boolean onConsume(World world, ItemStack stack, LivingEntity user) { throw new UnsupportedOperationException(); }
	private static void playSoundForEntity(World world, LivingEntity user) { throw new UnsupportedOperationException(); }
}
