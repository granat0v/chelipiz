package net.minecraft.util.thread;

public abstract class ReentrantThreadExecutor<R> extends ThreadExecutor<R> {
	private int runningTasks;
	public ReentrantThreadExecutor(String name) { throw new UnsupportedOperationException(); }
	public boolean shouldExecuteAsync() { throw new UnsupportedOperationException(); }
	protected boolean hasRunningTasks() { throw new UnsupportedOperationException(); }
	public void executeTask(R task) { throw new UnsupportedOperationException(); }
	public ReentrantThreadExecutor() {}
}
