package net.minecraft.world.biome.source.util;

import com.google.common.annotations.VisibleForTesting;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.Lists;
import com.mojang.datafixers.util.Pair;
import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.util.dynamic.Codecs;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.world.biome.source.BiomeCoords;
import net.minecraft.world.gen.densityfunction.DensityFunction;
import net.minecraft.world.gen.densityfunction.DensityFunctionTypes;
import org.jspecify.annotations.Nullable;
import java.util.*;
import java.util.stream.Collectors;

public class MultiNoiseUtil {
	private static boolean DEBUG_ENABLED;
	private static float TO_LONG_FACTOR;
	protected static int HYPERCUBE_DIMENSION;
	public static MultiNoiseUtil.NoiseValuePoint createNoiseValuePoint(float temperatureNoise, float humidityNoise, float continentalnessNoise, float erosionNoise, float depth, float weirdnessNoise) { throw new UnsupportedOperationException(); }
	public static MultiNoiseUtil.NoiseHypercube createNoiseHypercube(float temperature, float humidity, float continentalness, float erosion, float depth, float weirdness, float offset) { throw new UnsupportedOperationException(); }
	public static MultiNoiseUtil.NoiseHypercube createNoiseHypercube(MultiNoiseUtil.ParameterRange temperature, MultiNoiseUtil.ParameterRange humidity, MultiNoiseUtil.ParameterRange continentalness, MultiNoiseUtil.ParameterRange erosion, MultiNoiseUtil.ParameterRange depth, MultiNoiseUtil.ParameterRange weirdness, float offset) { throw new UnsupportedOperationException(); }
	public static long toLong(float value) { throw new UnsupportedOperationException(); }
	public static float toFloat(long value) { throw new UnsupportedOperationException(); }
	public static MultiNoiseUtil.MultiNoiseSampler createEmptyMultiNoiseSampler() { throw new UnsupportedOperationException(); }
	public static BlockPos findFittestPosition(List<MultiNoiseUtil.NoiseHypercube> noises, MultiNoiseUtil.MultiNoiseSampler sampler) { throw new UnsupportedOperationException(); }
	public static class Entries<T> {
		private List<Pair<MultiNoiseUtil.NoiseHypercube, T>> entries;
		private MultiNoiseUtil.SearchTree<T> tree;
		public static <T>Codec<MultiNoiseUtil.Entries<T>> createCodec(MapCodec<T> entryCodec) { throw new UnsupportedOperationException(); }
		public Entries(List<Pair<MultiNoiseUtil.NoiseHypercube, T>> entries) { throw new UnsupportedOperationException(); }
		public List<Pair<MultiNoiseUtil.NoiseHypercube, T>> getEntries() { throw new UnsupportedOperationException(); }
		public T get(MultiNoiseUtil.NoiseValuePoint point) { throw new UnsupportedOperationException(); }
		public T getValueSimple(MultiNoiseUtil.NoiseValuePoint point) { throw new UnsupportedOperationException(); }
		public T getValue(MultiNoiseUtil.NoiseValuePoint point) { throw new UnsupportedOperationException(); }
		protected T getValue(MultiNoiseUtil.NoiseValuePoint point, MultiNoiseUtil.NodeDistanceFunction<T> distanceFunction) { throw new UnsupportedOperationException(); }
		public Entries() {}
	}
	static class FittestPositionFinder {
		private static long SEARCH_RANGE;
		public MultiNoiseUtil.FittestPositionFinder.Result bestResult;
		public FittestPositionFinder(List<MultiNoiseUtil.NoiseHypercube> noises, MultiNoiseUtil.MultiNoiseSampler sampler) { throw new UnsupportedOperationException(); }
		private void findFittest(List<MultiNoiseUtil.NoiseHypercube> noises, MultiNoiseUtil.MultiNoiseSampler sampler, float maxDistance, float step) { throw new UnsupportedOperationException(); }
		private static MultiNoiseUtil.FittestPositionFinder.Result calculateFitness(List<MultiNoiseUtil.NoiseHypercube> noises, MultiNoiseUtil.MultiNoiseSampler sampler, int x, int z) { throw new UnsupportedOperationException(); }
		record Result(BlockPos location, long fitness) {
		}
		public FittestPositionFinder() {}
	}
	public record MultiNoiseSampler(DensityFunction temperature, DensityFunction humidity, DensityFunction continentalness, DensityFunction erosion, DensityFunction depth, DensityFunction weirdness, List<MultiNoiseUtil.NoiseHypercube> spawnTarget) {
		public MultiNoiseUtil.NoiseValuePoint sample(int x, int y, int z) { throw new UnsupportedOperationException(); }
		public BlockPos findBestSpawnPosition() { throw new UnsupportedOperationException(); }
	}
	interface NodeDistanceFunction<T> {
		long getDistance(MultiNoiseUtil.SearchTree.TreeNode<T> node, long[] otherParameters);
	}
	public record NoiseHypercube(MultiNoiseUtil.ParameterRange temperature, MultiNoiseUtil.ParameterRange humidity, MultiNoiseUtil.ParameterRange continentalness, MultiNoiseUtil.ParameterRange erosion, MultiNoiseUtil.ParameterRange depth, MultiNoiseUtil.ParameterRange weirdness, long offset) {
		public static Codec<MultiNoiseUtil.NoiseHypercube> CODEC;
		long getSquaredDistance(MultiNoiseUtil.NoiseValuePoint point) { throw new UnsupportedOperationException(); }
		protected List<MultiNoiseUtil.ParameterRange> getParameters() { throw new UnsupportedOperationException(); }
	}
	public record NoiseValuePoint(long temperatureNoise, long humidityNoise, long continentalnessNoise, long erosionNoise, long depth, long weirdnessNoise) {
		protected long[] getNoiseValueList() { throw new UnsupportedOperationException(); }
	}
	public record ParameterRange(long min, long max) {
		public static Codec<MultiNoiseUtil.ParameterRange> CODEC;
		public static MultiNoiseUtil.ParameterRange of(float point) { throw new UnsupportedOperationException(); }
		public static MultiNoiseUtil.ParameterRange of(float min, float max) { throw new UnsupportedOperationException(); }
		public static MultiNoiseUtil.ParameterRange combine(MultiNoiseUtil.ParameterRange first, MultiNoiseUtil.ParameterRange second) { throw new UnsupportedOperationException(); }
		public String toString() { throw new UnsupportedOperationException(); }
		public long getDistance(long noise) { throw new UnsupportedOperationException(); }
		public long getDistance(MultiNoiseUtil.ParameterRange other) { throw new UnsupportedOperationException(); }
		public MultiNoiseUtil.ParameterRange combine(MultiNoiseUtil.ParameterRange other) { throw new UnsupportedOperationException(); }
	}
	protected static final class SearchTree<T> {
		private static int MAX_NODES_FOR_SIMPLE_TREE;
		private MultiNoiseUtil.SearchTree.TreeNode<T> firstNode;
		private ThreadLocal<MultiNoiseUtil.SearchTree.TreeLeafNode<T>> previousResultNode;
		public SearchTree(MultiNoiseUtil.SearchTree.TreeNode<T> firstNode) { throw new UnsupportedOperationException(); }
		public static <T>MultiNoiseUtil.SearchTree<T> create(List<Pair<MultiNoiseUtil.NoiseHypercube, T>> entries) { throw new UnsupportedOperationException(); }
		private static <T>MultiNoiseUtil.SearchTree.TreeNode<T> createNode(int paramCount, List<? extends MultiNoiseUtil.SearchTree.TreeNode<T>> subTree) { throw new UnsupportedOperationException(); }
		private static <T>void sortTree(List<? extends MultiNoiseUtil.SearchTree.TreeNode<T>> subTree, int paramCount, int primaryAxis, boolean useAbsoluteValue) { throw new UnsupportedOperationException(); }
		private static <T>Comparator<MultiNoiseUtil.SearchTree.TreeNode<T>> createNodeComparator(int axis, boolean useAbsoluteValue) { throw new UnsupportedOperationException(); }
		private static <T>List<MultiNoiseUtil.SearchTree.TreeBranchNode<T>> getBatchedTree(List<? extends MultiNoiseUtil.SearchTree.TreeNode<T>> nodes) { throw new UnsupportedOperationException(); }
		private static long getRangeLengthSum(MultiNoiseUtil.ParameterRange[] parameters) { throw new UnsupportedOperationException(); }
		static <T>List<MultiNoiseUtil.ParameterRange> getEnclosingParameters(List<? extends MultiNoiseUtil.SearchTree.TreeNode<T>> subTree) { throw new UnsupportedOperationException(); }
		public T get(MultiNoiseUtil.NoiseValuePoint point, MultiNoiseUtil.NodeDistanceFunction<T> distanceFunction) { throw new UnsupportedOperationException(); }
		static final class TreeBranchNode<T> extends MultiNoiseUtil.SearchTree.TreeNode<T> {
			public MultiNoiseUtil.SearchTree.TreeNode<T>[] subTree;
			public TreeBranchNode(List<? extends MultiNoiseUtil.SearchTree.TreeNode<T>> list) { throw new UnsupportedOperationException(); }
			public TreeBranchNode(List<MultiNoiseUtil.ParameterRange> parameters, List<? extends MultiNoiseUtil.SearchTree.TreeNode<T>> subTree) { throw new UnsupportedOperationException(); }
			protected MultiNoiseUtil.SearchTree.TreeLeafNode<T> getResultingNode(long[] otherParameters, MultiNoiseUtil.SearchTree.TreeLeafNode<T> alternative, MultiNoiseUtil.NodeDistanceFunction<T> distanceFunction) { throw new UnsupportedOperationException(); }
			public TreeBranchNode() {}
		}
		static final class TreeLeafNode<T> extends MultiNoiseUtil.SearchTree.TreeNode<T> {
			public T value;
			public TreeLeafNode(MultiNoiseUtil.NoiseHypercube parameters, T value) { throw new UnsupportedOperationException(); }
			protected MultiNoiseUtil.SearchTree.TreeLeafNode<T> getResultingNode(long[] otherParameters, MultiNoiseUtil.SearchTree.TreeLeafNode<T> alternative, MultiNoiseUtil.NodeDistanceFunction<T> distanceFunction) { throw new UnsupportedOperationException(); }
			public TreeLeafNode() {}
		}
		abstract static class TreeNode<T> {
			protected MultiNoiseUtil.ParameterRange[] parameters;
			public TreeNode(List<MultiNoiseUtil.ParameterRange> parameters) { throw new UnsupportedOperationException(); }
			protected abstract MultiNoiseUtil.SearchTree.TreeLeafNode<T> getResultingNode(long[] otherParameters, MultiNoiseUtil.SearchTree.TreeLeafNode<T> alternative, MultiNoiseUtil.NodeDistanceFunction<T> distanceFunction);
			protected long getSquaredDistance(long[] otherParameters) { throw new UnsupportedOperationException(); }
			public String toString() { throw new UnsupportedOperationException(); }
			public TreeNode() {}
		}
		public SearchTree() {}
	}
}
