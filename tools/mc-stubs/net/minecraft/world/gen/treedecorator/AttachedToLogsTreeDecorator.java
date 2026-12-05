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
import java.util.List;

public class AttachedToLogsTreeDecorator extends TreeDecorator {
	public static MapCodec<AttachedToLogsTreeDecorator> CODEC;
	private float probability;
	private BlockStateProvider blockProvider;
	private List<Direction> directions;
	public AttachedToLogsTreeDecorator(float probability, BlockStateProvider blockProvider, List<Direction> directions) { throw new UnsupportedOperationException(); }
	public void generate(TreeDecorator.Generator generator) { throw new UnsupportedOperationException(); }
	protected TreeDecoratorType<?> getType() { throw new UnsupportedOperationException(); }
	public AttachedToLogsTreeDecorator() {}
}
