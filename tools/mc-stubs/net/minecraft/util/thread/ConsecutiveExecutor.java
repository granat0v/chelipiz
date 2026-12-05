package net.minecraft.util.thread;

import com.google.common.collect.ImmutableList;
import com.mojang.logging.LogUtils;
import net.minecraft.util.Util;
import net.minecraft.util.profiler.SampleType;
import net.minecraft.util.profiler.Sampler;
import org.slf4j.Logger;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicReference;

public abstract class ConsecutiveExecutor<T> implements SampleableExecutor, TaskExecutor<T>, Runnable {
	private static Logger LOGGER;
	private AtomicReference<Status> status;
	private TaskQueue<T> queue;
	private Executor executor;
	private String name;
	public ConsecutiveExecutor(TaskQueue<T> queue, Executor executor, String name) { throw new UnsupportedOperationException(); }
	private boolean canRun() { throw new UnsupportedOperationException(); }
	public void close() { throw new UnsupportedOperationException(); }
	private boolean runOnce() { throw new UnsupportedOperationException(); }
	public void run() { throw new UnsupportedOperationException(); }
	public void runAll() { throw new UnsupportedOperationException(); }
	public void send(T runnable) { throw new UnsupportedOperationException(); }
	private void scheduleSelf() { throw new UnsupportedOperationException(); }
	public int queueSize() { throw new UnsupportedOperationException(); }
	public boolean hasQueuedTasks() { throw new UnsupportedOperationException(); }
	public String toString() { throw new UnsupportedOperationException(); }
	public String getName() { throw new UnsupportedOperationException(); }
	public List<Sampler> createSamplers() { throw new UnsupportedOperationException(); }
	private boolean wakeUp() { throw new UnsupportedOperationException(); }
	private void sleep() { throw new UnsupportedOperationException(); }
	private boolean isRunning() { throw new UnsupportedOperationException(); }
	private boolean isClosed() { throw new UnsupportedOperationException(); }
	enum Status {
		SLEEPING, RUNNING, CLOSED;
	}
	public ConsecutiveExecutor() {}
}
