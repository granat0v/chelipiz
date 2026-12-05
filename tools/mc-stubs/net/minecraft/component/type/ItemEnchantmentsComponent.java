package net.minecraft.component.type;

import com.mojang.serialization.Codec;
import it.unimi.dsi.fastutil.objects.Object2IntMap;
import it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap;
import net.minecraft.component.ComponentsAccess;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.item.Item;
import net.minecraft.item.tooltip.TooltipAppender;
import net.minecraft.item.tooltip.TooltipType;
import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.registry.entry.RegistryEntryList;
import net.minecraft.registry.tag.EnchantmentTags;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.text.Text;
import org.jspecify.annotations.Nullable;
import java.util.Collections;
import java.util.Optional;
import java.util.Set;
import java.util.function.Consumer;
import java.util.function.Predicate;

public class ItemEnchantmentsComponent implements TooltipAppender {
	private static int MIN_VALID_LEVEL;
	private static int MAX_VALID_LEVEL;
	public static ItemEnchantmentsComponent DEFAULT;
	private static Codec<Integer> ENCHANTMENT_LEVEL_CODEC;
	public static Codec<ItemEnchantmentsComponent> CODEC;
	public static PacketCodec<RegistryByteBuf, ItemEnchantmentsComponent> PACKET_CODEC;
	public Object2IntOpenHashMap<RegistryEntry<Enchantment>> enchantments;
	public ItemEnchantmentsComponent(Object2IntOpenHashMap<RegistryEntry<Enchantment>> enchantments) { throw new UnsupportedOperationException(); }
	public int getLevel(RegistryEntry<Enchantment> enchantment) { throw new UnsupportedOperationException(); }
	public void appendTooltip(Item.TooltipContext context, Consumer<Text> textConsumer, TooltipType type, ComponentsAccess components) { throw new UnsupportedOperationException(); }
	private static <T>RegistryEntryList<T> getTooltipOrderList(RegistryWrapper.WrapperLookup registries, RegistryKey<Registry<T>> registryRef, TagKey<T> tooltipOrderTag) { throw new UnsupportedOperationException(); }
	public Set<RegistryEntry<Enchantment>> getEnchantments() { throw new UnsupportedOperationException(); }
	public Set<Object2IntMap.Entry<RegistryEntry<Enchantment>>> getEnchantmentEntries() { throw new UnsupportedOperationException(); }
	public int getSize() { throw new UnsupportedOperationException(); }
	public boolean isEmpty() { throw new UnsupportedOperationException(); }
	public boolean equals(Object o) { throw new UnsupportedOperationException(); }
	public int hashCode() { throw new UnsupportedOperationException(); }
	public String toString() { throw new UnsupportedOperationException(); }
	public static class Builder {
		private Object2IntOpenHashMap<RegistryEntry<Enchantment>> enchantments;
		public Builder(ItemEnchantmentsComponent enchantmentsComponent) { throw new UnsupportedOperationException(); }
		public void set(RegistryEntry<Enchantment> enchantment, int level) { throw new UnsupportedOperationException(); }
		public void add(RegistryEntry<Enchantment> enchantment, int level) { throw new UnsupportedOperationException(); }
		public void remove(Predicate<RegistryEntry<Enchantment>> predicate) { throw new UnsupportedOperationException(); }
		public int getLevel(RegistryEntry<Enchantment> enchantment) { throw new UnsupportedOperationException(); }
		public Set<RegistryEntry<Enchantment>> getEnchantments() { throw new UnsupportedOperationException(); }
		public ItemEnchantmentsComponent build() { throw new UnsupportedOperationException(); }
		public Builder() {}
	}
	public ItemEnchantmentsComponent() {}
}
