package net.minecraft.entity.spawn;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.registry.RegistryCodecs;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.entry.RegistryEntryList;
import net.minecraft.world.biome.Biome;

public record BiomeSpawnCondition(RegistryEntryList<Biome> requiredBiomes) implements SpawnCondition {
	public static MapCodec<BiomeSpawnCondition> CODEC;
	public boolean test(SpawnContext context) { throw new UnsupportedOperationException(); }
	public MapCodec<BiomeSpawnCondition> getCodec() { throw new UnsupportedOperationException(); }
}
