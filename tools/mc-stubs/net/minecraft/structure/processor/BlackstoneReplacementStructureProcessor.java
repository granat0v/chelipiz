package net.minecraft.structure.processor;

import com.google.common.collect.Maps;
import com.mojang.serialization.MapCodec;
import net.minecraft.block.*;
import net.minecraft.structure.StructurePlacementData;
import net.minecraft.structure.StructureTemplate;
import net.minecraft.util.Util;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.WorldView;
import java.util.Map;

public class BlackstoneReplacementStructureProcessor extends StructureProcessor {
	public static MapCodec<BlackstoneReplacementStructureProcessor> CODEC;
	public static BlackstoneReplacementStructureProcessor INSTANCE;
	private Map<Block, Block> replacementMap;
	public BlackstoneReplacementStructureProcessor() { throw new UnsupportedOperationException(); }
	public StructureTemplate.StructureBlockInfo process(WorldView world, BlockPos pos, BlockPos pivot, StructureTemplate.StructureBlockInfo originalBlockInfo, StructureTemplate.StructureBlockInfo currentBlockInfo, StructurePlacementData data) { throw new UnsupportedOperationException(); }
	protected StructureProcessorType<?> getType() { throw new UnsupportedOperationException(); }
}
