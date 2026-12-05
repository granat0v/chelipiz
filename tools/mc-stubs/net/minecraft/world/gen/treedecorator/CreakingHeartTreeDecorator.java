package net.minecraft.world.gen.treedecorator;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import net.minecraft.block.Blocks;
import net.minecraft.block.CreakingHeartBlock;
import net.minecraft.block.enums.CreakingHeartState;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.util.Util;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.random.Random;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class CreakingHeartTreeDecorator extends TreeDecorator {
	public static MapCodec<CreakingHeartTreeDecorator> CODEC;
	private float probability;
	public CreakingHeartTreeDecorator(float probability) { throw new UnsupportedOperationException(); }
	protected TreeDecoratorType<?> getType() { throw new UnsupportedOperationException(); }
	public void generate(TreeDecorator.Generator generator) { throw new UnsupportedOperationException(); }
	public CreakingHeartTreeDecorator() {}
}
