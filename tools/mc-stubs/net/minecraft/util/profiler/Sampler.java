package net.minecraft.util.profiler;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufAllocator;
import it.unimi.dsi.fastutil.ints.Int2DoubleMap;
import it.unimi.dsi.fastutil.ints.Int2DoubleOpenHashMap;
import org.jspecify.annotations.Nullable;
import java.util.Locale;
import java.util.function.Consumer;
import java.util.function.DoubleSupplier;
import java.util.function.ToDoubleFunction;

public class Sampler {
	private String name;
	private SampleType type;
	private DoubleSupplier retriever;
	private ByteBuf ticksBuffer;
	private ByteBuf valueBuffer;
	private boolean active;
	private Runnable startAction;
	public Sampler.DeviationChecker deviationChecker;
	private double currentSample;
	public Sampler(String name, SampleType type, DoubleSupplier retriever, Runnable startAction, Sampler.DeviationChecker deviationChecker) { throw new UnsupportedOperationException(); }
	public static Sampler create(String name, SampleType type, DoubleSupplier retriever) { throw new UnsupportedOperationException(); }
	public static <T>Sampler create(String name, SampleType type, T context, ToDoubleFunction<T> retriever) { throw new UnsupportedOperationException(); }
	public static <T>Sampler.Builder<T> builder(String name, SampleType type, ToDoubleFunction<T> retriever, T context) { throw new UnsupportedOperationException(); }
	public void start() { throw new UnsupportedOperationException(); }
	public void sample(int tick) { throw new UnsupportedOperationException(); }
	public void stop() { throw new UnsupportedOperationException(); }
	private void ensureActive() { throw new UnsupportedOperationException(); }
	public DoubleSupplier getRetriever() { throw new UnsupportedOperationException(); }
	public String getName() { throw new UnsupportedOperationException(); }
	public SampleType getType() { throw new UnsupportedOperationException(); }
	public Sampler.Data collectData() { throw new UnsupportedOperationException(); }
	public boolean hasDeviated() { throw new UnsupportedOperationException(); }
	public boolean equals(Object o) { throw new UnsupportedOperationException(); }
	public int hashCode() { throw new UnsupportedOperationException(); }
	public static class Builder<T> {
		private String name;
		private SampleType type;
		private DoubleSupplier timeGetter;
		private T context;
		private Runnable startAction;
		private Sampler.DeviationChecker deviationChecker;
		public Builder(String name, SampleType type, ToDoubleFunction<T> timeFunction, T context) { throw new UnsupportedOperationException(); }
		public Sampler.Builder<T> startAction(Consumer<T> action) { throw new UnsupportedOperationException(); }
		public Sampler.Builder<T> deviationChecker(Sampler.DeviationChecker checker) { throw new UnsupportedOperationException(); }
		public Sampler build() { throw new UnsupportedOperationException(); }
		public Builder() {}
	}
	public static class Data {
		private Int2DoubleMap values;
		private int startTick;
		private int endTick;
		public Data(int startTick, int endTick, Int2DoubleMap values) { throw new UnsupportedOperationException(); }
		public double getValue(int tick) { throw new UnsupportedOperationException(); }
		public int getStartTick() { throw new UnsupportedOperationException(); }
		public int getEndTick() { throw new UnsupportedOperationException(); }
		public Data() {}
	}
	public interface DeviationChecker {
		boolean check(double value);
	}
	public static class RatioDeviationChecker implements Sampler.DeviationChecker {
		private float threshold;
		private double lastValue;
		public RatioDeviationChecker(float threshold) { throw new UnsupportedOperationException(); }
		public boolean check(double value) { throw new UnsupportedOperationException(); }
		public RatioDeviationChecker() {}
	}
	public Sampler() {}
}
