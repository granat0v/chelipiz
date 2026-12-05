package net.minecraft.component.type;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.component.EnchantmentEffectComponentTypes;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.equipment.EquipmentAsset;
import net.minecraft.item.equipment.EquipmentAssetKeys;
import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.registry.*;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.registry.entry.RegistryEntryList;
import net.minecraft.registry.tag.EntityTypeTags;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.stat.Stats;
import net.minecraft.util.ActionResult;
import net.minecraft.util.DyeColor;
import net.minecraft.util.Identifier;
import java.util.Optional;

public record EquippableComponent(EquipmentSlot slot, RegistryEntry<SoundEvent> equipSound, Optional<RegistryKey<EquipmentAsset>> assetId, Optional<Identifier> cameraOverlay, Optional<RegistryEntryList<EntityType<?>>> allowedEntities, boolean dispensable, boolean swappable, boolean damageOnHurt, boolean equipOnInteract, boolean canBeSheared, RegistryEntry<SoundEvent> shearingSound) {
	public static Codec<EquippableComponent> CODEC;
	public static PacketCodec<RegistryByteBuf, EquippableComponent> PACKET_CODEC;
	public static EquippableComponent ofCarpet(DyeColor color) { throw new UnsupportedOperationException(); }
	public static EquippableComponent ofSaddle() { throw new UnsupportedOperationException(); }
	public static EquippableComponent ofHarness(DyeColor color) { throw new UnsupportedOperationException(); }
	public static EquippableComponent.Builder builder(EquipmentSlot slot) { throw new UnsupportedOperationException(); }
	public ActionResult equip(ItemStack stack, PlayerEntity player) { throw new UnsupportedOperationException(); }
	public ActionResult equipOnInteract(PlayerEntity player, LivingEntity entity, ItemStack stack) { throw new UnsupportedOperationException(); }
	public boolean allows(EntityType<?> entityType) { throw new UnsupportedOperationException(); }
	public static class Builder {
		private EquipmentSlot slot;
		private RegistryEntry<SoundEvent> equipSound;
		private Optional<RegistryKey<EquipmentAsset>> model;
		private Optional<Identifier> cameraOverlay;
		private Optional<RegistryEntryList<EntityType<?>>> allowedEntities;
		private boolean dispensable;
		private boolean swappable;
		private boolean damageOnHurt;
		private boolean equipOnInteract;
		private boolean canBeSheared;
		private RegistryEntry<SoundEvent> shearingSound;
		public Builder(EquipmentSlot slot) { throw new UnsupportedOperationException(); }
		public EquippableComponent.Builder equipSound(RegistryEntry<SoundEvent> equipSound) { throw new UnsupportedOperationException(); }
		public EquippableComponent.Builder model(RegistryKey<EquipmentAsset> model) { throw new UnsupportedOperationException(); }
		public EquippableComponent.Builder cameraOverlay(Identifier cameraOverlay) { throw new UnsupportedOperationException(); }
		public EquippableComponent.Builder allowedEntities(EntityType<?>... allowedEntities) { throw new UnsupportedOperationException(); }
		public EquippableComponent.Builder allowedEntities(RegistryEntryList<EntityType<?>> allowedEntities) { throw new UnsupportedOperationException(); }
		public EquippableComponent.Builder dispensable(boolean dispensable) { throw new UnsupportedOperationException(); }
		public EquippableComponent.Builder swappable(boolean swappable) { throw new UnsupportedOperationException(); }
		public EquippableComponent.Builder damageOnHurt(boolean damageOnHurt) { throw new UnsupportedOperationException(); }
		public EquippableComponent.Builder equipOnInteract(boolean equipOnInteract) { throw new UnsupportedOperationException(); }
		public EquippableComponent.Builder canBeSheared(boolean canBeSheared) { throw new UnsupportedOperationException(); }
		public EquippableComponent.Builder shearingSound(RegistryEntry<SoundEvent> shearingSound) { throw new UnsupportedOperationException(); }
		public EquippableComponent build() { throw new UnsupportedOperationException(); }
		public Builder() {}
	}
}
