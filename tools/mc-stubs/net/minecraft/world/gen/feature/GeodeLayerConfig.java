package net.minecraft.world.gen.feature;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.util.dynamic.Codecs;
import net.minecraft.world.gen.stateprovider.BlockStateProvider;
import java.util.List;

public class GeodeLayerConfig {
	public BlockStateProvider fillingProvider;
	public BlockStateProvider innerLayerProvider;
	public BlockStateProvider alternateInnerLayerProvider;
	public BlockStateProvider middleLayerProvider;
	public BlockStateProvider outerLayerProvider;
	public List<BlockState> innerBlocks;
	public TagKey<Block> cannotReplace;
	public TagKey<Block> invalidBlocks;
	public static Codec<GeodeLayerConfig> CODEC;
	public GeodeLayerConfig(BlockStateProvider fillingProvider, BlockStateProvider innerLayerProvider, BlockStateProvider alternateInnerLayerProvider, BlockStateProvider middleLayerProvider, BlockStateProvider outerLayerProvider, List<BlockState> innerBlocks, TagKey<Block> cannotReplace, TagKey<Block> invalidBlocks) { throw new UnsupportedOperationException(); }
	public GeodeLayerConfig() {}
}
