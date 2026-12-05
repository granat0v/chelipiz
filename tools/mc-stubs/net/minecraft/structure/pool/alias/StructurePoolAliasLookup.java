package net.minecraft.structure.pool.alias;

import com.google.common.collect.ImmutableMap;
import net.minecraft.registry.RegistryKey;
import net.minecraft.structure.pool.StructurePool;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.random.Random;
import java.util.List;
import java.util.Map;
import java.util.Objects;

public interface StructurePoolAliasLookup {
	public static final StructurePoolAliasLookup EMPTY = null;
	RegistryKey<StructurePool> lookup(RegistryKey<StructurePool> pool);
	static StructurePoolAliasLookup create(List<StructurePoolAliasBinding> bindings, BlockPos pos, long seed) { throw new UnsupportedOperationException(); }
}
