package net.minecraft.structure.processor;

import com.google.common.collect.ImmutableList;
import com.mojang.serialization.MapCodec;
import net.minecraft.block.BlockState;
import net.minecraft.structure.StructurePlacementData;
import net.minecraft.structure.StructureTemplate;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.WorldView;
import org.jspecify.annotations.Nullable;
import java.util.List;

public class RuleStructureProcessor extends StructureProcessor {
	public static MapCodec<RuleStructureProcessor> CODEC;
	private ImmutableList<StructureProcessorRule> rules;
	public RuleStructureProcessor(List<? extends StructureProcessorRule> rules) { throw new UnsupportedOperationException(); }
	public StructureTemplate.StructureBlockInfo process(WorldView world, BlockPos pos, BlockPos pivot, StructureTemplate.StructureBlockInfo originalBlockInfo, StructureTemplate.StructureBlockInfo currentBlockInfo, StructurePlacementData data) { throw new UnsupportedOperationException(); }
	protected StructureProcessorType<?> getType() { throw new UnsupportedOperationException(); }
	public RuleStructureProcessor() {}
}
