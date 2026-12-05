package net.minecraft.util.thread;

import com.google.common.collect.Queues;
import org.jspecify.annotations.Nullable;
import java.util.Locale;
import java.util.Queue;
import java.util.concurrent.atomic.AtomicInteger;

public interface TaskQueue<T> {
	Runnable poll();
	boolean add(T runnable);
	boolean isEmpty();
	int getSize();
	final class Prioritized implements TaskQueue<TaskQueue.PrioritizedTask> {
		private Queue<Runnable>[] queue;
		private AtomicInteger queueSize;
		public Prioritized(int priorityCount) { throw new UnsupportedOperationException(); }
		public Runnable poll() { throw new UnsupportedOperationException(); }
		public boolean add(PrioritizedTask prioritizedTask) { throw new UnsupportedOperationException(); }
		public boolean isEmpty() { throw new UnsupportedOperationException(); }
		public int getSize() { throw new UnsupportedOperationException(); }
		public Prioritized() {}
	}
	record PrioritizedTask(int priority, Runnable runnable) implements Runnable {
		public void run() { throw new UnsupportedOperationException(); }
	}
	final class Simple implements TaskQueue<Runnable> {
		private Queue<Runnable> queue;
		public Simple(Queue<Runnable> queue) { throw new UnsupportedOperationException(); }
		public Runnable poll() { throw new UnsupportedOperationException(); }
		public boolean add(Runnable runnable) { throw new UnsupportedOperationException(); }
		public boolean isEmpty() { throw new UnsupportedOperationException(); }
		public int getSize() { throw new UnsupportedOperationException(); }
		public Simple() {}
	}
}
