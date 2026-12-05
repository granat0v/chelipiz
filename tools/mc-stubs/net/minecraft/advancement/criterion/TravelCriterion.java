package net.minecraft.advancement.criterion;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.advancement.AdvancementCriterion;
import net.minecraft.predicate.entity.DistancePredicate;
import net.minecraft.predicate.entity.EntityPredicate;
import net.minecraft.predicate.entity.LocationPredicate;
import net.minecraft.predicate.entity.LootContextPredicate;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.Vec3d;
import java.util.Optional;

public class TravelCriterion extends AbstractCriterion<TravelCriterion.Conditions> {
	public Codec<Conditions> getConditionsCodec() { throw new UnsupportedOperationException(); }
	public void trigger(ServerPlayerEntity player, Vec3d startPos) { throw new UnsupportedOperationException(); }
	public record Conditions(Optional<LootContextPredicate> player, Optional<LocationPredicate> startPosition, Optional<DistancePredicate> distance) implements AbstractCriterion.Conditions {
		public static Codec<Conditions> CODEC;
		public static AdvancementCriterion<Conditions> fallFromHeight(EntityPredicate.Builder entity, DistancePredicate distance, LocationPredicate.Builder startPos) { throw new UnsupportedOperationException(); }
		public static AdvancementCriterion<Conditions> rideEntityInLava(EntityPredicate.Builder entity, DistancePredicate distance) { throw new UnsupportedOperationException(); }
		public static AdvancementCriterion<Conditions> netherTravel(DistancePredicate distance) { throw new UnsupportedOperationException(); }
		public boolean matches(ServerWorld world, Vec3d pos, Vec3d endPos) { throw new UnsupportedOperationException(); }
	}
}
