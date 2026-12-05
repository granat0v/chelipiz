package net.minecraft.component.type;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import io.netty.buffer.ByteBuf;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.damage.DamageType;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.registry.RegistryCodecs;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.registry.entry.RegistryEntryList;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundEvent;
import net.minecraft.stat.Stats;
import net.minecraft.util.Hand;
import net.minecraft.util.dynamic.Codecs;
import net.minecraft.util.math.MathHelper;
import net.minecraft.world.World;
import java.util.List;
import java.util.Optional;

public record BlocksAttacksComponent(float blockDelaySeconds, float disableCooldownScale, List<BlocksAttacksComponent.DamageReduction> damageReductions, BlocksAttacksComponent.ItemDamage itemDamage, Optional<TagKey<DamageType>> bypassedBy, Optional<RegistryEntry<SoundEvent>> blockSound, Optional<RegistryEntry<SoundEvent>> disableSound) {
	private static float TICKS_PER_SECOND;
	public static Codec<BlocksAttacksComponent> CODEC;
	public static PacketCodec<RegistryByteBuf, BlocksAttacksComponent> PACKET_CODEC;
	public void playBlockSound(ServerWorld world, LivingEntity from) { throw new UnsupportedOperationException(); }
	public void applyShieldCooldown(ServerWorld world, LivingEntity affectedEntity, float cooldownSeconds, ItemStack stack) { throw new UnsupportedOperationException(); }
	public void onShieldHit(World world, ItemStack stack, LivingEntity entity, Hand hand, float damage) { throw new UnsupportedOperationException(); }
	private int convertCooldownToTicks(float cooldownSeconds) { throw new UnsupportedOperationException(); }
	public int getBlockDelayTicks() { throw new UnsupportedOperationException(); }
	public float getDamageReductionAmount(DamageSource source, float damage, double angle) { throw new UnsupportedOperationException(); }
	public record DamageReduction(float horizontalBlockingAngle, Optional<RegistryEntryList<DamageType>> type, float base, float factor) {
		public static Codec<BlocksAttacksComponent.DamageReduction> CODEC;
		public static PacketCodec<RegistryByteBuf, BlocksAttacksComponent.DamageReduction> PACKET_CODEC;
		public float getReductionAmount(DamageSource source, float damage, double angle) { throw new UnsupportedOperationException(); }
	}
	public record ItemDamage(float threshold, float base, float factor) {
		public static Codec<BlocksAttacksComponent.ItemDamage> CODEC;
		public static PacketCodec<ByteBuf, BlocksAttacksComponent.ItemDamage> PACKET_CODEC;
		public static BlocksAttacksComponent.ItemDamage DEFAULT;
		public int calculate(float damage) { throw new UnsupportedOperationException(); }
	}
}
