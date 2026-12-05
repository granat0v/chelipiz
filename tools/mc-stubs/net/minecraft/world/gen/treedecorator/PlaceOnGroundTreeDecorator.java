package net.minecraft.world.gen.treedecorator;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.block.AbstractBlock;
import net.minecraft.block.Blocks;
import net.minecraft.util.dynamic.Codecs;
import net.minecraft.util.math.BlockBox;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.Heightmap;
import net.minecraft.world.gen.feature.TreeFeature;
import net.minecraft.world.gen.stateprovider.BlockStateProvider;
import java.util.List;

public class PlaceOnGroundTreeDecorator extends TreeDecorator {
	public static MapCodec<PlaceOnGroundTreeDecorator> CODEC;
	private int tries;
	private int radius;
	private int height;
	private BlockStateProvider blockStateProvider;
	public PlaceOnGroundTreeDecorator(int tries, int radius, int height, BlockStateProvider blockStateProvider) { throw new UnsupportedOperationException(); }
	protected TreeDecoratorType<?> getType() { throw new UnsupportedOperationException(); }
	public void generate(TreeDecorator.Generator generator) { throw new UnsupportedOperationException(); }
	private void tryPlaceBlock(TreeDecorator.Generator generator, BlockPos pos) { throw new UnsupportedOperationException(); }
	public PlaceOnGroundTreeDecorator() {}
}
