package net.minecraft.advancement.criterion;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.advancement.AdvancementCriterion;
import net.minecraft.item.Item;
import net.minecraft.item.ItemConvertible;
import net.minecraft.item.ItemStack;
import net.minecraft.predicate.entity.EntityPredicate;
import net.minecraft.predicate.entity.LootContextPredicate;
import net.minecraft.predicate.item.ItemPredicate;
import net.minecraft.registry.RegistryEntryLookup;
import net.minecraft.server.network.ServerPlayerEntity;
import java.util.Optional;

public class ShotCrossbowCriterion extends AbstractCriterion<ShotCrossbowCriterion.Conditions> {
	public Codec<Conditions> getConditionsCodec() { throw new UnsupportedOperationException(); }
	public void trigger(ServerPlayerEntity player, ItemStack stack) { throw new UnsupportedOperationException(); }
	public record Conditions(Optional<LootContextPredicate> player, Optional<ItemPredicate> item) implements AbstractCriterion.Conditions {
		public static Codec<Conditions> CODEC;
		public static AdvancementCriterion<Conditions> create(Optional<ItemPredicate> item) { throw new UnsupportedOperationException(); }
		public static AdvancementCriterion<Conditions> create(RegistryEntryLookup<Item> itemRegistry, ItemConvertible item) { throw new UnsupportedOperationException(); }
		public boolean matches(ItemStack stack) { throw new UnsupportedOperationException(); }
	}
}
