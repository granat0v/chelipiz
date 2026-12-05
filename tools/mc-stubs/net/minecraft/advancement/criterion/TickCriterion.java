package net.minecraft.advancement.criterion;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.advancement.AdvancementCriterion;
import net.minecraft.block.Block;
import net.minecraft.item.Item;
import net.minecraft.predicate.BlockPredicate;
import net.minecraft.predicate.entity.EntityEquipmentPredicate;
import net.minecraft.predicate.entity.EntityPredicate;
import net.minecraft.predicate.entity.LocationPredicate;
import net.minecraft.predicate.entity.LootContextPredicate;
import net.minecraft.predicate.item.ItemPredicate;
import net.minecraft.registry.RegistryEntryLookup;
import net.minecraft.server.network.ServerPlayerEntity;
import java.util.Optional;

public class TickCriterion extends AbstractCriterion<TickCriterion.Conditions> {
	public Codec<Conditions> getConditionsCodec() { throw new UnsupportedOperationException(); }
	public void trigger(ServerPlayerEntity player) { throw new UnsupportedOperationException(); }
	public record Conditions(Optional<LootContextPredicate> player) implements AbstractCriterion.Conditions {
		public static Codec<Conditions> CODEC;
		public static AdvancementCriterion<Conditions> createLocation(LocationPredicate.Builder location) { throw new UnsupportedOperationException(); }
		public static AdvancementCriterion<Conditions> createLocation(EntityPredicate.Builder entity) { throw new UnsupportedOperationException(); }
		public static AdvancementCriterion<Conditions> createLocation(Optional<EntityPredicate> entity) { throw new UnsupportedOperationException(); }
		public static AdvancementCriterion<Conditions> createSleptInBed() { throw new UnsupportedOperationException(); }
		public static AdvancementCriterion<Conditions> createHeroOfTheVillage() { throw new UnsupportedOperationException(); }
		public static AdvancementCriterion<Conditions> createAvoidVibration() { throw new UnsupportedOperationException(); }
		public static AdvancementCriterion<Conditions> createTick() { throw new UnsupportedOperationException(); }
		public static AdvancementCriterion<Conditions> createLocation(RegistryEntryLookup<Block> blockRegistry, RegistryEntryLookup<Item> itemRegistry, Block steppingOn, Item boots) { throw new UnsupportedOperationException(); }
	}
}
