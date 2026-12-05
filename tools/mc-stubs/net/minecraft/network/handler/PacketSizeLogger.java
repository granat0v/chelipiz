package net.minecraft.network.handler;

import net.minecraft.util.profiler.MultiValueDebugSampleLogImpl;
import java.util.concurrent.atomic.AtomicInteger;

public class PacketSizeLogger {
	private AtomicInteger packetSizeInBytes;
	private MultiValueDebugSampleLogImpl log;
	public PacketSizeLogger(MultiValueDebugSampleLogImpl log) { throw new UnsupportedOperationException(); }
	public void increment(int bytes) { throw new UnsupportedOperationException(); }
	public void push() { throw new UnsupportedOperationException(); }
	public PacketSizeLogger() {}
}
