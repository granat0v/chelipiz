package net.minecraft.enchantment.effect;

import com.google.common.collect.HashMultimap;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.enchantment.EnchantmentEffectContext;
import net.minecraft.enchantment.EnchantmentLevelBasedValue;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.attribute.EntityAttribute;
import net.minecraft.entity.attribute.EntityAttributeModifier;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.Identifier;
import net.minecraft.util.StringIdentifiable;
import net.minecraft.util.math.Vec3d;

public record AttributeEnchantmentEffect(Identifier id, RegistryEntry<EntityAttribute> attribute, EnchantmentLevelBasedValue amount, EntityAttributeModifier.Operation operation) implements EnchantmentLocationBasedEffect {
	public static MapCodec<AttributeEnchantmentEffect> CODEC;
	public EntityAttributeModifier createAttributeModifier(int level, StringIdentifiable suffix) { throw new UnsupportedOperationException(); }
	public void apply(ServerWorld world, int level, EnchantmentEffectContext context, Entity user, Vec3d pos, boolean newlyApplied) { throw new UnsupportedOperationException(); }
	public void remove(EnchantmentEffectContext context, Entity user, Vec3d pos, int level) { throw new UnsupportedOperationException(); }
	public MapCodec<AttributeEnchantmentEffect> getCodec() { throw new UnsupportedOperationException(); }
	private HashMultimap<RegistryEntry<EntityAttribute>, EntityAttributeModifier> buildModifiers(int level, EquipmentSlot slot) { throw new UnsupportedOperationException(); }
}
