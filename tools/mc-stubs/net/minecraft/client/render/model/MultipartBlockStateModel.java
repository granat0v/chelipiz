package net.minecraft.client.render.model;

import com.google.common.collect.ImmutableList;
import it.unimi.dsi.fastutil.ints.IntArrayList;
import it.unimi.dsi.fastutil.ints.IntList;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.block.BlockState;
import net.minecraft.client.texture.Sprite;
import net.minecraft.util.math.random.Random;
import org.jspecify.annotations.Nullable;
import java.util.BitSet;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Predicate;

public class MultipartBlockStateModel implements BlockStateModel {
	private MultipartBlockStateModel.MultipartBakedModel bakedModels;
	private BlockState state;
	private List<BlockStateModel> models;
	public MultipartBlockStateModel(MultipartBlockStateModel.MultipartBakedModel bakedModels, BlockState state) { throw new UnsupportedOperationException(); }
	public Sprite particleSprite() { throw new UnsupportedOperationException(); }
	public void addParts(Random random, List<BlockModelPart> parts) { throw new UnsupportedOperationException(); }
	static final class MultipartBakedModel {
		private List<MultipartBlockStateModel.Selector<BlockStateModel>> selectors;
		public Sprite particleSprite;
		private Map<BitSet, List<BlockStateModel>> cache;
		private static BlockStateModel getFirst(List<MultipartBlockStateModel.Selector<BlockStateModel>> selectors) { throw new UnsupportedOperationException(); }
		public MultipartBakedModel(List<MultipartBlockStateModel.Selector<BlockStateModel>> selectors) { throw new UnsupportedOperationException(); }
		public List<BlockStateModel> build(BlockState state) { throw new UnsupportedOperationException(); }
		public MultipartBakedModel() {}
	}
	public static class MultipartUnbaked implements BlockStateModel.UnbakedGrouped {
		public List<MultipartBlockStateModel.Selector<BlockStateModel.Unbaked>> selectors;
		private Baker.ResolvableCacheKey<MultipartBlockStateModel.MultipartBakedModel> bakerCache;
		public MultipartUnbaked(List<MultipartBlockStateModel.Selector<BlockStateModel.Unbaked>> selectors) { throw new UnsupportedOperationException(); }
		public Object getEqualityGroup(BlockState state) { throw new UnsupportedOperationException(); }
		public void resolve(ResolvableModel.Resolver resolver) { throw new UnsupportedOperationException(); }
		public BlockStateModel bake(BlockState state, Baker baker) { throw new UnsupportedOperationException(); }
		public MultipartUnbaked() {}
	}
	public record Selector<T>(Predicate<BlockState> condition, T model) {
		public <S>MultipartBlockStateModel.Selector<S> build(S newModel) { throw new UnsupportedOperationException(); }
	}
	public MultipartBlockStateModel() {}
}
