package net.minecraft.data.tag.vanilla;

import net.minecraft.block.Block;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.data.DataOutput;
import net.minecraft.data.tag.ProvidedTagBuilder;
import net.minecraft.data.tag.ValueLookupTagProvider;
import net.minecraft.item.Item;
import net.minecraft.item.Items;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.registry.tag.ItemTags;
import net.minecraft.registry.tag.TagKey;
import java.util.Comparator;
import java.util.Objects;
import java.util.concurrent.CompletableFuture;

public class VanillaItemTagProvider extends ValueLookupTagProvider<Item> {
	public VanillaItemTagProvider(DataOutput output, CompletableFuture<RegistryWrapper.WrapperLookup> registriesFuture) { throw new UnsupportedOperationException(); }
	protected void configure(RegistryWrapper.WrapperLookup registries) { throw new UnsupportedOperationException(); }
	static class ItemTagBuilder implements ProvidedTagBuilder<Block, Block> {
		private ProvidedTagBuilder<Item, Item> parent;
		public ItemTagBuilder(ProvidedTagBuilder<Item, Item> parent) { throw new UnsupportedOperationException(); }
		public ProvidedTagBuilder<Block, Block> add(Block block) { throw new UnsupportedOperationException(); }
		public ProvidedTagBuilder<Block, Block> addOptional(Block block) { throw new UnsupportedOperationException(); }
		private static TagKey<Item> getItemTag(TagKey<Block> tag) { throw new UnsupportedOperationException(); }
		public ProvidedTagBuilder<Block, Block> addTag(TagKey<Block> tag) { throw new UnsupportedOperationException(); }
		public ProvidedTagBuilder<Block, Block> addOptionalTag(TagKey<Block> tag) { throw new UnsupportedOperationException(); }
		public ItemTagBuilder() {}
	}
	public VanillaItemTagProvider() {}
}
