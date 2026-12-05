package net.minecraft.predicate.entity;

import com.google.common.collect.ImmutableList;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.damage.DamageType;
import net.minecraft.predicate.TagPredicate;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.Vec3d;
import java.util.List;
import java.util.Optional;

public record DamageSourcePredicate(List<TagPredicate<DamageType>> tags, Optional<EntityPredicate> directEntity, Optional<EntityPredicate> sourceEntity, Optional<Boolean> isDirect) {
	public static Codec<DamageSourcePredicate> CODEC;
	public boolean test(ServerPlayerEntity player, DamageSource damageSource) { throw new UnsupportedOperationException(); }
	public boolean test(ServerWorld world, Vec3d pos, DamageSource damageSource) { throw new UnsupportedOperationException(); }
	public static class Builder {
		private ImmutableList.Builder<TagPredicate<DamageType>> tagPredicates;
		private Optional<EntityPredicate> directEntity;
		private Optional<EntityPredicate> sourceEntity;
		private Optional<Boolean> isDirect;
		public static DamageSourcePredicate.Builder create() { throw new UnsupportedOperationException(); }
		public DamageSourcePredicate.Builder tag(TagPredicate<DamageType> tagPredicate) { throw new UnsupportedOperationException(); }
		public DamageSourcePredicate.Builder directEntity(EntityPredicate.Builder entity) { throw new UnsupportedOperationException(); }
		public DamageSourcePredicate.Builder sourceEntity(EntityPredicate.Builder entity) { throw new UnsupportedOperationException(); }
		public DamageSourcePredicate.Builder isDirect(boolean direct) { throw new UnsupportedOperationException(); }
		public DamageSourcePredicate build() { throw new UnsupportedOperationException(); }
	}
}
