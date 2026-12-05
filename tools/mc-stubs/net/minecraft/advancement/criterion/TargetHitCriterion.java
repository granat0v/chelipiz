package net.minecraft.advancement.criterion;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.advancement.AdvancementCriterion;
import net.minecraft.entity.Entity;
import net.minecraft.loot.context.LootContext;
import net.minecraft.predicate.NumberRange;
import net.minecraft.predicate.entity.EntityPredicate;
import net.minecraft.predicate.entity.LootContextPredicate;
import net.minecraft.predicate.entity.LootContextPredicateValidator;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.util.math.Vec3d;
import java.util.Optional;

public class TargetHitCriterion extends AbstractCriterion<TargetHitCriterion.Conditions> {
	public Codec<Conditions> getConditionsCodec() { throw new UnsupportedOperationException(); }
	public void trigger(ServerPlayerEntity player, Entity projectile, Vec3d hitPos, int signalStrength) { throw new UnsupportedOperationException(); }
	public record Conditions(Optional<LootContextPredicate> player, NumberRange.IntRange signalStrength, Optional<LootContextPredicate> projectile) implements AbstractCriterion.Conditions {
		public static Codec<Conditions> CODEC;
		public static AdvancementCriterion<Conditions> create(NumberRange.IntRange signalStrength, Optional<LootContextPredicate> projectile) { throw new UnsupportedOperationException(); }
		public boolean test(LootContext projectileContext, Vec3d hitPos, int signalStrength) { throw new UnsupportedOperationException(); }
		public void validate(LootContextPredicateValidator validator) { throw new UnsupportedOperationException(); }
	}
}
