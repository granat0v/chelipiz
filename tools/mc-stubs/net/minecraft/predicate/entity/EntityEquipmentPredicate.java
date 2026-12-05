package net.minecraft.predicate.entity;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.block.entity.BannerPattern;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.LivingEntity;
import net.minecraft.item.Item;
import net.minecraft.item.Items;
import net.minecraft.predicate.component.ComponentMapPredicate;
import net.minecraft.predicate.component.ComponentsPredicate;
import net.minecraft.predicate.item.ItemPredicate;
import net.minecraft.registry.RegistryEntryLookup;
import net.minecraft.village.raid.Raid;
import org.jspecify.annotations.Nullable;
import java.util.Optional;

public record EntityEquipmentPredicate(Optional<ItemPredicate> head, Optional<ItemPredicate> chest, Optional<ItemPredicate> legs, Optional<ItemPredicate> feet, Optional<ItemPredicate> body, Optional<ItemPredicate> mainhand, Optional<ItemPredicate> offhand) {
	public static Codec<EntityEquipmentPredicate> CODEC;
	public static EntityEquipmentPredicate ominousBannerOnHead(RegistryEntryLookup<Item> itemLookup, RegistryEntryLookup<BannerPattern> bannerPatternLookup) { throw new UnsupportedOperationException(); }
	public boolean test(Entity entity) { throw new UnsupportedOperationException(); }
	public static class Builder {
		private Optional<ItemPredicate> head;
		private Optional<ItemPredicate> chest;
		private Optional<ItemPredicate> legs;
		private Optional<ItemPredicate> feet;
		private Optional<ItemPredicate> body;
		private Optional<ItemPredicate> mainhand;
		private Optional<ItemPredicate> offhand;
		public static EntityEquipmentPredicate.Builder create() { throw new UnsupportedOperationException(); }
		public EntityEquipmentPredicate.Builder head(ItemPredicate.Builder item) { throw new UnsupportedOperationException(); }
		public EntityEquipmentPredicate.Builder chest(ItemPredicate.Builder item) { throw new UnsupportedOperationException(); }
		public EntityEquipmentPredicate.Builder legs(ItemPredicate.Builder item) { throw new UnsupportedOperationException(); }
		public EntityEquipmentPredicate.Builder feet(ItemPredicate.Builder item) { throw new UnsupportedOperationException(); }
		public EntityEquipmentPredicate.Builder body(ItemPredicate.Builder item) { throw new UnsupportedOperationException(); }
		public EntityEquipmentPredicate.Builder mainhand(ItemPredicate.Builder item) { throw new UnsupportedOperationException(); }
		public EntityEquipmentPredicate.Builder offhand(ItemPredicate.Builder item) { throw new UnsupportedOperationException(); }
		public EntityEquipmentPredicate build() { throw new UnsupportedOperationException(); }
	}
}
