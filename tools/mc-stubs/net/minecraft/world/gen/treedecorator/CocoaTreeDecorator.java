package net.minecraft.world.gen.treedecorator;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import net.minecraft.block.Blocks;
import net.minecraft.block.CocoaBlock;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.random.Random;
import java.util.List;

public class CocoaTreeDecorator extends TreeDecorator {
	public static MapCodec<CocoaTreeDecorator> CODEC;
	private float probability;
	public CocoaTreeDecorator(float probability) { throw new UnsupportedOperationException(); }
	protected TreeDecoratorType<?> getType() { throw new UnsupportedOperationException(); }
	private static float COCOA_PLACEMENT_CHANCE;
	private static int COCOA_MAX_HEIGHT_OFFSET;
	public void generate(TreeDecorator.Generator generator) { throw new UnsupportedOperationException(); }
	public CocoaTreeDecorator() {}
}
