package net.minecraft.component.type;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.decoration.InteractionEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.projectile.ProjectileUtil;
import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.sound.SoundEvent;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.world.RaycastContext;
import java.util.Collection;
import java.util.List;
import java.util.Optional;

public record PiercingWeaponComponent(boolean dealsKnockback, boolean dismounts, Optional<RegistryEntry<SoundEvent>> sound, Optional<RegistryEntry<SoundEvent>> hitSound) {
	public static Codec<PiercingWeaponComponent> CODEC;
	public static PacketCodec<RegistryByteBuf, PiercingWeaponComponent> PACKET_CODEC;
	public void playSound(Entity entity) { throw new UnsupportedOperationException(); }
	public void playHitSound(Entity entity) { throw new UnsupportedOperationException(); }
	public static boolean canHit(Entity attacker, Entity target) { throw new UnsupportedOperationException(); }
	public void stab(LivingEntity attacker, EquipmentSlot slot) { throw new UnsupportedOperationException(); }
}
