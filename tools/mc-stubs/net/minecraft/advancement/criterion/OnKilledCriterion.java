package net.minecraft.advancement.criterion;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.advancement.AdvancementCriterion;
import net.minecraft.entity.Entity;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.loot.context.LootContext;
import net.minecraft.predicate.entity.DamageSourcePredicate;
import net.minecraft.predicate.entity.EntityPredicate;
import net.minecraft.predicate.entity.LootContextPredicate;
import net.minecraft.predicate.entity.LootContextPredicateValidator;
import net.minecraft.server.network.ServerPlayerEntity;
import java.util.Optional;

public class OnKilledCriterion extends AbstractCriterion<OnKilledCriterion.Conditions> {
	public Codec<Conditions> getConditionsCodec() { throw new UnsupportedOperationException(); }
	public void trigger(ServerPlayerEntity player, Entity entity, DamageSource killingDamage) { throw new UnsupportedOperationException(); }
	public record Conditions(Optional<LootContextPredicate> player, Optional<LootContextPredicate> entity, Optional<DamageSourcePredicate> killingBlow) implements AbstractCriterion.Conditions {
		public static Codec<Conditions> CODEC;
		public static AdvancementCriterion<Conditions> createPlayerKilledEntity(Optional<EntityPredicate> entity) { throw new UnsupportedOperationException(); }
		public static AdvancementCriterion<Conditions> createPlayerKilledEntity(EntityPredicate.Builder killedEntityPredicateBuilder) { throw new UnsupportedOperationException(); }
		public static AdvancementCriterion<Conditions> createPlayerKilledEntity() { throw new UnsupportedOperationException(); }
		public static AdvancementCriterion<Conditions> createPlayerKilledEntity(Optional<EntityPredicate> entity, Optional<DamageSourcePredicate> killingBlow) { throw new UnsupportedOperationException(); }
		public static AdvancementCriterion<Conditions> createPlayerKilledEntity(EntityPredicate.Builder killedEntityPredicateBuilder, Optional<DamageSourcePredicate> killingBlow) { throw new UnsupportedOperationException(); }
		public static AdvancementCriterion<Conditions> createPlayerKilledEntity(Optional<EntityPredicate> entity, DamageSourcePredicate.Builder damageSourcePredicateBuilder) { throw new UnsupportedOperationException(); }
		public static AdvancementCriterion<Conditions> createPlayerKilledEntity(EntityPredicate.Builder killedEntityPredicateBuilder, DamageSourcePredicate.Builder killingBlowBuilder) { throw new UnsupportedOperationException(); }
		public static AdvancementCriterion<Conditions> createKillMobNearSculkCatalyst() { throw new UnsupportedOperationException(); }
		public static AdvancementCriterion<Conditions> createEntityKilledPlayer(Optional<EntityPredicate> entity) { throw new UnsupportedOperationException(); }
		public static AdvancementCriterion<Conditions> createEntityKilledPlayer(EntityPredicate.Builder killerEntityPredicateBuilder) { throw new UnsupportedOperationException(); }
		public static AdvancementCriterion<Conditions> createEntityKilledPlayer() { throw new UnsupportedOperationException(); }
		public static AdvancementCriterion<Conditions> createEntityKilledPlayer(Optional<EntityPredicate> entity, Optional<DamageSourcePredicate> killingBlow) { throw new UnsupportedOperationException(); }
		public static AdvancementCriterion<Conditions> createEntityKilledPlayer(EntityPredicate.Builder killerEntityPredicateBuilder, Optional<DamageSourcePredicate> killingBlow) { throw new UnsupportedOperationException(); }
		public static AdvancementCriterion<Conditions> createEntityKilledPlayer(Optional<EntityPredicate> entity, DamageSourcePredicate.Builder damageSourcePredicateBuilder) { throw new UnsupportedOperationException(); }
		public static AdvancementCriterion<Conditions> createEntityKilledPlayer(EntityPredicate.Builder killerEntityPredicateBuilder, DamageSourcePredicate.Builder damageSourcePredicateBuilder) { throw new UnsupportedOperationException(); }
		public boolean test(ServerPlayerEntity player, LootContext entityContext, DamageSource killingBlow) { throw new UnsupportedOperationException(); }
		public void validate(LootContextPredicateValidator validator) { throw new UnsupportedOperationException(); }
	}
}
