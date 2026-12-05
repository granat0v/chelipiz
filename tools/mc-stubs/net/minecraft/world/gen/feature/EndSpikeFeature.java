package net.minecraft.world.gen.feature;

import com.google.common.cache.CacheBuilder;
import com.google.common.cache.CacheLoader;
import com.google.common.cache.LoadingCache;
import com.google.common.collect.Lists;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import it.unimi.dsi.fastutil.ints.IntArrayList;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.FireBlock;
import net.minecraft.block.PaneBlock;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.SpawnReason;
import net.minecraft.entity.decoration.EndCrystalEntity;
import net.minecraft.util.Util;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.ChunkSectionPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.ServerWorldAccess;
import net.minecraft.world.StructureWorldAccess;
import net.minecraft.world.dimension.DimensionType;
import net.minecraft.world.gen.feature.util.FeatureContext;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.stream.IntStream;

public class EndSpikeFeature extends Feature<EndSpikeFeatureConfig> {
	public static int COUNT;
	private static int DISTANCE_FROM_ORIGIN;
	private static int CACHE_EXPIRE_MINUTES;
	private static int SPIKE_AIR_CLEAR_ABOVE_Y;
	private static LoadingCache<Long, List<EndSpikeFeature.Spike>> CACHE;
	public EndSpikeFeature(Codec<EndSpikeFeatureConfig> codec) { throw new UnsupportedOperationException(); }
	public static List<EndSpikeFeature.Spike> getSpikes(StructureWorldAccess world) { throw new UnsupportedOperationException(); }
	public boolean generate(FeatureContext<EndSpikeFeatureConfig> context) { throw new UnsupportedOperationException(); }
	private void generateSpike(ServerWorldAccess world, Random random, EndSpikeFeatureConfig config, EndSpikeFeature.Spike spike) { throw new UnsupportedOperationException(); }
	public static class Spike {
		public static Codec<EndSpikeFeature.Spike> CODEC;
		private int centerX;
		private int centerZ;
		private int radius;
		private int height;
		private boolean guarded;
		private Box boundingBox;
		public Spike(int centerX, int centerZ, int radius, int height, boolean guarded) { throw new UnsupportedOperationException(); }
		public boolean isInChunk(BlockPos pos) { throw new UnsupportedOperationException(); }
		public int getCenterX() { throw new UnsupportedOperationException(); }
		public int getCenterZ() { throw new UnsupportedOperationException(); }
		public int getRadius() { throw new UnsupportedOperationException(); }
		public int getHeight() { throw new UnsupportedOperationException(); }
		public boolean isGuarded() { throw new UnsupportedOperationException(); }
		public Box getBoundingBox() { throw new UnsupportedOperationException(); }
		public Spike() {}
	}
	static class SpikeCache extends CacheLoader<Long, List<EndSpikeFeature.Spike>> {
		public List<EndSpikeFeature.Spike> load(Long seed) { throw new UnsupportedOperationException(); }
	}
	public EndSpikeFeature() {}
}
