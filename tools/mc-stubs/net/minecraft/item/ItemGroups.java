package net.minecraft.item;

import com.mojang.datafixers.util.Pair;
import net.minecraft.block.Blocks;
import net.minecraft.block.LightBlock;
import net.minecraft.block.SuspiciousStewIngredient;
import net.minecraft.block.TestBlock;
import net.minecraft.block.enums.TestBlockMode;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.FireworksComponent;
import net.minecraft.component.type.OminousBottleAmplifierComponent;
import net.minecraft.component.type.PotionContentsComponent;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.enchantment.EnchantmentLevelEntry;
import net.minecraft.entity.decoration.painting.PaintingVariant;
import net.minecraft.nbt.NbtElement;
import net.minecraft.nbt.NbtOps;
import net.minecraft.potion.Potion;
import net.minecraft.registry.*;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.registry.tag.InstrumentTags;
import net.minecraft.registry.tag.PaintingVariantTags;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.resource.featuretoggle.FeatureSet;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import net.minecraft.village.raid.Raid;
import org.jspecify.annotations.Nullable;
import java.util.*;
import java.util.function.Predicate;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class ItemGroups {
	private static int MAX_OMINOUS_BOTTLE_AMPLIFIER;
	private static Identifier INVENTORY_TAB_TEXTURE_ID;
	private static Identifier ITEM_SEARCH_TAB_TEXTURE_ID;
	public static RegistryKey<ItemGroup> BUILDING_BLOCKS;
	public static RegistryKey<ItemGroup> COLORED_BLOCKS;
	public static RegistryKey<ItemGroup> NATURAL;
	public static RegistryKey<ItemGroup> FUNCTIONAL;
	public static RegistryKey<ItemGroup> REDSTONE;
	public static RegistryKey<ItemGroup> HOTBAR;
	public static RegistryKey<ItemGroup> SEARCH;
	public static RegistryKey<ItemGroup> TOOLS;
	public static RegistryKey<ItemGroup> COMBAT;
	public static RegistryKey<ItemGroup> FOOD_AND_DRINK;
	public static RegistryKey<ItemGroup> INGREDIENTS;
	public static RegistryKey<ItemGroup> SPAWN_EGGS;
	public static RegistryKey<ItemGroup> OPERATOR;
	public static RegistryKey<ItemGroup> INVENTORY;
	private static Comparator<RegistryEntry<PaintingVariant>> PAINTING_VARIANT_COMPARATOR;
	private static ItemGroup.DisplayContext displayContext;
	private static RegistryKey<ItemGroup> register(String id) { throw new UnsupportedOperationException(); }
	public static ItemGroup registerAndGetDefault(Registry<ItemGroup> registry) { throw new UnsupportedOperationException(); }
	public static void collect() { throw new UnsupportedOperationException(); }
	public static ItemGroup getDefaultTab() { throw new UnsupportedOperationException(); }
	private static void addPotions(ItemGroup.Entries entries, RegistryWrapper<Potion> registryWrapper, Item item, ItemGroup.StackVisibility visibility, FeatureSet enabledFeatures) { throw new UnsupportedOperationException(); }
	private static void addMaxLevelEnchantedBooks(ItemGroup.Entries entries, RegistryWrapper<Enchantment> registryWrapper, ItemGroup.StackVisibility stackVisibility) { throw new UnsupportedOperationException(); }
	private static void addAllLevelEnchantedBooks(ItemGroup.Entries entries, RegistryWrapper<Enchantment> registryWrapper, ItemGroup.StackVisibility stackVisibility) { throw new UnsupportedOperationException(); }
	private static void addInstruments(ItemGroup.Entries entries, RegistryWrapper<Instrument> registryWrapper, Item item, TagKey<Instrument> instrumentTag, ItemGroup.StackVisibility visibility) { throw new UnsupportedOperationException(); }
	private static void addSuspiciousStews(ItemGroup.Entries entries, ItemGroup.StackVisibility visibility) { throw new UnsupportedOperationException(); }
	private static void addOminousBottles(ItemGroup.Entries entries, ItemGroup.StackVisibility visibility) { throw new UnsupportedOperationException(); }
	private static void addFireworkRockets(ItemGroup.Entries entries, ItemGroup.StackVisibility visibility) { throw new UnsupportedOperationException(); }
	private static void addPaintings(ItemGroup.Entries entries, RegistryWrapper.WrapperLookup registries, RegistryWrapper.Impl<PaintingVariant> registryWrapper, Predicate<RegistryEntry<PaintingVariant>> filter, ItemGroup.StackVisibility stackVisibility) { throw new UnsupportedOperationException(); }
	public static List<ItemGroup> getGroupsToDisplay() { throw new UnsupportedOperationException(); }
	public static List<ItemGroup> getGroups() { throw new UnsupportedOperationException(); }
	private static Stream<ItemGroup> stream() { throw new UnsupportedOperationException(); }
	public static ItemGroup getSearchGroup() { throw new UnsupportedOperationException(); }
	private static void updateEntries(ItemGroup.DisplayContext displayContext) { throw new UnsupportedOperationException(); }
	public static boolean updateDisplayContext(FeatureSet enabledFeatures, boolean operatorEnabled, RegistryWrapper.WrapperLookup registries) { throw new UnsupportedOperationException(); }
}
