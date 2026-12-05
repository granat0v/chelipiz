package net.minecraft.structure.processor;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.block.Block;
import net.minecraft.registry.RegistryCodecs;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.entry.RegistryEntryList;
import net.minecraft.structure.StructurePlacementData;
import net.minecraft.structure.StructureTemplate;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.WorldView;
import org.jspecify.annotations.Nullable;
import java.util.Optional;

public class BlockRotStructureProcessor extends StructureProcessor {
	public static MapCodec<BlockRotStructureProcessor> CODEC;
	private Optional<RegistryEntryList<Block>> rottableBlocks;
	private float integrity;
	public BlockRotStructureProcessor(RegistryEntryList<Block> rottableBlocks, float integrity) { throw new UnsupportedOperationException(); }
	public BlockRotStructureProcessor(float integrity) { throw new UnsupportedOperationException(); }
	public BlockRotStructureProcessor(Optional<RegistryEntryList<Block>> rottableBlocks, float integrity) { throw new UnsupportedOperationException(); }
	public StructureTemplate.StructureBlockInfo process(WorldView world, BlockPos pos, BlockPos pivot, StructureTemplate.StructureBlockInfo originalBlockInfo, StructureTemplate.StructureBlockInfo currentBlockInfo, StructurePlacementData data) { throw new UnsupportedOperationException(); }
	protected StructureProcessorType<?> getType() { throw new UnsupportedOperationException(); }
	public BlockRotStructureProcessor() {}
}
