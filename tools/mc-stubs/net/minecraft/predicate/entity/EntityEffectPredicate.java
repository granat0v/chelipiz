package net.minecraft.predicate.entity;

import com.google.common.collect.ImmutableMap;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.predicate.NumberRange;
import net.minecraft.registry.entry.RegistryEntry;
import org.jspecify.annotations.Nullable;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Optional;

public record EntityEffectPredicate(Map<RegistryEntry<StatusEffect>, EntityEffectPredicate.EffectData> effects) {
	public static Codec<EntityEffectPredicate> CODEC;
	public boolean test(Entity entity) { throw new UnsupportedOperationException(); }
	public boolean test(LivingEntity livingEntity) { throw new UnsupportedOperationException(); }
	public boolean test(Map<RegistryEntry<StatusEffect>, StatusEffectInstance> activeEffects) { throw new UnsupportedOperationException(); }
	public static class Builder {
		private ImmutableMap.Builder<RegistryEntry<StatusEffect>, EntityEffectPredicate.EffectData> effects;
		public static EntityEffectPredicate.Builder create() { throw new UnsupportedOperationException(); }
		public EntityEffectPredicate.Builder addEffect(RegistryEntry<StatusEffect> effect) { throw new UnsupportedOperationException(); }
		public EntityEffectPredicate.Builder addEffect(RegistryEntry<StatusEffect> effect, EntityEffectPredicate.EffectData effectData) { throw new UnsupportedOperationException(); }
		public Optional<EntityEffectPredicate> build() { throw new UnsupportedOperationException(); }
	}
	public record EffectData(NumberRange.IntRange amplifier, NumberRange.IntRange duration, Optional<Boolean> ambient, Optional<Boolean> visible) {
		public static Codec<EntityEffectPredicate.EffectData> CODEC;
		public boolean test(StatusEffectInstance statusEffectInstance) { throw new UnsupportedOperationException(); }
	}
}
