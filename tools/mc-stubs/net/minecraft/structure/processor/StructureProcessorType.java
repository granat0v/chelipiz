package net.minecraft.structure.processor;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.entry.RegistryElementCodec;
import net.minecraft.registry.entry.RegistryEntry;

public interface StructureProcessorType<P> {
	public static final Codec<StructureProcessor> CODEC = null;
	public static final Codec<StructureProcessorList> LIST_CODEC = null;
	public static final Codec<StructureProcessorList> PROCESSORS_CODEC = null;
	public static final Codec<RegistryEntry<StructureProcessorList>> REGISTRY_CODEC = null;
	public static final StructureProcessorType<BlockIgnoreStructureProcessor> BLOCK_IGNORE = null;
	public static final StructureProcessorType<BlockRotStructureProcessor> BLOCK_ROT = null;
	public static final StructureProcessorType<GravityStructureProcessor> GRAVITY = null;
	public static final StructureProcessorType<JigsawReplacementStructureProcessor> JIGSAW_REPLACEMENT = null;
	public static final StructureProcessorType<RuleStructureProcessor> RULE = null;
	public static final StructureProcessorType<NopStructureProcessor> NOP = null;
	public static final StructureProcessorType<BlockAgeStructureProcessor> BLOCK_AGE = null;
	public static final StructureProcessorType<BlackstoneReplacementStructureProcessor> BLACKSTONE_REPLACE = null;
	public static final StructureProcessorType<LavaSubmergedBlockStructureProcessor> LAVA_SUBMERGED_BLOCK = null;
	public static final StructureProcessorType<ProtectedBlocksStructureProcessor> PROTECTED_BLOCKS = null;
	public static final StructureProcessorType<CappedStructureProcessor> CAPPED = null;
	MapCodec<P> codec();
	static <P extends StructureProcessor>StructureProcessorType<P> register(String id, MapCodec<P> codec) { throw new UnsupportedOperationException(); }
}
