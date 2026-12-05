package net.minecraft.world.gen.treedecorator;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.util.Util;
import net.minecraft.util.dynamic.Codecs;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.gen.stateprovider.BlockStateProvider;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class AttachedToLeavesTreeDecorator extends TreeDecorator {
	public static MapCodec<AttachedToLeavesTreeDecorator> CODEC;
	protected float probability;
	protected int exclusionRadiusXZ;
	protected int exclusionRadiusY;
	protected BlockStateProvider blockProvider;
	protected int requiredEmptyBlocks;
	protected List<Direction> directions;
	public AttachedToLeavesTreeDecorator(float probability, int exclusionRadiusXZ, int exclusionRadiusY, BlockStateProvider blockProvider, int requiredEmptyBlocks, List<Direction> directions) { throw new UnsupportedOperationException(); }
	public void generate(TreeDecorator.Generator generator) { throw new UnsupportedOperationException(); }
	private boolean meetsRequiredEmptyBlocks(TreeDecorator.Generator generator, BlockPos pos, Direction direction) { throw new UnsupportedOperationException(); }
	protected TreeDecoratorType<?> getType() { throw new UnsupportedOperationException(); }
	public AttachedToLeavesTreeDecorator() {}
}
