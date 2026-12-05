package net.minecraft.component.type;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import io.netty.buffer.ByteBuf;
import net.minecraft.advancement.criterion.Criteria;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.boss.dragon.EnderDragonPart;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.projectile.ProjectileUtil;
import net.minecraft.item.ItemStack;
import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.sound.SoundEvent;
import net.minecraft.util.dynamic.Codecs;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.RaycastContext;
import java.util.Collection;
import java.util.List;
import java.util.Optional;

public record KineticWeaponComponent(int contactCooldownTicks, int delayTicks, Optional<KineticWeaponComponent.Condition> dismountConditions, Optional<KineticWeaponComponent.Condition> knockbackConditions, Optional<KineticWeaponComponent.Condition> damageConditions, float forwardMovement, float damageMultiplier, Optional<RegistryEntry<SoundEvent>> sound, Optional<RegistryEntry<SoundEvent>> hitSound) {
	public static int DEFAULT_CHARGE_TICKS;
	public static Codec<KineticWeaponComponent> CODEC;
	public static PacketCodec<RegistryByteBuf, KineticWeaponComponent> PACKET_CODEC;
	public static Vec3d getAmplifiedMovement(Entity entity) { throw new UnsupportedOperationException(); }
	public void playSound(Entity entity) { throw new UnsupportedOperationException(); }
	public void playHitSound(Entity entity) { throw new UnsupportedOperationException(); }
	public int getUseTicks() { throw new UnsupportedOperationException(); }
	public void usageTick(ItemStack stack, int remainingUseTicks, LivingEntity user, EquipmentSlot slot) { throw new UnsupportedOperationException(); }
	public record Condition(int maxDurationTicks, float minSpeed, float minRelativeSpeed) {
		public static Codec<KineticWeaponComponent.Condition> CODEC;
		public static PacketCodec<ByteBuf, KineticWeaponComponent.Condition> PACKET_CODEC;
		public boolean isSatisfied(int durationTicks, double speed, double relativeSpeed, double minSpeedMultiplier) { throw new UnsupportedOperationException(); }
		public static Optional<KineticWeaponComponent.Condition> ofMinSpeed(int maxDurationTicks, float minSpeed) { throw new UnsupportedOperationException(); }
		public static Optional<KineticWeaponComponent.Condition> ofMinRelativeSpeed(int maxDurationTicks, float minRelativeSpeed) { throw new UnsupportedOperationException(); }
	}
}
