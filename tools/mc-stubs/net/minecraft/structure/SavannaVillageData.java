package net.minecraft.structure;

import com.google.common.collect.ImmutableList;
import org.apache.commons.lang3.tuple.Pair;
import net.minecraft.registry.Registerable;
import net.minecraft.registry.RegistryEntryLookup;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.structure.pool.StructurePool;
import net.minecraft.structure.pool.StructurePoolElement;
import net.minecraft.structure.pool.StructurePools;
import net.minecraft.structure.processor.StructureProcessorList;
import net.minecraft.structure.processor.StructureProcessorLists;
import net.minecraft.world.gen.feature.PlacedFeature;
import net.minecraft.world.gen.feature.VillagePlacedFeatures;

public class SavannaVillageData {
	public static RegistryKey<StructurePool> TOWN_CENTERS_KEY;
	private static RegistryKey<StructurePool> TERMINATORS_KEY;
	private static RegistryKey<StructurePool> ZOMBIE_TERMINATORS_KEY;
	public static void bootstrap(Registerable<StructurePool> poolRegisterable) { throw new UnsupportedOperationException(); }
}
