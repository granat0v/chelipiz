package net.minecraft.world.gen.treedecorator;

import com.mojang.serialization.Codec;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import net.minecraft.block.AbstractBlock;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.registry.Registries;
import net.minecraft.state.property.BooleanProperty;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3i;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.TestableWorld;
import java.util.Comparator;
import java.util.Set;
import java.util.function.BiConsumer;
import java.util.function.Predicate;

public abstract class TreeDecorator {
	public static Codec<TreeDecorator> TYPE_CODEC;
	protected abstract TreeDecoratorType<?> getType();
	public abstract void generate(TreeDecorator.Generator generator);
	public static final class Generator {
		private TestableWorld world;
		private BiConsumer<BlockPos, BlockState> replacer;
		private Random random;
		private ObjectArrayList<BlockPos> logPositions;
		private ObjectArrayList<BlockPos> leavesPositions;
		private ObjectArrayList<BlockPos> rootPositions;
		public Generator(TestableWorld world, BiConsumer<BlockPos, BlockState> replacer, Random random, Set<BlockPos> logPositions, Set<BlockPos> leavesPositions, Set<BlockPos> rootPositions) { throw new UnsupportedOperationException(); }
		public void replaceWithVine(BlockPos pos, BooleanProperty faceProperty) { throw new UnsupportedOperationException(); }
		public void replace(BlockPos pos, BlockState state) { throw new UnsupportedOperationException(); }
		public boolean isAir(BlockPos pos) { throw new UnsupportedOperationException(); }
		public boolean matches(BlockPos pos, Predicate<BlockState> statePredicate) { throw new UnsupportedOperationException(); }
		public TestableWorld getWorld() { throw new UnsupportedOperationException(); }
		public Random getRandom() { throw new UnsupportedOperationException(); }
		public ObjectArrayList<BlockPos> getLogPositions() { throw new UnsupportedOperationException(); }
		public ObjectArrayList<BlockPos> getLeavesPositions() { throw new UnsupportedOperationException(); }
		public ObjectArrayList<BlockPos> getRootPositions() { throw new UnsupportedOperationException(); }
		public Generator() {}
	}
}
