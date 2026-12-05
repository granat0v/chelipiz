package net.minecraft.server.dedicated.management;

import net.minecraft.server.dedicated.management.listener.CompositeManagementListener;
import net.minecraft.util.Util;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;

public class ActivityNotifier {
	private long rateLimitMs;
	private AtomicLong lastUpdated;
	private AtomicBoolean rateLimited;
	private CompositeManagementListener listener;
	public ActivityNotifier(CompositeManagementListener listener, int rateLimitSeconds) { throw new UnsupportedOperationException(); }
	public void notifyListeners() { throw new UnsupportedOperationException(); }
	public void notifyListenersWithRateLimit() { throw new UnsupportedOperationException(); }
	private void notifyListenerImpl() { throw new UnsupportedOperationException(); }
	public ActivityNotifier() {}
}
