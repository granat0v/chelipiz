package net.minecraft.util.profiler.log;

import net.minecraft.network.packet.s2c.play.DebugSampleS2CPacket;
import net.minecraft.server.debug.SubscriberTracker;

public class SubscribableDebugSampleLog extends ArrayDebugSampleLog {
	private SubscriberTracker tracker;
	private DebugSampleType type;
	public SubscribableDebugSampleLog(int size, SubscriberTracker tracker, DebugSampleType type) { throw new UnsupportedOperationException(); }
	public SubscribableDebugSampleLog(int size, SubscriberTracker tracker, DebugSampleType type, long[] defaults) { throw new UnsupportedOperationException(); }
	protected void onPush() { throw new UnsupportedOperationException(); }
	public SubscribableDebugSampleLog() {}
}
