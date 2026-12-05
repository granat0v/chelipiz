package net.minecraft.advancement.criterion;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.advancement.AdvancementCriterion;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.item.ItemStack;
import net.minecraft.loot.condition.BlockStatePropertyLootCondition;
import net.minecraft.loot.condition.LocationCheckLootCondition;
import net.minecraft.loot.condition.LootCondition;
import net.minecraft.loot.condition.MatchToolLootCondition;
import net.minecraft.loot.context.LootContext;
import net.minecraft.loot.context.LootContextParameters;
import net.minecraft.loot.context.LootContextTypes;
import net.minecraft.loot.context.LootWorldContext;
import net.minecraft.predicate.StatePredicate;
import net.minecraft.predicate.entity.EntityPredicate;
import net.minecraft.predicate.entity.LocationPredicate;
import net.minecraft.predicate.entity.LootContextPredicate;
import net.minecraft.predicate.entity.LootContextPredicateValidator;
import net.minecraft.predicate.item.ItemPredicate;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.state.property.Property;
import net.minecraft.util.StringIdentifiable;
import net.minecraft.util.math.BlockPos;
import java.util.Arrays;
import java.util.Optional;

public class ItemCriterion extends AbstractCriterion<ItemCriterion.Conditions> {
	public Codec<Conditions> getConditionsCodec() { throw new UnsupportedOperationException(); }
	public void trigger(ServerPlayerEntity player, BlockPos pos, ItemStack stack) { throw new UnsupportedOperationException(); }
	public record Conditions(Optional<LootContextPredicate> player, Optional<LootContextPredicate> location) implements AbstractCriterion.Conditions {
		public static Codec<Conditions> CODEC;
		public static AdvancementCriterion<Conditions> createPlacedBlock(Block block) { throw new UnsupportedOperationException(); }
		public static AdvancementCriterion<Conditions> createPlacedBlock(LootCondition.Builder... locationConditions) { throw new UnsupportedOperationException(); }
		public static <T extends Comparable<T>>AdvancementCriterion<Conditions> createPlacedWithState(Block block, Property<T> property, String value) { throw new UnsupportedOperationException(); }
		public static AdvancementCriterion<Conditions> createPlacedWithState(Block block, Property<Boolean> property, boolean value) { throw new UnsupportedOperationException(); }
		public static AdvancementCriterion<Conditions> createPlacedWithState(Block block, Property<Integer> property, int value) { throw new UnsupportedOperationException(); }
		public static <T extends Comparable<T> & StringIdentifiable>AdvancementCriterion<Conditions> createPlacedWithState(Block block, Property<T> property, T value) { throw new UnsupportedOperationException(); }
		private static Conditions create(LocationPredicate.Builder location, ItemPredicate.Builder item) { throw new UnsupportedOperationException(); }
		public static AdvancementCriterion<Conditions> createItemUsedOnBlock(LocationPredicate.Builder location, ItemPredicate.Builder item) { throw new UnsupportedOperationException(); }
		public static AdvancementCriterion<Conditions> createAllayDropItemOnBlock(LocationPredicate.Builder location, ItemPredicate.Builder item) { throw new UnsupportedOperationException(); }
		public boolean test(LootContext locationContext) { throw new UnsupportedOperationException(); }
		public void validate(LootContextPredicateValidator validator) { throw new UnsupportedOperationException(); }
	}
}
