package net.minecraft.world.gen.feature;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.structure.processor.StructureProcessorList;
import net.minecraft.structure.processor.StructureProcessorType;
import net.minecraft.util.Identifier;
import java.util.List;

public class FossilFeatureConfig implements FeatureConfig {
	public static Codec<FossilFeatureConfig> CODEC;
	public List<Identifier> fossilStructures;
	public List<Identifier> overlayStructures;
	public RegistryEntry<StructureProcessorList> fossilProcessors;
	public RegistryEntry<StructureProcessorList> overlayProcessors;
	public int maxEmptyCorners;
	public FossilFeatureConfig(List<Identifier> fossilStructures, List<Identifier> overlayStructures, RegistryEntry<StructureProcessorList> fossilProcessors, RegistryEntry<StructureProcessorList> overlayProcessors, int maxEmptyCorners) { throw new UnsupportedOperationException(); }
	public FossilFeatureConfig() {}
}
