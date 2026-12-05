package net.minecraft.village;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
import net.minecraft.block.Block;
import net.minecraft.block.Blocks;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.DyedColorComponent;
import net.minecraft.component.type.PotionContentsComponent;
import net.minecraft.component.type.SuspiciousStewEffectsComponent;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.enchantment.EnchantmentLevelEntry;
import net.minecraft.enchantment.provider.EnchantmentProvider;
import net.minecraft.enchantment.provider.TradeRebalanceEnchantmentProviders;
import net.minecraft.entity.Entity;
import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.item.*;
import net.minecraft.item.map.MapDecorationType;
import net.minecraft.item.map.MapDecorationTypes;
import net.minecraft.item.map.MapState;
import net.minecraft.potion.Potion;
import net.minecraft.potion.Potions;
import net.minecraft.registry.DynamicRegistryManager;
import net.minecraft.registry.Registries;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.registry.entry.RegistryEntryList;
import net.minecraft.registry.tag.EnchantmentTags;
import net.minecraft.registry.tag.ItemTags;
import net.minecraft.registry.tag.StructureTags;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.text.Text;
import net.minecraft.util.DyeColor;
import net.minecraft.util.Util;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.gen.structure.Structure;
import org.apache.commons.lang3.tuple.Pair;
import org.jspecify.annotations.Nullable;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

public class TradeOffers {
	private static int DEFAULT_MAX_USES;
	private static int COMMON_MAX_USES;
	private static int RARE_MAX_USES;
	private static int NOVICE_SELL_EXPERIENCE;
	private static int NOVICE_BUY_EXPERIENCE;
	private static int APPRENTICE_SELL_EXPERIENCE;
	private static int APPRENTICE_BUY_EXPERIENCE;
	private static int JOURNEYMAN_SELL_EXPERIENCE;
	private static int JOURNEYMAN_BUY_EXPERIENCE;
	private static int EXPERT_SELL_EXPERIENCE;
	private static int EXPERT_BUY_EXPERIENCE;
	private static int MASTER_TRADE_EXPERIENCE;
	private static float LOW_PRICE_MULTIPLIER;
	private static float HIGH_PRICE_MULTIPLIER;
	public static Map<RegistryKey<VillagerProfession>, Int2ObjectMap<TradeOffers.Factory[]>> PROFESSION_TO_LEVELED_TRADE;
	public static List<Pair<TradeOffers.Factory[], Integer>> WANDERING_TRADER_TRADES;
	public static Map<RegistryKey<VillagerProfession>, Int2ObjectMap<TradeOffers.Factory[]>> REBALANCED_PROFESSION_TO_LEVELED_TRADE;
	private static TradeOffers.Factory createLibrarianTradeFactory(int experience) { throw new UnsupportedOperationException(); }
	private static TradeOffers.Factory createMasterLibrarianTradeFactory() { throw new UnsupportedOperationException(); }
	private static Int2ObjectMap<TradeOffers.Factory[]> copyToFastUtilMap(ImmutableMap<Integer, TradeOffers.Factory[]> map) { throw new UnsupportedOperationException(); }
	private static TradedItem createPotion(RegistryEntry<Potion> potion) { throw new UnsupportedOperationException(); }
	private static ItemStack createPotionStack(RegistryEntry<Potion> potion) { throw new UnsupportedOperationException(); }
	public static class BuyItemFactory implements TradeOffers.Factory {
		private TradedItem stack;
		private int maxUses;
		private int experience;
		private int price;
		private float multiplier;
		public BuyItemFactory(ItemConvertible item, int maxUses, int experience, int price) { throw new UnsupportedOperationException(); }
		public BuyItemFactory(ItemConvertible item, int count, int maxUses, int experience, int price) { throw new UnsupportedOperationException(); }
		public BuyItemFactory(TradedItem stack, int count, int maxUses, int experience) { throw new UnsupportedOperationException(); }
		public TradeOffer create(ServerWorld world, Entity entity, Random random) { throw new UnsupportedOperationException(); }
		public BuyItemFactory() {}
	}
	static class EmptyFactory implements TradeOffers.Factory {
		public EmptyFactory() { throw new UnsupportedOperationException(); }
		public TradeOffer create(ServerWorld world, Entity entity, Random random) { throw new UnsupportedOperationException(); }
	}
	public static class EnchantBookFactory implements TradeOffers.Factory {
		private int experience;
		private TagKey<Enchantment> possibleEnchantments;
		private int minLevel;
		private int maxLevel;
		public EnchantBookFactory(int experience, TagKey<Enchantment> possibleEnchantments) { throw new UnsupportedOperationException(); }
		public EnchantBookFactory(int experience, int minLevel, int maxLevel, TagKey<Enchantment> possibleEnchantments) { throw new UnsupportedOperationException(); }
		public TradeOffer create(ServerWorld world, Entity entity, Random random) { throw new UnsupportedOperationException(); }
		public EnchantBookFactory() {}
	}
	public interface Factory {
		TradeOffer create(ServerWorld world, Entity entity, Random random);
	}
	public static class ProcessItemFactory implements TradeOffers.Factory {
		private TradedItem toBeProcessed;
		private int price;
		private ItemStack processed;
		private int maxUses;
		private int experience;
		private float multiplier;
		private Optional<RegistryKey<EnchantmentProvider>> enchantmentProviderKey;
		public ProcessItemFactory(ItemConvertible item, int count, int price, Item processed, int processedCount, int maxUses, int experience, float multiplier) { throw new UnsupportedOperationException(); }
		public ProcessItemFactory(ItemConvertible item, int count, int price, ItemStack processed, int processedCount, int maxUses, int experience, float multiplier) { throw new UnsupportedOperationException(); }
		public ProcessItemFactory(ItemConvertible item, int count, int price, ItemConvertible processed, int processedCount, int maxUses, int experience, float multiplier, RegistryKey<EnchantmentProvider> enchantmentProviderKey) { throw new UnsupportedOperationException(); }
		public ProcessItemFactory(TradedItem toBeProcessed, int count, ItemStack processed, int maxUses, int processedCount, float multiplier, Optional<RegistryKey<EnchantmentProvider>> enchantmentProviderKey) { throw new UnsupportedOperationException(); }
		public TradeOffer create(ServerWorld world, Entity entity, Random random) { throw new UnsupportedOperationException(); }
		public ProcessItemFactory() {}
	}
	public static class SellDyedArmorFactory implements TradeOffers.Factory {
		private Item sell;
		private int price;
		private int maxUses;
		private int experience;
		public SellDyedArmorFactory(Item item, int price) { throw new UnsupportedOperationException(); }
		public SellDyedArmorFactory(Item item, int price, int maxUses, int experience) { throw new UnsupportedOperationException(); }
		public TradeOffer create(ServerWorld world, Entity entity, Random random) { throw new UnsupportedOperationException(); }
		private static DyeItem getDye(Random random) { throw new UnsupportedOperationException(); }
		public SellDyedArmorFactory() {}
	}
	public static class SellEnchantedToolFactory implements TradeOffers.Factory {
		private ItemStack tool;
		private int basePrice;
		private int maxUses;
		private int experience;
		private float multiplier;
		public SellEnchantedToolFactory(Item item, int basePrice, int maxUses, int experience) { throw new UnsupportedOperationException(); }
		public SellEnchantedToolFactory(Item item, int basePrice, int maxUses, int experience, float multiplier) { throw new UnsupportedOperationException(); }
		public TradeOffer create(ServerWorld world, Entity entity, Random random) { throw new UnsupportedOperationException(); }
		public SellEnchantedToolFactory() {}
	}
	public static class SellItemFactory implements TradeOffers.Factory {
		private ItemStack sell;
		private int price;
		private int maxUses;
		private int experience;
		private float multiplier;
		private Optional<RegistryKey<EnchantmentProvider>> enchantmentProviderKey;
		public SellItemFactory(Block block, int price, int count, int maxUses, int experience) { throw new UnsupportedOperationException(); }
		public SellItemFactory(Item item, int price, int count, int experience) { throw new UnsupportedOperationException(); }
		public SellItemFactory(Item item, int price, int count, int maxUses, int experience) { throw new UnsupportedOperationException(); }
		public SellItemFactory(ItemStack stack, int price, int count, int maxUses, int experience) { throw new UnsupportedOperationException(); }
		public SellItemFactory(Item item, int price, int count, int maxUses, int experience, float multiplier) { throw new UnsupportedOperationException(); }
		public SellItemFactory(Item item, int price, int count, int maxUses, int experience, float multiplier, RegistryKey<EnchantmentProvider> enchantmentProviderKey) { throw new UnsupportedOperationException(); }
		public SellItemFactory(ItemStack stack, int price, int count, int maxUses, int experience, float multiplier) { throw new UnsupportedOperationException(); }
		public SellItemFactory(ItemStack sell, int price, int count, int maxUses, int experience, float multiplier, Optional<RegistryKey<EnchantmentProvider>> enchantmentProviderKey) { throw new UnsupportedOperationException(); }
		public TradeOffer create(ServerWorld world, Entity entity, Random random) { throw new UnsupportedOperationException(); }
		public SellItemFactory() {}
	}
	public static class SellMapFactory implements TradeOffers.Factory {
		private int price;
		private TagKey<Structure> structure;
		private String nameKey;
		private RegistryEntry<MapDecorationType> decoration;
		private int maxUses;
		private int experience;
		public SellMapFactory(int price, TagKey<Structure> structure, String nameKey, RegistryEntry<MapDecorationType> decoration, int maxUses, int experience) { throw new UnsupportedOperationException(); }
		public TradeOffer create(ServerWorld world, Entity entity, Random random) { throw new UnsupportedOperationException(); }
		public SellMapFactory() {}
	}
	public static class SellPotionHoldingItemFactory implements TradeOffers.Factory {
		private ItemStack sell;
		private int sellCount;
		private int price;
		private int maxUses;
		private int experience;
		private Item secondBuy;
		private int secondCount;
		private float priceMultiplier;
		public SellPotionHoldingItemFactory(Item arrow, int secondCount, Item tippedArrow, int sellCount, int price, int maxUses, int experience) { throw new UnsupportedOperationException(); }
		public TradeOffer create(ServerWorld world, Entity entity, Random random) { throw new UnsupportedOperationException(); }
		public SellPotionHoldingItemFactory() {}
	}
	public static class SellSuspiciousStewFactory implements TradeOffers.Factory {
		private SuspiciousStewEffectsComponent stewEffects;
		private int experience;
		private float multiplier;
		public SellSuspiciousStewFactory(RegistryEntry<StatusEffect> effect, int duration, int experience) { throw new UnsupportedOperationException(); }
		public SellSuspiciousStewFactory(SuspiciousStewEffectsComponent stewEffects, int experience, float multiplier) { throw new UnsupportedOperationException(); }
		public TradeOffer create(ServerWorld world, Entity entity, Random random) { throw new UnsupportedOperationException(); }
		public SellSuspiciousStewFactory() {}
	}
	public static class TypeAwareBuyForOneEmeraldFactory implements TradeOffers.Factory {
		private Map<RegistryKey<VillagerType>, Item> map;
		private int count;
		private int maxUses;
		private int experience;
		public TypeAwareBuyForOneEmeraldFactory(int count, int maxUses, int experience, Map<RegistryKey<VillagerType>, Item> map) { throw new UnsupportedOperationException(); }
		public TradeOffer create(ServerWorld world, Entity entity, Random random) { throw new UnsupportedOperationException(); }
		public TypeAwareBuyForOneEmeraldFactory() {}
	}
	public record TypedWrapperFactory(Map<RegistryKey<VillagerType>, TradeOffers.Factory> typeToFactory) implements TradeOffers.Factory {
		public static TradeOffers.TypedWrapperFactory of(TradeOffers.Factory factory, RegistryKey<VillagerType>... types) { throw new UnsupportedOperationException(); }
		public TradeOffer create(ServerWorld world, Entity entity, Random random) { throw new UnsupportedOperationException(); }
	}
}
