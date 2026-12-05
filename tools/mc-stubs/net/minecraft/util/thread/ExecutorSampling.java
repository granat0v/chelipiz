package net.minecraft.util.thread;

import net.minecraft.util.profiler.Sampler;
import org.jspecify.annotations.Nullable;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.WeakHashMap;
import java.util.stream.Collectors;

public class ExecutorSampling {
	public static ExecutorSampling INSTANCE;
	private WeakHashMap<SampleableExecutor, Void> activeExecutors;
	public ExecutorSampling() { throw new UnsupportedOperationException(); }
	public void add(SampleableExecutor executor) { throw new UnsupportedOperationException(); }
	public List<Sampler> createSamplers() { throw new UnsupportedOperationException(); }
	private static List<Sampler> mergeSimilarSamplers(Map<String, List<Sampler>> samplers) { throw new UnsupportedOperationException(); }
	static class MergedSampler extends Sampler {
		private List<Sampler> delegates;
		public MergedSampler(String id, List<Sampler> delegates) { throw new UnsupportedOperationException(); }
		private static Sampler.DeviationChecker combineDeviationCheckers(List<Sampler> delegates) { throw new UnsupportedOperationException(); }
		private static void start(List<Sampler> samplers) { throw new UnsupportedOperationException(); }
		private static double averageRetrievers(List<Sampler> samplers) { throw new UnsupportedOperationException(); }
		public boolean equals(Object object) { throw new UnsupportedOperationException(); }
		public int hashCode() { throw new UnsupportedOperationException(); }
		public MergedSampler() {}
	}
}
