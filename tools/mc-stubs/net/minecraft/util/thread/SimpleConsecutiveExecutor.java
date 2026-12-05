package net.minecraft.util.thread;

import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executor;

public class SimpleConsecutiveExecutor extends ConsecutiveExecutor<Runnable> {
	public SimpleConsecutiveExecutor(Executor executor, String name) { throw new UnsupportedOperationException(); }
	public Runnable createTask(Runnable runnable) { throw new UnsupportedOperationException(); }
	public SimpleConsecutiveExecutor() {}
}
