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
import net.minecraft.structure.pool.alias.StructurePoolAliasBinding;
import net.minecraft.structure.pool.alias.StructurePoolAliasBindings;
import net.minecraft.structure.processor.StructureProcessorList;
import net.minecraft.structure.processor.StructureProcessorLists;
import net.minecraft.util.collection.Pool;
import java.util.List;

public class TrialChamberData {
	public static RegistryKey<StructurePool> CHAMBER_END_POOL_KEY;
	public static RegistryKey<StructurePool> HALLWAY_FALLBACK_POOL_KEY;
	public static List<StructurePoolAliasBinding> ALIAS_BINDINGS;
	public static String spawner(String path) { throw new UnsupportedOperationException(); }
	public static void bootstrap(Registerable<StructurePool> poolRegisterable) { throw new UnsupportedOperationException(); }
}
