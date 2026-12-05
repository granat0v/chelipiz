package net.minecraft.structure.pool;

import com.google.common.collect.ImmutableList;
import net.minecraft.registry.Registerable;
import net.minecraft.registry.RegistryEntryLookup;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.structure.*;
import net.minecraft.util.Identifier;

public class StructurePools {
	public static RegistryKey<StructurePool> EMPTY;
	public static RegistryKey<StructurePool> of(Identifier id) { throw new UnsupportedOperationException(); }
	public static RegistryKey<StructurePool> ofVanilla(String id) { throw new UnsupportedOperationException(); }
	public static RegistryKey<StructurePool> of(String id) { throw new UnsupportedOperationException(); }
	public static void register(Registerable<StructurePool> registerable, String id, StructurePool pool) { throw new UnsupportedOperationException(); }
	public static void bootstrap(Registerable<StructurePool> registerable) { throw new UnsupportedOperationException(); }
}
