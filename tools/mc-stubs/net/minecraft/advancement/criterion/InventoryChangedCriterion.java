package net.minecraft.advancement.criterion;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import net.minecraft.advancement.AdvancementCriterion;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.ItemConvertible;
import net.minecraft.item.ItemStack;
import net.minecraft.predicate.NumberRange;
import net.minecraft.predicate.component.ComponentsPredicate;
import net.minecraft.predicate.entity.EntityPredicate;
import net.minecraft.predicate.entity.LootContextPredicate;
import net.minecraft.predicate.item.ItemPredicate;
import net.minecraft.registry.entry.RegistryEntryList;
import net.minecraft.server.network.ServerPlayerEntity;
import java.util.List;
import java.util.Optional;
import java.util.stream.Stream;

public class InventoryChangedCriterion extends AbstractCriterion<InventoryChangedCriterion.Conditions> {
	public Codec<Conditions> getConditionsCodec() { throw new UnsupportedOperationException(); }
	public void trigger(ServerPlayerEntity player, PlayerInventory inventory, ItemStack stack) { throw new UnsupportedOperationException(); }
	private void trigger(ServerPlayerEntity player, PlayerInventory inventory, ItemStack stack, int full, int empty, int occupied) { throw new UnsupportedOperationException(); }
	public record Conditions(Optional<LootContextPredicate> player, Slots slots, List<ItemPredicate> items) implements AbstractCriterion.Conditions {
		public static Codec<Conditions> CODEC;
		public static AdvancementCriterion<Conditions> items(ItemPredicate.Builder... items) { throw new UnsupportedOperationException(); }
		public static AdvancementCriterion<Conditions> items(ItemPredicate... items) { throw new UnsupportedOperationException(); }
		public static AdvancementCriterion<Conditions> items(ItemConvertible... items) { throw new UnsupportedOperationException(); }
		public boolean matches(PlayerInventory inventory, ItemStack stack, int full, int empty, int occupied) { throw new UnsupportedOperationException(); }
		public record Slots(NumberRange.IntRange occupied, NumberRange.IntRange full, NumberRange.IntRange empty) {
			public static Codec<Slots> CODEC;
			public static Slots ANY;
			public boolean test(int full, int empty, int occupied) { throw new UnsupportedOperationException(); }
		}
	}
}
