package net.minecraft.server.rcon;

import com.mojang.logging.LogUtils;
import net.minecraft.util.logging.UncaughtExceptionHandler;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import java.util.concurrent.atomic.AtomicInteger;

public abstract class RconBase implements Runnable {
	private static Logger LOGGER;
	private static AtomicInteger THREAD_COUNTER;
	private static int MAX_CONNECTIONS;
	protected boolean running;
	protected String description;
	protected Thread thread;
	public RconBase(String description) { throw new UnsupportedOperationException(); }
	public synchronized boolean start() { throw new UnsupportedOperationException(); }
	public synchronized void stop() { throw new UnsupportedOperationException(); }
	public boolean isRunning() { throw new UnsupportedOperationException(); }
	public RconBase() {}
}
