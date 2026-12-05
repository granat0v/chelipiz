package net.minecraft.data.loottable.rebalance;

import net.minecraft.block.Blocks;
import net.minecraft.data.loottable.LootTableGenerator;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.enchantment.Enchantments;
import net.minecraft.item.Items;
import net.minecraft.loot.LootPool;
import net.minecraft.loot.LootTable;
import net.minecraft.loot.LootTables;
import net.minecraft.loot.entry.EmptyEntry;
import net.minecraft.loot.entry.ItemEntry;
import net.minecraft.loot.function.*;
import net.minecraft.loot.provider.number.ConstantLootNumberProvider;
import net.minecraft.loot.provider.number.UniformLootNumberProvider;
import net.minecraft.potion.Potions;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.registry.tag.InstrumentTags;
import java.util.function.BiConsumer;

public record TradeRebalanceChestLootTableGenerator(RegistryWrapper.WrapperLookup registries) implements LootTableGenerator {
	public void accept(BiConsumer<RegistryKey<LootTable>, LootTable.Builder> lootTableBiConsumer) { throw new UnsupportedOperationException(); }
	public LootTable.Builder createPillagerOutpostChestTableBuilder() { throw new UnsupportedOperationException(); }
	public LootTable.Builder createDesertPyramidChestTableBuilder() { throw new UnsupportedOperationException(); }
	public LootTable.Builder createAncientCityChestTableBuilder() { throw new UnsupportedOperationException(); }
	public LootTable.Builder createJungleTempleChestTableBuilder() { throw new UnsupportedOperationException(); }
}
