package net.minecraft.loot.condition;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.entity.Entity;
import net.minecraft.loot.context.LootContext;
import net.minecraft.loot.context.LootContextParameters;
import net.minecraft.predicate.entity.EntityPredicate;
import net.minecraft.util.context.ContextParameter;
import net.minecraft.util.math.Vec3d;
import java.util.Optional;
import java.util.Set;

public record EntityPropertiesLootCondition(Optional<EntityPredicate> predicate, LootContext.EntityReference entity) implements LootCondition {
	public static MapCodec<EntityPropertiesLootCondition> CODEC;
	public LootConditionType getType() { throw new UnsupportedOperationException(); }
	public Set<ContextParameter<?>> getAllowedParameters() { throw new UnsupportedOperationException(); }
	public boolean test(LootContext lootContext) { throw new UnsupportedOperationException(); }
	public static LootCondition.Builder create(LootContext.EntityReference entity) { throw new UnsupportedOperationException(); }
	public static LootCondition.Builder builder(LootContext.EntityReference entity, EntityPredicate.Builder predicateBuilder) { throw new UnsupportedOperationException(); }
	public static LootCondition.Builder builder(LootContext.EntityReference entity, EntityPredicate predicate) { throw new UnsupportedOperationException(); }
}
