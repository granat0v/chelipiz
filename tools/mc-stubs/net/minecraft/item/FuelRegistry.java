package net.minecraft.item;

import it.unimi.dsi.fastutil.objects.Object2IntLinkedOpenHashMap;
import it.unimi.dsi.fastutil.objects.Object2IntSortedMap;
import net.minecraft.block.Blocks;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.registry.tag.ItemTags;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.resource.featuretoggle.FeatureSet;
import java.util.Collections;
import java.util.SequencedSet;

public class FuelRegistry {
	private Object2IntSortedMap<Item> fuelValues;
	public FuelRegistry(Object2IntSortedMap<Item> fuelValues) { throw new UnsupportedOperationException(); }
	public boolean isFuel(ItemStack stack) { throw new UnsupportedOperationException(); }
	public SequencedSet<Item> getFuelItems() { throw new UnsupportedOperationException(); }
	public int getFuelTicks(ItemStack stack) { throw new UnsupportedOperationException(); }
	public static FuelRegistry createDefault(RegistryWrapper.WrapperLookup registries, FeatureSet enabledFeatures) { throw new UnsupportedOperationException(); }
	public static FuelRegistry createDefault(RegistryWrapper.WrapperLookup registries, FeatureSet enabledFeatures, int itemSmeltTime) { throw new UnsupportedOperationException(); }
	public static class Builder {
		private RegistryWrapper<Item> itemLookup;
		private FeatureSet enabledFeatures;
		private Object2IntSortedMap<Item> fuelValues;
		public Builder(RegistryWrapper.WrapperLookup registries, FeatureSet enabledFeatures) { throw new UnsupportedOperationException(); }
		public FuelRegistry build() { throw new UnsupportedOperationException(); }
		public FuelRegistry.Builder remove(TagKey<Item> tag) { throw new UnsupportedOperationException(); }
		public FuelRegistry.Builder add(TagKey<Item> tag, int value) { throw new UnsupportedOperationException(); }
		public FuelRegistry.Builder add(ItemConvertible item, int value) { throw new UnsupportedOperationException(); }
		private void addIfEnabled(int value, Item item) { throw new UnsupportedOperationException(); }
		public Builder() {}
	}
	public FuelRegistry() {}
}
