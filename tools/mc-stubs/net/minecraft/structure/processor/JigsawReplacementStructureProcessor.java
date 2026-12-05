package net.minecraft.structure.processor;

import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.logging.LogUtils;
import com.mojang.serialization.MapCodec;
import net.minecraft.SharedConstants;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.command.argument.BlockArgumentParser;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.structure.StructurePlacementData;
import net.minecraft.structure.StructureTemplate;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.WorldView;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;

public class JigsawReplacementStructureProcessor extends StructureProcessor {
	private static Logger LOGGER;
	public static MapCodec<JigsawReplacementStructureProcessor> CODEC;
	public static JigsawReplacementStructureProcessor INSTANCE;
	public JigsawReplacementStructureProcessor() { throw new UnsupportedOperationException(); }
	public StructureTemplate.StructureBlockInfo process(WorldView world, BlockPos pos, BlockPos pivot, StructureTemplate.StructureBlockInfo originalBlockInfo, StructureTemplate.StructureBlockInfo currentBlockInfo, StructurePlacementData data) { throw new UnsupportedOperationException(); }
	protected StructureProcessorType<?> getType() { throw new UnsupportedOperationException(); }
}
