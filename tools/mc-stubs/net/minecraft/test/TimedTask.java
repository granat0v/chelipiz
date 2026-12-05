package net.minecraft.test;

import org.jspecify.annotations.Nullable;

class TimedTask {
	public Long duration;
	public Runnable task;
	public TimedTask(Long duration, Runnable task) { throw new UnsupportedOperationException(); }
	static TimedTask create(Runnable task) { throw new UnsupportedOperationException(); }
	static TimedTask create(long duration, Runnable task) { throw new UnsupportedOperationException(); }
	public TimedTask() {}
}
