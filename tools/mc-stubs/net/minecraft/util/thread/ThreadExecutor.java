package net.minecraft.util.thread;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.Queues;
import com.mojang.jtracy.TracyClient;
import com.mojang.jtracy.Zone;
import com.mojang.logging.LogUtils;
import net.minecraft.SharedConstants;
import net.minecraft.util.crash.CrashException;
import net.minecraft.util.profiler.SampleType;
import net.minecraft.util.profiler.Sampler;
import org.slf4j.Logger;
import javax.annotation.CheckReturnValue;
import java.util.List;
import java.util.Queue;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executor;
import java.util.concurrent.locks.LockSupport;
import java.util.function.BooleanSupplier;
import java.util.function.Supplier;

public abstract class ThreadExecutor<R> implements SampleableExecutor, TaskExecutor<R>, Executor {
	public static long YIELD_INTERVAL_NS;
	private static Logger LOGGER;
	private String name;
	private Queue<R> tasks;
	private int executionsInProgress;
	public ThreadExecutor(String name) { throw new UnsupportedOperationException(); }
	protected abstract boolean canExecute(R task);
	public boolean isOnThread() { throw new UnsupportedOperationException(); }
	protected abstract Thread getThread();
	protected boolean shouldExecuteAsync() { throw new UnsupportedOperationException(); }
	public int getTaskCount() { throw new UnsupportedOperationException(); }
	public String getName() { throw new UnsupportedOperationException(); }
	public <V>CompletableFuture<V> submit(Supplier<V> task) { throw new UnsupportedOperationException(); }
	private CompletableFuture<Void> submitAsync(Runnable runnable) { throw new UnsupportedOperationException(); }
	public CompletableFuture<Void> submit(Runnable task) { throw new UnsupportedOperationException(); }
	public void submitAndJoin(Runnable runnable) { throw new UnsupportedOperationException(); }
	public void send(R runnable) { throw new UnsupportedOperationException(); }
	public void execute(Runnable runnable) { throw new UnsupportedOperationException(); }
	public void executeSync(Runnable runnable) { throw new UnsupportedOperationException(); }
	protected void cancelTasks() { throw new UnsupportedOperationException(); }
	protected void runTasks() { throw new UnsupportedOperationException(); }
	protected boolean isExecutionInProgress() { throw new UnsupportedOperationException(); }
	public boolean runTask() { throw new UnsupportedOperationException(); }
	public void runTasks(BooleanSupplier stopCondition) { throw new UnsupportedOperationException(); }
	protected void waitForTasks() { throw new UnsupportedOperationException(); }
	protected void executeTask(R task) { throw new UnsupportedOperationException(); }
	public List<Sampler> createSamplers() { throw new UnsupportedOperationException(); }
	public static boolean isMemoryError(Throwable exception) { throw new UnsupportedOperationException(); }
	public ThreadExecutor() {}
}
