package net.minecraft.util.profiler;

import net.minecraft.util.profiler.log.ArrayDebugSampleLog;
import net.minecraft.util.profiler.log.MultiValueDebugSampleLog;

public class MultiValueDebugSampleLogImpl extends ArrayDebugSampleLog implements MultiValueDebugSampleLog {
	public static int LOG_SIZE;
	private long[][] multiValues;
	private int start;
	private int length;
	public MultiValueDebugSampleLogImpl(int dimensions) { throw new UnsupportedOperationException(); }
	public MultiValueDebugSampleLogImpl(int dimensions, long[] defaults) { throw new UnsupportedOperationException(); }
	protected void onPush() { throw new UnsupportedOperationException(); }
	public int getDimension() { throw new UnsupportedOperationException(); }
	public int getLength() { throw new UnsupportedOperationException(); }
	public long get(int index) { throw new UnsupportedOperationException(); }
	public long get(int index, int dimension) { throw new UnsupportedOperationException(); }
	private int wrap(int index) { throw new UnsupportedOperationException(); }
	public void clear() { throw new UnsupportedOperationException(); }
	public MultiValueDebugSampleLogImpl() {}
}
