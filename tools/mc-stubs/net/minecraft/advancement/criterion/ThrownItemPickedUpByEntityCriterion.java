package net.minecraft.advancement.criterion;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.advancement.AdvancementCriterion;
import net.minecraft.entity.Entity;
import net.minecraft.item.ItemStack;
import net.minecraft.loot.context.LootContext;
import net.minecraft.predicate.entity.EntityPredicate;
import net.minecraft.predicate.entity.LootContextPredicate;
import net.minecraft.predicate.entity.LootContextPredicateValidator;
import net.minecraft.predicate.item.ItemPredicate;
import net.minecraft.server.network.ServerPlayerEntity;
import org.jspecify.annotations.Nullable;
import java.util.Optional;

public class ThrownItemPickedUpByEntityCriterion extends AbstractCriterion<ThrownItemPickedUpByEntityCriterion.Conditions> {
	public Codec<Conditions> getConditionsCodec() { throw new UnsupportedOperationException(); }
	public void trigger(ServerPlayerEntity player, ItemStack stack, Entity entity) { throw new UnsupportedOperationException(); }
	public record Conditions(Optional<LootContextPredicate> player, Optional<ItemPredicate> item, Optional<LootContextPredicate> entity) implements AbstractCriterion.Conditions {
		public static Codec<Conditions> CODEC;
		public static AdvancementCriterion<Conditions> createThrownItemPickedUpByEntity(LootContextPredicate player, Optional<ItemPredicate> item, Optional<LootContextPredicate> entity) { throw new UnsupportedOperationException(); }
		public static AdvancementCriterion<Conditions> createThrownItemPickedUpByPlayer(Optional<LootContextPredicate> playerPredicate, Optional<ItemPredicate> item, Optional<LootContextPredicate> entity) { throw new UnsupportedOperationException(); }
		public boolean test(ServerPlayerEntity player, ItemStack stack, LootContext entityContext) { throw new UnsupportedOperationException(); }
		public void validate(LootContextPredicateValidator validator) { throw new UnsupportedOperationException(); }
	}
}
