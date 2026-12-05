package net.minecraft.advancement.criterion;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import net.minecraft.advancement.PlayerAdvancementTracker;
import net.minecraft.predicate.entity.LootContextPredicateValidator;

public class ImpossibleCriterion implements Criterion<ImpossibleCriterion.Conditions> {
	public void beginTrackingCondition(PlayerAdvancementTracker manager, Criterion.ConditionsContainer<Conditions> conditions) { throw new UnsupportedOperationException(); }
	public void endTrackingCondition(PlayerAdvancementTracker manager, Criterion.ConditionsContainer<Conditions> conditions) { throw new UnsupportedOperationException(); }
	public void endTracking(PlayerAdvancementTracker tracker) { throw new UnsupportedOperationException(); }
	public Codec<Conditions> getConditionsCodec() { throw new UnsupportedOperationException(); }
	public record Conditions() implements CriterionConditions {
		public static Codec<Conditions> CODEC;
		public void validate(LootContextPredicateValidator validator) { throw new UnsupportedOperationException(); }
	}
}
