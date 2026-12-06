package net.minecraft.structure.pool.alias;

import org.apache.commons.lang3.tuple.Pair;
import com.mojang.serialization.MapCodec;
import net.minecraft.registry.Registerable;
import net.minecraft.registry.Registry;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.structure.pool.StructurePool;
import net.minecraft.structure.pool.StructurePoolElement;
import net.minecraft.structure.pool.StructurePools;
import java.util.List;

public class StructurePoolAliasBindings {
	public static MapCodec<? extends StructurePoolAliasBinding> registerAndGetDefault(Registry<MapCodec<? extends StructurePoolAliasBinding>> registry) { throw new UnsupportedOperationException(); }
	public static void registerPools(Registerable<StructurePool> pools, RegistryEntry<StructurePool> base, List<StructurePoolAliasBinding> aliases) { throw new UnsupportedOperationException(); }
}
