package net.minecraft.component.type;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.advancement.criterion.Criteria;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.consume.ConsumeEffect;
import net.minecraft.item.consume.PlaySoundConsumeEffect;
import net.minecraft.item.consume.UseAction;
import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.stat.Stats;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.dynamic.Codecs;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.World;
import net.minecraft.world.event.GameEvent;
import java.util.ArrayList;
import java.util.List;

public record ConsumableComponent(float consumeSeconds, UseAction useAction, RegistryEntry<SoundEvent> sound, boolean hasConsumeParticles, List<ConsumeEffect> onConsumeEffects) {
	public static float DEFAULT_CONSUME_SECONDS;
	private static int PARTICLES_AND_SOUND_TICK_INTERVAL;
	private static float PARTICLES_AND_SOUND_TICK_THRESHOLD;
	public static Codec<ConsumableComponent> CODEC;
	public static PacketCodec<RegistryByteBuf, ConsumableComponent> PACKET_CODEC;
	public ActionResult consume(LivingEntity user, ItemStack stack, Hand hand) { throw new UnsupportedOperationException(); }
	public ItemStack finishConsumption(World world, LivingEntity user, ItemStack stack) { throw new UnsupportedOperationException(); }
	public boolean canConsume(LivingEntity user, ItemStack stack) { throw new UnsupportedOperationException(); }
	public int getConsumeTicks() { throw new UnsupportedOperationException(); }
	public void spawnParticlesAndPlaySound(Random random, LivingEntity user, ItemStack stack, int particleCount) { throw new UnsupportedOperationException(); }
	public boolean shouldSpawnParticlesAndPlaySounds(int remainingUseTicks) { throw new UnsupportedOperationException(); }
	public static ConsumableComponent.Builder builder() { throw new UnsupportedOperationException(); }
	public static class Builder {
		private float consumeSeconds;
		private UseAction useAction;
		private RegistryEntry<SoundEvent> sound;
		private boolean consumeParticles;
		private List<ConsumeEffect> consumeEffects;
		public Builder() { throw new UnsupportedOperationException(); }
		public ConsumableComponent.Builder consumeSeconds(float consumeSeconds) { throw new UnsupportedOperationException(); }
		public ConsumableComponent.Builder useAction(UseAction useAction) { throw new UnsupportedOperationException(); }
		public ConsumableComponent.Builder sound(RegistryEntry<SoundEvent> sound) { throw new UnsupportedOperationException(); }
		public ConsumableComponent.Builder finishSound(RegistryEntry<SoundEvent> finishSound) { throw new UnsupportedOperationException(); }
		public ConsumableComponent.Builder consumeParticles(boolean consumeParticles) { throw new UnsupportedOperationException(); }
		public ConsumableComponent.Builder consumeEffect(ConsumeEffect consumeEffect) { throw new UnsupportedOperationException(); }
		public ConsumableComponent build() { throw new UnsupportedOperationException(); }
	}
	public interface ConsumableSoundProvider {
		SoundEvent getConsumeSound(ItemStack stack);
	}
}
