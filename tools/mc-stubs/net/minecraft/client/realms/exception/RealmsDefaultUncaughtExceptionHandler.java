package net.minecraft.client.realms.exception;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import org.slf4j.Logger;
import java.lang.Thread.UncaughtExceptionHandler;

public class RealmsDefaultUncaughtExceptionHandler implements UncaughtExceptionHandler {
	private Logger logger;
	public RealmsDefaultUncaughtExceptionHandler(Logger logger) { throw new UnsupportedOperationException(); }
	public void uncaughtException(Thread t, Throwable e) { throw new UnsupportedOperationException(); }
	public RealmsDefaultUncaughtExceptionHandler() {}
}
