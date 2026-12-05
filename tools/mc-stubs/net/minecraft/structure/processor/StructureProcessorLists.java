package net.minecraft.structure.processor;

import com.google.common.collect.ImmutableList;
import net.minecraft.block.*;
import net.minecraft.loot.LootTable;
import net.minecraft.loot.LootTables;
import net.minecraft.registry.Registerable;
import net.minecraft.registry.RegistryEntryLookup;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.structure.rule.*;
import net.minecraft.structure.rule.blockentity.AppendLootRuleBlockEntityModifier;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.intprovider.ConstantIntProvider;
import java.util.List;

public class StructureProcessorLists {
	public static RegistryKey<StructureProcessorList> EMPTY;
	public static RegistryKey<StructureProcessorList> ZOMBIE_PLAINS;
	public static RegistryKey<StructureProcessorList> ZOMBIE_SAVANNA;
	public static RegistryKey<StructureProcessorList> ZOMBIE_SNOWY;
	public static RegistryKey<StructureProcessorList> ZOMBIE_TAIGA;
	public static RegistryKey<StructureProcessorList> ZOMBIE_DESERT;
	public static RegistryKey<StructureProcessorList> MOSSIFY_10_PERCENT;
	public static RegistryKey<StructureProcessorList> MOSSIFY_20_PERCENT;
	public static RegistryKey<StructureProcessorList> MOSSIFY_70_PERCENT;
	public static RegistryKey<StructureProcessorList> STREET_PLAINS;
	public static RegistryKey<StructureProcessorList> STREET_SAVANNA;
	public static RegistryKey<StructureProcessorList> STREET_SNOWY_OR_TAIGA;
	public static RegistryKey<StructureProcessorList> FARM_PLAINS;
	public static RegistryKey<StructureProcessorList> FARM_SAVANNA;
	public static RegistryKey<StructureProcessorList> FARM_SNOWY;
	public static RegistryKey<StructureProcessorList> FARM_TAIGA;
	public static RegistryKey<StructureProcessorList> FARM_DESERT;
	public static RegistryKey<StructureProcessorList> OUTPOST_ROT;
	public static RegistryKey<StructureProcessorList> BOTTOM_RAMPART;
	public static RegistryKey<StructureProcessorList> TREASURE_ROOMS;
	public static RegistryKey<StructureProcessorList> HOUSING;
	public static RegistryKey<StructureProcessorList> SIDE_WALL_DEGRADATION;
	public static RegistryKey<StructureProcessorList> STABLE_DEGRADATION;
	public static RegistryKey<StructureProcessorList> BASTION_GENERIC_DEGRADATION;
	public static RegistryKey<StructureProcessorList> RAMPART_DEGRADATION;
	public static RegistryKey<StructureProcessorList> ENTRANCE_REPLACEMENT;
	public static RegistryKey<StructureProcessorList> BRIDGE;
	public static RegistryKey<StructureProcessorList> ROOF;
	public static RegistryKey<StructureProcessorList> HIGH_WALL;
	public static RegistryKey<StructureProcessorList> HIGH_RAMPART;
	public static RegistryKey<StructureProcessorList> FOSSIL_ROT;
	public static RegistryKey<StructureProcessorList> FOSSIL_COAL;
	public static RegistryKey<StructureProcessorList> FOSSIL_DIAMONDS;
	public static RegistryKey<StructureProcessorList> ANCIENT_CITY_START_DEGRADATION;
	public static RegistryKey<StructureProcessorList> ANCIENT_CITY_GENERIC_DEGRADATION;
	public static RegistryKey<StructureProcessorList> ANCIENT_CITY_WALLS_DEGRADATION;
	public static RegistryKey<StructureProcessorList> TRAIL_RUINS_HOUSES_ARCHAEOLOGY;
	public static RegistryKey<StructureProcessorList> TRAIL_RUINS_ROADS_ARCHAEOLOGY;
	public static RegistryKey<StructureProcessorList> TRAIL_RUINS_TOWER_TOP_ARCHAEOLOGY;
	public static RegistryKey<StructureProcessorList> TRIAL_CHAMBERS_COPPER_BULB_DEGRADATION;
	private static RegistryKey<StructureProcessorList> of(String id) { throw new UnsupportedOperationException(); }
	private static void register(Registerable<StructureProcessorList> processorListRegisterable, RegistryKey<StructureProcessorList> key, List<StructureProcessor> processors) { throw new UnsupportedOperationException(); }
	public static void bootstrap(Registerable<StructureProcessorList> processorListRegisterable) { throw new UnsupportedOperationException(); }
	private static CappedStructureProcessor createTrailRuinsTowerTopProcessor(RegistryKey<LootTable> lootTable, int limit) { throw new UnsupportedOperationException(); }
}
