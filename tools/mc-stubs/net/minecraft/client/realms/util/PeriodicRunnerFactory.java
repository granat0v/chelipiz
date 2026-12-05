package net.minecraft.client.realms.util;

import com.mojang.datafixers.util.Either;
import com.mojang.logging.LogUtils;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.util.Backoff;
import net.minecraft.util.TimeSupplier;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.function.Consumer;

public class PeriodicRunnerFactory {
	static Logger LOGGER;
	public Executor executor;
	public TimeUnit timeUnit;
	public TimeSupplier timeSupplier;
	public PeriodicRunnerFactory(Executor executor, TimeUnit timeUnit, TimeSupplier timeSupplier) { throw new UnsupportedOperationException(); }
	public <T>PeriodicRunnerFactory.PeriodicRunner<T> create(String name, Callable<T> task, Duration cycle, Backoff backoff) { throw new UnsupportedOperationException(); }
	public PeriodicRunnerFactory.RunnersManager create() { throw new UnsupportedOperationException(); }
	public class PeriodicRunner<T> {
		private String name;
		private Callable<T> task;
		private long unitDuration;
		private Backoff backoff;
		private CompletableFuture<PeriodicRunnerFactory.TimedErrableResult<T>> resultFuture;
		public PeriodicRunnerFactory.TimedResult<T> lastResult;
		private long nextTime;
		public PeriodicRunner(String name, Callable<T> task, long unitDuration, Backoff backoff) { throw new UnsupportedOperationException(); }
		void run(long currentTime) { throw new UnsupportedOperationException(); }
		public void reset() { throw new UnsupportedOperationException(); }
		public PeriodicRunner() {}
	}
	class ResultListenableRunner<T> {
		private PeriodicRunnerFactory.PeriodicRunner<T> runner;
		private Consumer<T> resultListener;
		private long lastRunTime;
		public ResultListenableRunner(PeriodicRunnerFactory.PeriodicRunner<T> runner, Consumer<T> resultListener) { throw new UnsupportedOperationException(); }
		void run(long currentTime) { throw new UnsupportedOperationException(); }
		void runListener() { throw new UnsupportedOperationException(); }
		void forceRunListener() { throw new UnsupportedOperationException(); }
		void reset() { throw new UnsupportedOperationException(); }
		public ResultListenableRunner() {}
	}
	public class RunnersManager {
		private List<PeriodicRunnerFactory.ResultListenableRunner<?>> runners;
		public <T>void add(PeriodicRunnerFactory.PeriodicRunner<T> runner, Consumer<T> resultListener) { throw new UnsupportedOperationException(); }
		public void forceRunListeners() { throw new UnsupportedOperationException(); }
		public void runAll() { throw new UnsupportedOperationException(); }
		public void resetAll() { throw new UnsupportedOperationException(); }
	}
	record TimedErrableResult<T>(Either<T, Exception> value, long time) {
	}
	record TimedResult<T>(T value, long time) {
	}
	public PeriodicRunnerFactory() {}
}
