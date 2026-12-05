package net.minecraft.data.loottable.vanilla;

import net.minecraft.block.Blocks;
import net.minecraft.data.loottable.LootTableGenerator;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.enchantment.Enchantments;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.item.Items;
import net.minecraft.item.map.MapDecorationTypes;
import net.minecraft.loot.LootPool;
import net.minecraft.loot.LootTable;
import net.minecraft.loot.LootTables;
import net.minecraft.loot.condition.RandomChanceLootCondition;
import net.minecraft.loot.entry.EmptyEntry;
import net.minecraft.loot.entry.ItemEntry;
import net.minecraft.loot.entry.LootTableEntry;
import net.minecraft.loot.function.*;
import net.minecraft.loot.provider.number.ConstantLootNumberProvider;
import net.minecraft.loot.provider.number.UniformLootNumberProvider;
import net.minecraft.potion.Potions;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.registry.entry.RegistryEntryList;
import net.minecraft.registry.tag.InstrumentTags;
import net.minecraft.registry.tag.StructureTags;
import net.minecraft.text.Text;
import java.util.function.BiConsumer;

public record VanillaChestLootTableGenerator(RegistryWrapper.WrapperLookup registries) implements LootTableGenerator {
	public void accept(BiConsumer<RegistryKey<LootTable>, LootTable.Builder> lootTableBiConsumer) { throw new UnsupportedOperationException(); }
	public void acceptTrialSpawnerTables(BiConsumer<RegistryKey<LootTable>, LootTable.Builder> lootTableBiConsumer) { throw new UnsupportedOperationException(); }
	public LootTable.Builder createShipwreckSupplyChestTableBuilder() { throw new UnsupportedOperationException(); }
	public LootTable.Builder createShipwreckMapChestTableBuilder() { throw new UnsupportedOperationException(); }
	public LootTable.Builder createBastionHoglinStableChestTableBuilder() { throw new UnsupportedOperationException(); }
	public LootTable.Builder createBastionBridgeChestTableBuilder() { throw new UnsupportedOperationException(); }
	public LootTable.Builder createEndCityTreasureChestTableBuilder() { throw new UnsupportedOperationException(); }
	public LootTable.Builder createNetherBridgeChestTableBuilder() { throw new UnsupportedOperationException(); }
	public LootTable.Builder createBastionTreasureChestTableBuilder() { throw new UnsupportedOperationException(); }
	public LootTable.Builder createBastionOtherChestTableBuilder() { throw new UnsupportedOperationException(); }
	public LootTable.Builder createWoodlandMansionChestTableBuilder() { throw new UnsupportedOperationException(); }
	public LootTable.Builder createStrongholdLibraryChestTableBuilder() { throw new UnsupportedOperationException(); }
	public LootTable.Builder createStrongholdCorridorChestTableBuilder() { throw new UnsupportedOperationException(); }
	public LootTable.Builder createAncientCityChestTableBuilder() { throw new UnsupportedOperationException(); }
	public LootTable.Builder createJungleTempleChestTableBuilder() { throw new UnsupportedOperationException(); }
	public LootTable.Builder createShipwreckTreasureChestTableBuilder() { throw new UnsupportedOperationException(); }
	public LootTable.Builder createPillagerOutpostChestTableBuilder() { throw new UnsupportedOperationException(); }
	public LootTable.Builder createDesertPyramidChestTableBuilder() { throw new UnsupportedOperationException(); }
}
