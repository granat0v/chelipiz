package net.minecraft.util.thread;

import com.mojang.logging.LogUtils;
import net.minecraft.util.crash.CrashException;
import net.minecraft.util.crash.CrashReport;
import net.minecraft.util.crash.CrashReportSection;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import java.util.Arrays;
import java.util.Objects;
import java.util.concurrent.Semaphore;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class LockHelper {
	private static Logger LOGGER;
	private String name;
	private Semaphore semaphore;
	private Lock lock;
	private Thread thread;
	private CrashException crashException;
	public LockHelper(String name) { throw new UnsupportedOperationException(); }
	public void lock() { throw new UnsupportedOperationException(); }
	public void unlock() { throw new UnsupportedOperationException(); }
	public static CrashException crash(String message, Thread thread) { throw new UnsupportedOperationException(); }
	private static String formatStackTraceForThread(Thread thread) { throw new UnsupportedOperationException(); }
	public LockHelper() {}
}
