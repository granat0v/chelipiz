package net.minecraft.util.logging;

import org.slf4j.Logger;

public class UncaughtExceptionLogger implements Thread.UncaughtExceptionHandler {
	private Logger logger;
	public UncaughtExceptionLogger(Logger logger) { throw new UnsupportedOperationException(); }
	public void uncaughtException(Thread thread, Throwable throwable) { throw new UnsupportedOperationException(); }
	public UncaughtExceptionLogger() {}
}
