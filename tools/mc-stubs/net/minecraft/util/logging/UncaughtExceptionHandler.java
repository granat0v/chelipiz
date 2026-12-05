package net.minecraft.util.logging;

import org.slf4j.Logger;

public class UncaughtExceptionHandler implements Thread.UncaughtExceptionHandler {
	private Logger logger;
	public UncaughtExceptionHandler(Logger logger) { throw new UnsupportedOperationException(); }
	public void uncaughtException(Thread thread, Throwable throwable) { throw new UnsupportedOperationException(); }
	public UncaughtExceptionHandler() {}
}
