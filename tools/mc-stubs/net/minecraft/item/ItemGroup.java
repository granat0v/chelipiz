package net.minecraft.item;

import net.minecraft.registry.Registries;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.resource.featuretoggle.FeatureSet;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import org.jspecify.annotations.Nullable;
import java.util.Collection;
import java.util.Set;
import java.util.function.Supplier;

public class ItemGroup {
	static Identifier ITEMS;
	private Text displayName;
	public Identifier texture;
	public boolean scrollbar;
	public boolean renderName;
	public boolean special;
	private ItemGroup.Row row;
	private int column;
	private ItemGroup.Type type;
	private ItemStack icon;
	private Collection<ItemStack> displayStacks;
	private Set<ItemStack> searchTabStacks;
	private Supplier<ItemStack> iconSupplier;
	private ItemGroup.EntryCollector entryCollector;
	public ItemGroup(ItemGroup.Row row, int column, ItemGroup.Type type, Text displayName, Supplier<ItemStack> iconSupplier, ItemGroup.EntryCollector entryCollector) { throw new UnsupportedOperationException(); }
	public static Identifier getTabTextureId(String name) { throw new UnsupportedOperationException(); }
	public static ItemGroup.Builder create(ItemGroup.Row location, int column) { throw new UnsupportedOperationException(); }
	public Text getDisplayName() { throw new UnsupportedOperationException(); }
	public ItemStack getIcon() { throw new UnsupportedOperationException(); }
	public Identifier getTexture() { throw new UnsupportedOperationException(); }
	public boolean shouldRenderName() { throw new UnsupportedOperationException(); }
	public boolean hasScrollbar() { throw new UnsupportedOperationException(); }
	public int getColumn() { throw new UnsupportedOperationException(); }
	public ItemGroup.Row getRow() { throw new UnsupportedOperationException(); }
	public boolean hasStacks() { throw new UnsupportedOperationException(); }
	public boolean shouldDisplay() { throw new UnsupportedOperationException(); }
	public boolean isSpecial() { throw new UnsupportedOperationException(); }
	public ItemGroup.Type getType() { throw new UnsupportedOperationException(); }
	public void updateEntries(ItemGroup.DisplayContext displayContext) { throw new UnsupportedOperationException(); }
	public Collection<ItemStack> getDisplayStacks() { throw new UnsupportedOperationException(); }
	public Collection<ItemStack> getSearchTabStacks() { throw new UnsupportedOperationException(); }
	public boolean contains(ItemStack stack) { throw new UnsupportedOperationException(); }
	public static class Builder {
		private static ItemGroup.EntryCollector EMPTY_ENTRIES;
		private ItemGroup.Row row;
		private int column;
		private Text displayName;
		private Supplier<ItemStack> iconSupplier;
		private ItemGroup.EntryCollector entryCollector;
		private boolean scrollbar;
		private boolean renderName;
		private boolean special;
		private ItemGroup.Type type;
		private Identifier texture;
		public Builder(ItemGroup.Row row, int column) { throw new UnsupportedOperationException(); }
		public ItemGroup.Builder displayName(Text displayName) { throw new UnsupportedOperationException(); }
		public ItemGroup.Builder icon(Supplier<ItemStack> iconSupplier) { throw new UnsupportedOperationException(); }
		public ItemGroup.Builder entries(ItemGroup.EntryCollector entryCollector) { throw new UnsupportedOperationException(); }
		public ItemGroup.Builder special() { throw new UnsupportedOperationException(); }
		public ItemGroup.Builder noRenderedName() { throw new UnsupportedOperationException(); }
		public ItemGroup.Builder noScrollbar() { throw new UnsupportedOperationException(); }
		protected ItemGroup.Builder type(ItemGroup.Type type) { throw new UnsupportedOperationException(); }
		public ItemGroup.Builder texture(Identifier texture) { throw new UnsupportedOperationException(); }
		public ItemGroup build() { throw new UnsupportedOperationException(); }
		public Builder() {}
	}
	public record DisplayContext(FeatureSet enabledFeatures, boolean hasPermissions, RegistryWrapper.WrapperLookup lookup) {
		public boolean doesNotMatch(FeatureSet enabledFeatures, boolean hasPermissions, RegistryWrapper.WrapperLookup registries) { throw new UnsupportedOperationException(); }
	}
	public interface Entries {
		void add(ItemStack stack, ItemGroup.StackVisibility visibility);
		default void add(ItemStack stack) { throw new UnsupportedOperationException(); }
		default void add(ItemConvertible item, ItemGroup.StackVisibility visibility) { throw new UnsupportedOperationException(); }
		default void add(ItemConvertible item) { throw new UnsupportedOperationException(); }
		default void addAll(Collection<ItemStack> stacks, ItemGroup.StackVisibility visibility) { throw new UnsupportedOperationException(); }
		default void addAll(Collection<ItemStack> stacks) { throw new UnsupportedOperationException(); }
	}
	static class EntriesImpl implements ItemGroup.Entries {
		public Collection<ItemStack> parentTabStacks;
		public Set<ItemStack> searchTabStacks;
		private ItemGroup group;
		private FeatureSet enabledFeatures;
		public EntriesImpl(ItemGroup group, FeatureSet enabledFeatures) { throw new UnsupportedOperationException(); }
		public void add(ItemStack stack, ItemGroup.StackVisibility visibility) { throw new UnsupportedOperationException(); }
		public EntriesImpl() {}
	}
	public interface EntryCollector {
		void accept(ItemGroup.DisplayContext displayContext, ItemGroup.Entries entries);
	}
	public enum Row {
		TOP, BOTTOM;
	}
	public enum StackVisibility {
		PARENT_AND_SEARCH_TABS, PARENT_TAB_ONLY, SEARCH_TAB_ONLY;
	}
	public enum Type {
		CATEGORY, INVENTORY, HOTBAR, SEARCH;
	}
	public ItemGroup() {}
}
