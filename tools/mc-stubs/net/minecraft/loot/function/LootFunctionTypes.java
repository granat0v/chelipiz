package net.minecraft.loot.function;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import net.minecraft.item.ItemStack;
import net.minecraft.loot.context.LootContext;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.entry.RegistryElementCodec;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.util.Identifier;
import java.util.List;
import java.util.function.BiFunction;

public class LootFunctionTypes {
	public static BiFunction<ItemStack, LootContext, ItemStack> NOOP;
	public static Codec<LootFunction> BASE_CODEC;
	public static Codec<LootFunction> CODEC;
	public static Codec<RegistryEntry<LootFunction>> ENTRY_CODEC;
	public static LootFunctionType<SetCountLootFunction> SET_COUNT;
	public static LootFunctionType<SetItemLootFunction> SET_ITEM;
	public static LootFunctionType<EnchantWithLevelsLootFunction> ENCHANT_WITH_LEVELS;
	public static LootFunctionType<EnchantRandomlyLootFunction> ENCHANT_RANDOMLY;
	public static LootFunctionType<SetEnchantmentsLootFunction> SET_ENCHANTMENTS;
	public static LootFunctionType<SetCustomDataLootFunction> SET_CUSTOM_DATA;
	public static LootFunctionType<SetComponentsLootFunction> SET_COMPONENTS;
	public static LootFunctionType<FurnaceSmeltLootFunction> FURNACE_SMELT;
	public static LootFunctionType<EnchantedCountIncreaseLootFunction> ENCHANTED_COUNT_INCREASE;
	public static LootFunctionType<SetDamageLootFunction> SET_DAMAGE;
	public static LootFunctionType<SetAttributesLootFunction> SET_ATTRIBUTES;
	public static LootFunctionType<SetNameLootFunction> SET_NAME;
	public static LootFunctionType<ExplorationMapLootFunction> EXPLORATION_MAP;
	public static LootFunctionType<SetStewEffectLootFunction> SET_STEW_EFFECT;
	public static LootFunctionType<CopyNameLootFunction> COPY_NAME;
	public static LootFunctionType<SetContentsLootFunction> SET_CONTENTS;
	public static LootFunctionType<ModifyContentsLootFunction> MODIFY_CONTENTS;
	public static LootFunctionType<FilteredLootFunction> FILTERED;
	public static LootFunctionType<LimitCountLootFunction> LIMIT_COUNT;
	public static LootFunctionType<ApplyBonusLootFunction> APPLY_BONUS;
	public static LootFunctionType<SetLootTableLootFunction> SET_LOOT_TABLE;
	public static LootFunctionType<ExplosionDecayLootFunction> EXPLOSION_DECAY;
	public static LootFunctionType<SetLoreLootFunction> SET_LORE;
	public static LootFunctionType<FillPlayerHeadLootFunction> FILL_PLAYER_HEAD;
	public static LootFunctionType<CopyNbtLootFunction> COPY_CUSTOM_DATA;
	public static LootFunctionType<CopyStateLootFunction> COPY_STATE;
	public static LootFunctionType<SetBannerPatternLootFunction> SET_BANNER_PATTERN;
	public static LootFunctionType<SetPotionLootFunction> SET_POTION;
	public static LootFunctionType<SetInstrumentLootFunction> SET_INSTRUMENT;
	public static LootFunctionType<ReferenceLootFunction> REFERENCE;
	public static LootFunctionType<AndLootFunction> SEQUENCE;
	public static LootFunctionType<CopyComponentsLootFunction> COPY_COMPONENTS;
	public static LootFunctionType<SetFireworksLootFunction> SET_FIREWORKS;
	public static LootFunctionType<SetFireworkExplosionLootFunction> SET_FIREWORK_EXPLOSION;
	public static LootFunctionType<SetBookCoverLootFunction> SET_BOOK_COVER;
	public static LootFunctionType<SetWrittenBookPagesLootFunction> SET_WRITTEN_BOOK_PAGES;
	public static LootFunctionType<SetWritableBookPagesLootFunction> SET_WRITABLE_BOOK_PAGES;
	public static LootFunctionType<ToggleTooltipsLootFunction> TOGGLE_TOOLTIPS;
	public static LootFunctionType<SetOminousBottleAmplifierLootFunction> SET_OMINOUS_BOTTLE_AMPLIFIER;
	public static LootFunctionType<SetCustomModelDataLootFunction> SET_CUSTOM_MODEL_DATA;
	public static LootFunctionType<DiscardLootFunction> DISCARD;
	private static <T extends LootFunction>LootFunctionType<T> register(String id, MapCodec<T> codec) { throw new UnsupportedOperationException(); }
	public static BiFunction<ItemStack, LootContext, ItemStack> join(List<? extends BiFunction<ItemStack, LootContext, ItemStack>> terms) { throw new UnsupportedOperationException(); }
}
