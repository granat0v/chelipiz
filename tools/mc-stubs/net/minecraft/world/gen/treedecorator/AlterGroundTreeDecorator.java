package net.minecraft.world.gen.treedecorator;

import com.mojang.serialization.MapCodec;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.gen.feature.Feature;
import net.minecraft.world.gen.feature.TreeFeature;
import net.minecraft.world.gen.stateprovider.BlockStateProvider;
import java.util.List;

public class AlterGroundTreeDecorator extends TreeDecorator {
	public static MapCodec<AlterGroundTreeDecorator> CODEC;
	private BlockStateProvider provider;
	public AlterGroundTreeDecorator(BlockStateProvider provider) { throw new UnsupportedOperationException(); }
	protected TreeDecoratorType<?> getType() { throw new UnsupportedOperationException(); }
	public void generate(TreeDecorator.Generator generator) { throw new UnsupportedOperationException(); }
	private void setArea(TreeDecorator.Generator generator, BlockPos origin) { throw new UnsupportedOperationException(); }
	private void setColumn(TreeDecorator.Generator generator, BlockPos origin) { throw new UnsupportedOperationException(); }
	public AlterGroundTreeDecorator() {}
}
