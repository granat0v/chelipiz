package net.minecraft.loot.condition;

import com.mojang.serialization.DataResult;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.loot.context.LootContext;
import net.minecraft.loot.context.LootContextParameters;
import net.minecraft.predicate.StatePredicate;
import net.minecraft.registry.Registries;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.util.context.ContextParameter;
import java.util.Optional;
import java.util.Set;

public record BlockStatePropertyLootCondition(RegistryEntry<Block> block, Optional<StatePredicate> properties) implements LootCondition {
	public static MapCodec<BlockStatePropertyLootCondition> CODEC;
	private static DataResult<BlockStatePropertyLootCondition> validateHasProperties(BlockStatePropertyLootCondition condition) { throw new UnsupportedOperationException(); }
	public LootConditionType getType() { throw new UnsupportedOperationException(); }
	public Set<ContextParameter<?>> getAllowedParameters() { throw new UnsupportedOperationException(); }
	public boolean test(LootContext lootContext) { throw new UnsupportedOperationException(); }
	public static BlockStatePropertyLootCondition.Builder builder(Block block) { throw new UnsupportedOperationException(); }
	public static class Builder implements LootCondition.Builder {
		private RegistryEntry<Block> block;
		private Optional<StatePredicate> propertyValues;
		public Builder(Block block) { throw new UnsupportedOperationException(); }
		public BlockStatePropertyLootCondition.Builder properties(StatePredicate.Builder builder) { throw new UnsupportedOperationException(); }
		public LootCondition build() { throw new UnsupportedOperationException(); }
		public Builder() {}
	}
}
