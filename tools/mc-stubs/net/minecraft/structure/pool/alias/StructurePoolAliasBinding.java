package net.minecraft.structure.pool.alias;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import net.minecraft.registry.Registries;
import net.minecraft.registry.RegistryKey;
import net.minecraft.structure.pool.StructurePool;
import net.minecraft.structure.pool.StructurePools;
import net.minecraft.util.collection.Pool;
import net.minecraft.util.math.random.Random;
import java.util.List;
import java.util.function.BiConsumer;
import java.util.function.Function;
import java.util.stream.Stream;

public interface StructurePoolAliasBinding {
	public static final Codec<StructurePoolAliasBinding> CODEC = null;
	void forEach(Random random, BiConsumer<RegistryKey<StructurePool>, RegistryKey<StructurePool>> aliasConsumer);
	Stream<RegistryKey<StructurePool>> streamTargets();
	static DirectStructurePoolAliasBinding direct(String alias, String target) { throw new UnsupportedOperationException(); }
	static DirectStructurePoolAliasBinding direct(RegistryKey<StructurePool> alias, RegistryKey<StructurePool> target) { throw new UnsupportedOperationException(); }
	static RandomStructurePoolAliasBinding random(String alias, Pool<String> targets) { throw new UnsupportedOperationException(); }
	static RandomStructurePoolAliasBinding random(RegistryKey<StructurePool> alias, Pool<RegistryKey<StructurePool>> targets) { throw new UnsupportedOperationException(); }
	static RandomGroupStructurePoolAliasBinding randomGroup(Pool<List<StructurePoolAliasBinding>> groups) { throw new UnsupportedOperationException(); }
	MapCodec<? extends StructurePoolAliasBinding> getCodec();
}
