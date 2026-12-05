package net.minecraft.entity.spawn;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.registry.RegistryCodecs;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.entry.RegistryEntryList;
import net.minecraft.world.gen.structure.Structure;

public record StructureSpawnCondition(RegistryEntryList<Structure> requiredStructures) implements SpawnCondition {
	public static MapCodec<StructureSpawnCondition> CODEC;
	public boolean test(SpawnContext context) { throw new UnsupportedOperationException(); }
	public MapCodec<StructureSpawnCondition> getCodec() { throw new UnsupportedOperationException(); }
}
