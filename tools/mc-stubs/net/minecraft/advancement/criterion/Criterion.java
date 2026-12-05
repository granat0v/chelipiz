package net.minecraft.advancement.criterion;

import com.mojang.serialization.Codec;
import net.minecraft.advancement.AdvancementCriterion;
import net.minecraft.advancement.AdvancementEntry;
import net.minecraft.advancement.PlayerAdvancementTracker;

public interface Criterion<T> {
	void beginTrackingCondition(PlayerAdvancementTracker manager, ConditionsContainer<T> conditions);
	void endTrackingCondition(PlayerAdvancementTracker manager, ConditionsContainer<T> conditions);
	void endTracking(PlayerAdvancementTracker tracker);
	Codec<T> getConditionsCodec();
	default AdvancementCriterion<T> create(T conditions) { throw new UnsupportedOperationException(); }
	record ConditionsContainer<T>(T conditions, AdvancementEntry advancement, String id) {
		public void grant(PlayerAdvancementTracker tracker) { throw new UnsupportedOperationException(); }
	}
}
