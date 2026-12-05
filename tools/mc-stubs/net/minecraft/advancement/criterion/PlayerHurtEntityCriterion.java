package net.minecraft.advancement.criterion;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.advancement.AdvancementCriterion;
import net.minecraft.entity.Entity;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.loot.context.LootContext;
import net.minecraft.predicate.DamagePredicate;
import net.minecraft.predicate.entity.EntityPredicate;
import net.minecraft.predicate.entity.LootContextPredicate;
import net.minecraft.predicate.entity.LootContextPredicateValidator;
import net.minecraft.server.network.ServerPlayerEntity;
import java.util.Optional;

public class PlayerHurtEntityCriterion extends AbstractCriterion<PlayerHurtEntityCriterion.Conditions> {
	public Codec<Conditions> getConditionsCodec() { throw new UnsupportedOperationException(); }
	public void trigger(ServerPlayerEntity player, Entity entity, DamageSource damage, float dealt, float taken, boolean blocked) { throw new UnsupportedOperationException(); }
	public record Conditions(Optional<LootContextPredicate> player, Optional<DamagePredicate> damage, Optional<LootContextPredicate> entity) implements AbstractCriterion.Conditions {
		public static Codec<Conditions> CODEC;
		public static AdvancementCriterion<Conditions> create() { throw new UnsupportedOperationException(); }
		public static AdvancementCriterion<Conditions> createDamage(Optional<DamagePredicate> damage) { throw new UnsupportedOperationException(); }
		public static AdvancementCriterion<Conditions> create(DamagePredicate.Builder damage) { throw new UnsupportedOperationException(); }
		public static AdvancementCriterion<Conditions> createEntity(Optional<EntityPredicate> entity) { throw new UnsupportedOperationException(); }
		public static AdvancementCriterion<Conditions> create(Optional<DamagePredicate> damage, Optional<EntityPredicate> entity) { throw new UnsupportedOperationException(); }
		public static AdvancementCriterion<Conditions> create(DamagePredicate.Builder damage, Optional<EntityPredicate> entity) { throw new UnsupportedOperationException(); }
		public boolean matches(ServerPlayerEntity player, LootContext entityContext, DamageSource damageSource, float dealt, float taken, boolean blocked) { throw new UnsupportedOperationException(); }
		public void validate(LootContextPredicateValidator validator) { throw new UnsupportedOperationException(); }
	}
}
