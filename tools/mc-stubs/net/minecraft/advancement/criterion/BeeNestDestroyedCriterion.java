package net.minecraft.advancement.criterion;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.advancement.AdvancementCriterion;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.item.ItemStack;
import net.minecraft.predicate.NumberRange;
import net.minecraft.predicate.entity.EntityPredicate;
import net.minecraft.predicate.entity.LootContextPredicate;
import net.minecraft.predicate.item.ItemPredicate;
import net.minecraft.registry.Registries;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.server.network.ServerPlayerEntity;
import java.util.Optional;

public class BeeNestDestroyedCriterion extends AbstractCriterion<BeeNestDestroyedCriterion.Conditions> {
	public Codec<Conditions> getConditionsCodec() { throw new UnsupportedOperationException(); }
	public void trigger(ServerPlayerEntity player, BlockState state, ItemStack stack, int beeCount) { throw new UnsupportedOperationException(); }
	public record Conditions(Optional<LootContextPredicate> player, Optional<RegistryEntry<Block>> block, Optional<ItemPredicate> item, NumberRange.IntRange beesInside) implements AbstractCriterion.Conditions {
		public static Codec<Conditions> CODEC;
		public static AdvancementCriterion<Conditions> create(Block block, ItemPredicate.Builder itemPredicateBuilder, NumberRange.IntRange beeCountRange) { throw new UnsupportedOperationException(); }
		public boolean test(BlockState state, ItemStack stack, int count) { throw new UnsupportedOperationException(); }
	}
}
