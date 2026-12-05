package net.minecraft.structure.processor;

import com.mojang.serialization.MapCodec;

public class NopStructureProcessor extends StructureProcessor {
	public static MapCodec<NopStructureProcessor> CODEC;
	public static NopStructureProcessor INSTANCE;
	public NopStructureProcessor() { throw new UnsupportedOperationException(); }
	protected StructureProcessorType<?> getType() { throw new UnsupportedOperationException(); }
}
