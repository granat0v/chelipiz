package net.minecraft.util.profiler.log;

public abstract class ArrayDebugSampleLog implements DebugSampleLog {
	protected long[] defaults;
	protected long[] values;
	public ArrayDebugSampleLog(int size, long[] defaults) { throw new UnsupportedOperationException(); }
	public void set(long[] newValues) { throw new UnsupportedOperationException(); }
	public void push(long value) { throw new UnsupportedOperationException(); }
	public void push(long value, int column) { throw new UnsupportedOperationException(); }
	protected abstract void onPush();
	protected void clearValues() { throw new UnsupportedOperationException(); }
	public ArrayDebugSampleLog() {}
}
