package net.minecraft.advancement.criterion;

import net.minecraft.advancement.PlayerAdvancementTracker;
import net.minecraft.loot.context.LootContext;
import net.minecraft.predicate.entity.EntityPredicate;
import net.minecraft.predicate.entity.LootContextPredicate;
import net.minecraft.predicate.entity.LootContextPredicateValidator;
import net.minecraft.server.network.ServerPlayerEntity;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.function.Predicate;

public abstract class AbstractCriterion<T> implements Criterion<T> {
	private Map<PlayerAdvancementTracker, Set<Criterion.ConditionsContainer<T>>> progressions;
	public final void beginTrackingCondition(PlayerAdvancementTracker manager, Criterion.ConditionsContainer<T> conditions) { throw new UnsupportedOperationException(); }
	public final void endTrackingCondition(PlayerAdvancementTracker manager, Criterion.ConditionsContainer<T> conditions) { throw new UnsupportedOperationException(); }
	public final void endTracking(PlayerAdvancementTracker tracker) { throw new UnsupportedOperationException(); }
	protected void trigger(ServerPlayerEntity player, Predicate<T> predicate) { throw new UnsupportedOperationException(); }
	public interface Conditions extends CriterionConditions {
		Optional<LootContextPredicate> player();
		default void validate(LootContextPredicateValidator validator) { throw new UnsupportedOperationException(); }
	}
}
