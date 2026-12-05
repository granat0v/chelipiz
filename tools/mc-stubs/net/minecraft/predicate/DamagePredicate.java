package net.minecraft.predicate;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.predicate.entity.DamageSourcePredicate;
import net.minecraft.predicate.entity.EntityPredicate;
import net.minecraft.server.network.ServerPlayerEntity;
import java.util.Optional;

public record DamagePredicate(NumberRange.DoubleRange dealt, NumberRange.DoubleRange taken, Optional<EntityPredicate> sourceEntity, Optional<Boolean> blocked, Optional<DamageSourcePredicate> type) {
	public static Codec<DamagePredicate> CODEC;
	public boolean test(ServerPlayerEntity player, DamageSource source, float dealt, float taken, boolean blocked) { throw new UnsupportedOperationException(); }
	public static class Builder {
		private NumberRange.DoubleRange dealt;
		private NumberRange.DoubleRange taken;
		private Optional<EntityPredicate> sourceEntity;
		private Optional<Boolean> blocked;
		private Optional<DamageSourcePredicate> type;
		public static DamagePredicate.Builder create() { throw new UnsupportedOperationException(); }
		public DamagePredicate.Builder dealt(NumberRange.DoubleRange dealt) { throw new UnsupportedOperationException(); }
		public DamagePredicate.Builder taken(NumberRange.DoubleRange taken) { throw new UnsupportedOperationException(); }
		public DamagePredicate.Builder sourceEntity(EntityPredicate sourceEntity) { throw new UnsupportedOperationException(); }
		public DamagePredicate.Builder blocked(Boolean blocked) { throw new UnsupportedOperationException(); }
		public DamagePredicate.Builder type(DamageSourcePredicate type) { throw new UnsupportedOperationException(); }
		public DamagePredicate.Builder type(DamageSourcePredicate.Builder builder) { throw new UnsupportedOperationException(); }
		public DamagePredicate build() { throw new UnsupportedOperationException(); }
	}
}
