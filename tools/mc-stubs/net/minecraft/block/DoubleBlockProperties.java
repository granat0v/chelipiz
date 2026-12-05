package net.minecraft.block;

import net.minecraft.block.entity.BlockEntity;
import net.minecraft.block.entity.BlockEntityType;
import net.minecraft.state.property.Property;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.world.WorldAccess;
import java.util.function.BiPredicate;
import java.util.function.Function;

public class DoubleBlockProperties {
	public static <S extends BlockEntity>DoubleBlockProperties.PropertySource<S> toPropertySource(BlockEntityType<S> blockEntityType, Function<BlockState, DoubleBlockProperties.Type> typeMapper, Function<BlockState, Direction> directionMapper, Property<Direction> facingProperty, BlockState state, WorldAccess world, BlockPos pos, BiPredicate<WorldAccess, BlockPos> fallbackTester) { throw new UnsupportedOperationException(); }
	public interface PropertyRetriever<S, T> {
		T getFromBoth(S first, S second);
		T getFrom(S single);
		T getFallback();
	}
	public interface PropertySource<S> {
		<T>T apply(DoubleBlockProperties.PropertyRetriever<? super S, T> retriever);
		public static final class Pair<S> implements DoubleBlockProperties.PropertySource<S> {
			private S first;
			private S second;
			public Pair(S first, S second) { throw new UnsupportedOperationException(); }
			public <T>T apply(DoubleBlockProperties.PropertyRetriever<? super S, T> propertyRetriever) { throw new UnsupportedOperationException(); }
			public Pair() {}
		}
		public static final class Single<S> implements DoubleBlockProperties.PropertySource<S> {
			private S single;
			public Single(S single) { throw new UnsupportedOperationException(); }
			public <T>T apply(DoubleBlockProperties.PropertyRetriever<? super S, T> propertyRetriever) { throw new UnsupportedOperationException(); }
			public Single() {}
		}
	}
	public enum Type {
		SINGLE, FIRST, SECOND;
	}
}
