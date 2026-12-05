package net.minecraft.advancement.criterion;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.advancement.AdvancementCriterion;
import net.minecraft.entity.Entity;
import net.minecraft.loot.context.LootContext;
import net.minecraft.predicate.entity.*;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.Vec3d;
import org.jspecify.annotations.Nullable;
import java.util.Optional;

public class FallAfterExplosionCriterion extends AbstractCriterion<FallAfterExplosionCriterion.Conditions> {
	public Codec<Conditions> getConditionsCodec() { throw new UnsupportedOperationException(); }
	public void trigger(ServerPlayerEntity player, Vec3d startPosition, Entity cause) { throw new UnsupportedOperationException(); }
	public record Conditions(Optional<LootContextPredicate> player, Optional<LocationPredicate> startPosition, Optional<DistancePredicate> distance, Optional<LootContextPredicate> cause) implements AbstractCriterion.Conditions {
		public static Codec<Conditions> CODEC;
		public static AdvancementCriterion<Conditions> create(DistancePredicate distance, EntityPredicate.Builder cause) { throw new UnsupportedOperationException(); }
		public void validate(LootContextPredicateValidator validator) { throw new UnsupportedOperationException(); }
		public boolean matches(ServerWorld world, Vec3d startPos, Vec3d endPos, LootContext causeContext) { throw new UnsupportedOperationException(); }
	}
}
