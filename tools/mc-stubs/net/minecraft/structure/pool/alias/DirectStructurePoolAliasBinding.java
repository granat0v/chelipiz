package net.minecraft.structure.pool.alias;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.structure.pool.StructurePool;
import net.minecraft.util.math.random.Random;
import java.util.function.BiConsumer;
import java.util.stream.Stream;

public record DirectStructurePoolAliasBinding(RegistryKey<StructurePool> alias, RegistryKey<StructurePool> target) implements StructurePoolAliasBinding {
	static MapCodec<DirectStructurePoolAliasBinding> CODEC;
	public void forEach(Random random, BiConsumer<RegistryKey<StructurePool>, RegistryKey<StructurePool>> aliasConsumer) { throw new UnsupportedOperationException(); }
	public Stream<RegistryKey<StructurePool>> streamTargets() { throw new UnsupportedOperationException(); }
	public MapCodec<DirectStructurePoolAliasBinding> getCodec() { throw new UnsupportedOperationException(); }
}
