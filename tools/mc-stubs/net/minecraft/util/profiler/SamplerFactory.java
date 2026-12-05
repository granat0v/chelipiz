package net.minecraft.util.profiler;

import it.unimi.dsi.fastutil.objects.ObjectOpenHashSet;
import net.minecraft.util.TimeHelper;
import java.util.Set;
import java.util.function.Supplier;
import java.util.stream.Collectors;

public class SamplerFactory {
	private Set<String> sampledFullPaths;
	public Set<Sampler> createSamplers(Supplier<ReadableProfiler> profilerSupplier) { throw new UnsupportedOperationException(); }
	private static Sampler createSampler(Supplier<ReadableProfiler> profilerSupplier, String id, SampleType type) { throw new UnsupportedOperationException(); }
}
