package net.minecraft.predicate.entity;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.component.ComponentsAccess;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.loot.condition.EntityPropertiesLootCondition;
import net.minecraft.loot.condition.LootCondition;
import net.minecraft.loot.context.LootContext;
import net.minecraft.loot.context.LootContextParameters;
import net.minecraft.loot.context.LootContextTypes;
import net.minecraft.loot.context.LootWorldContext;
import net.minecraft.predicate.NbtPredicate;
import net.minecraft.predicate.component.ComponentsPredicate;
import net.minecraft.registry.RegistryEntryLookup;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.scoreboard.AbstractTeam;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.dynamic.Codecs;
import net.minecraft.util.math.Vec3d;
import org.jspecify.annotations.Nullable;
import java.util.List;
import java.util.Optional;
import java.util.stream.Stream;

public record EntityPredicate(Optional<EntityTypePredicate> type, Optional<DistancePredicate> distance, Optional<MovementPredicate> movement, EntityPredicate.PositionalPredicates location, Optional<EntityEffectPredicate> effects, Optional<NbtPredicate> nbt, Optional<EntityFlagsPredicate> flags, Optional<EntityEquipmentPredicate> equipment, Optional<EntitySubPredicate> typeSpecific, Optional<Integer> periodicTick, Optional<EntityPredicate> vehicle, Optional<EntityPredicate> passenger, Optional<EntityPredicate> targetedEntity, Optional<String> team, Optional<SlotsPredicate> slots, ComponentsPredicate components) {
	public static Codec<EntityPredicate> CODEC;
	public static Codec<LootContextPredicate> LOOT_CONTEXT_PREDICATE_CODEC;
	public static LootContextPredicate contextPredicateFromEntityPredicate(EntityPredicate.Builder builder) { throw new UnsupportedOperationException(); }
	public static Optional<LootContextPredicate> contextPredicateFromEntityPredicate(Optional<EntityPredicate> entityPredicate) { throw new UnsupportedOperationException(); }
	public static List<LootContextPredicate> contextPredicateFromEntityPredicates(EntityPredicate.Builder... builders) { throw new UnsupportedOperationException(); }
	public static LootContextPredicate asLootContextPredicate(EntityPredicate predicate) { throw new UnsupportedOperationException(); }
	public boolean test(ServerPlayerEntity player, Entity entity) { throw new UnsupportedOperationException(); }
	public boolean test(ServerWorld world, Vec3d pos, Entity entity) { throw new UnsupportedOperationException(); }
	public static LootContext createAdvancementEntityLootContext(ServerPlayerEntity player, Entity target) { throw new UnsupportedOperationException(); }
	public static class Builder {
		private Optional<EntityTypePredicate> type;
		private Optional<DistancePredicate> distance;
		private Optional<MovementPredicate> movement;
		private Optional<LocationPredicate> location;
		private Optional<LocationPredicate> steppingOn;
		private Optional<LocationPredicate> movementAffectedBy;
		private Optional<EntityEffectPredicate> effects;
		private Optional<NbtPredicate> nbt;
		private Optional<EntityFlagsPredicate> flags;
		private Optional<EntityEquipmentPredicate> equipment;
		private Optional<EntitySubPredicate> typeSpecific;
		private Optional<Integer> periodicTick;
		private Optional<EntityPredicate> vehicle;
		private Optional<EntityPredicate> passenger;
		private Optional<EntityPredicate> targetedEntity;
		private Optional<String> team;
		private Optional<SlotsPredicate> slots;
		private ComponentsPredicate components;
		public static EntityPredicate.Builder create() { throw new UnsupportedOperationException(); }
		public EntityPredicate.Builder type(RegistryEntryLookup<EntityType<?>> entityTypeRegistry, EntityType<?> type) { throw new UnsupportedOperationException(); }
		public EntityPredicate.Builder type(RegistryEntryLookup<EntityType<?>> entityTypeRegistry, TagKey<EntityType<?>> tag) { throw new UnsupportedOperationException(); }
		public EntityPredicate.Builder type(EntityTypePredicate type) { throw new UnsupportedOperationException(); }
		public EntityPredicate.Builder distance(DistancePredicate distance) { throw new UnsupportedOperationException(); }
		public EntityPredicate.Builder movement(MovementPredicate movement) { throw new UnsupportedOperationException(); }
		public EntityPredicate.Builder location(LocationPredicate.Builder location) { throw new UnsupportedOperationException(); }
		public EntityPredicate.Builder steppingOn(LocationPredicate.Builder steppingOn) { throw new UnsupportedOperationException(); }
		public EntityPredicate.Builder movementAffectedBy(LocationPredicate.Builder movementAffectedBy) { throw new UnsupportedOperationException(); }
		public EntityPredicate.Builder effects(EntityEffectPredicate.Builder effects) { throw new UnsupportedOperationException(); }
		public EntityPredicate.Builder nbt(NbtPredicate nbt) { throw new UnsupportedOperationException(); }
		public EntityPredicate.Builder flags(EntityFlagsPredicate.Builder flags) { throw new UnsupportedOperationException(); }
		public EntityPredicate.Builder equipment(EntityEquipmentPredicate.Builder equipment) { throw new UnsupportedOperationException(); }
		public EntityPredicate.Builder equipment(EntityEquipmentPredicate equipment) { throw new UnsupportedOperationException(); }
		public EntityPredicate.Builder typeSpecific(EntitySubPredicate typeSpecific) { throw new UnsupportedOperationException(); }
		public EntityPredicate.Builder periodicTick(int periodicTick) { throw new UnsupportedOperationException(); }
		public EntityPredicate.Builder vehicle(EntityPredicate.Builder vehicle) { throw new UnsupportedOperationException(); }
		public EntityPredicate.Builder passenger(EntityPredicate.Builder passenger) { throw new UnsupportedOperationException(); }
		public EntityPredicate.Builder targetedEntity(EntityPredicate.Builder targetedEntity) { throw new UnsupportedOperationException(); }
		public EntityPredicate.Builder team(String team) { throw new UnsupportedOperationException(); }
		public EntityPredicate.Builder slots(SlotsPredicate slots) { throw new UnsupportedOperationException(); }
		public EntityPredicate.Builder components(ComponentsPredicate components) { throw new UnsupportedOperationException(); }
		public EntityPredicate build() { throw new UnsupportedOperationException(); }
	}
	public record PositionalPredicates(Optional<LocationPredicate> located, Optional<LocationPredicate> steppingOn, Optional<LocationPredicate> affectsMovement) {
		public static MapCodec<EntityPredicate.PositionalPredicates> CODEC;
	}
}
