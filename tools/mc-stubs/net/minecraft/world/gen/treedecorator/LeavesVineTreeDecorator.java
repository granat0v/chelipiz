package net.minecraft.world.gen.treedecorator;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import net.minecraft.block.VineBlock;
import net.minecraft.state.property.BooleanProperty;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.random.Random;

public class LeavesVineTreeDecorator extends TreeDecorator {
	public static MapCodec<LeavesVineTreeDecorator> CODEC;
	private float probability;
	protected TreeDecoratorType<?> getType() { throw new UnsupportedOperationException(); }
	public LeavesVineTreeDecorator(float probability) { throw new UnsupportedOperationException(); }
	public void generate(TreeDecorator.Generator generator) { throw new UnsupportedOperationException(); }
	private static void placeVines(BlockPos pos, BooleanProperty faceProperty, TreeDecorator.Generator generator) { throw new UnsupportedOperationException(); }
	public LeavesVineTreeDecorator() {}
}
