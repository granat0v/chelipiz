package net.minecraft.structure;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.entry.RegistryElementCodec;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.util.dynamic.Codecs;
import net.minecraft.world.gen.chunk.placement.StructurePlacement;
import net.minecraft.world.gen.structure.Structure;
import java.util.List;

public record StructureSet(List<StructureSet.WeightedEntry> structures, StructurePlacement placement) {
	public static Codec<StructureSet> CODEC;
	public static Codec<RegistryEntry<StructureSet>> REGISTRY_CODEC;
	public static StructureSet.WeightedEntry createEntry(RegistryEntry<Structure> structure, int weight) { throw new UnsupportedOperationException(); }
	public static StructureSet.WeightedEntry createEntry(RegistryEntry<Structure> structure) { throw new UnsupportedOperationException(); }
	public record WeightedEntry(RegistryEntry<Structure> structure, int weight) {
		public static Codec<StructureSet.WeightedEntry> CODEC;
	}
}
