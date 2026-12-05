package net.minecraft.util.math.random;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap;
import net.minecraft.datafixer.DataFixTypes;
import net.minecraft.util.Identifier;
import net.minecraft.world.PersistentState;
import net.minecraft.world.PersistentStateType;
import java.util.Map;
import java.util.Optional;
import java.util.function.BiConsumer;

public class RandomSequencesState extends PersistentState {
	public static Codec<RandomSequencesState> CODEC;
	public static PersistentStateType<RandomSequencesState> STATE_TYPE;
	private int salt;
	private boolean includeWorldSeed;
	private boolean includeSequenceId;
	private Map<Identifier, RandomSequence> sequences;
	public RandomSequencesState() { throw new UnsupportedOperationException(); }
	public RandomSequencesState(int salt, boolean includeWorldSeed, boolean includeSequenceId, Map<Identifier, RandomSequence> sequences) { throw new UnsupportedOperationException(); }
	public Random getOrCreate(Identifier id, long worldSeed) { throw new UnsupportedOperationException(); }
	private RandomSequence createSequence(Identifier id, long worldSeed) { throw new UnsupportedOperationException(); }
	private RandomSequence createSequence(Identifier id, long worldSeed, int salt, boolean includeWorldSeed, boolean includeSequenceId) { throw new UnsupportedOperationException(); }
	public void forEachSequence(BiConsumer<Identifier, RandomSequence> consumer) { throw new UnsupportedOperationException(); }
	public void setDefaultParameters(int salt, boolean includeWorldSeed, boolean includeSequenceId) { throw new UnsupportedOperationException(); }
	public int resetAll() { throw new UnsupportedOperationException(); }
	public void reset(Identifier id, long worldSeed) { throw new UnsupportedOperationException(); }
	public void reset(Identifier id, long worldSeed, int salt, boolean includeWorldSeed, boolean includeSequenceId) { throw new UnsupportedOperationException(); }
	private int getSalt() { throw new UnsupportedOperationException(); }
	private boolean shouldIncludeWorldSeed() { throw new UnsupportedOperationException(); }
	private boolean shouldIncludeSequenceId() { throw new UnsupportedOperationException(); }
	class WrappedRandom implements Random {
		private Random random;
		public WrappedRandom(Random random) { throw new UnsupportedOperationException(); }
		public Random split() { throw new UnsupportedOperationException(); }
		public RandomSplitter nextSplitter() { throw new UnsupportedOperationException(); }
		public void setSeed(long seed) { throw new UnsupportedOperationException(); }
		public int nextInt() { throw new UnsupportedOperationException(); }
		public int nextInt(int bound) { throw new UnsupportedOperationException(); }
		public long nextLong() { throw new UnsupportedOperationException(); }
		public boolean nextBoolean() { throw new UnsupportedOperationException(); }
		public float nextFloat() { throw new UnsupportedOperationException(); }
		public double nextDouble() { throw new UnsupportedOperationException(); }
		public double nextGaussian() { throw new UnsupportedOperationException(); }
		public boolean equals(Object o) { throw new UnsupportedOperationException(); }
		public WrappedRandom() {}
	}
}
