package net.minecraft.loot.condition;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.loot.context.LootContext;
import net.minecraft.loot.context.LootContextParameters;
import net.minecraft.predicate.entity.LocationPredicate;
import net.minecraft.util.context.ContextParameter;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.Vec3i;
import java.util.Optional;
import java.util.Set;

public record LocationCheckLootCondition(Optional<LocationPredicate> predicate, BlockPos offset) implements LootCondition {
	private static MapCodec<BlockPos> OFFSET_CODEC;
	public static MapCodec<LocationCheckLootCondition> CODEC;
	public LootConditionType getType() { throw new UnsupportedOperationException(); }
	public Set<ContextParameter<?>> getAllowedParameters() { throw new UnsupportedOperationException(); }
	public boolean test(LootContext lootContext) { throw new UnsupportedOperationException(); }
	public static LootCondition.Builder builder(LocationPredicate.Builder predicateBuilder) { throw new UnsupportedOperationException(); }
	public static LootCondition.Builder builder(LocationPredicate.Builder predicateBuilder, BlockPos pos) { throw new UnsupportedOperationException(); }
}
