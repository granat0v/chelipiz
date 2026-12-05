package net.minecraft.server.dedicated;

import com.google.common.collect.Streams;
import com.mojang.logging.LogUtils;
import net.minecraft.Bootstrap;
import net.minecraft.util.TimeHelper;
import net.minecraft.util.Util;
import net.minecraft.util.crash.CrashReport;
import net.minecraft.util.crash.CrashReportSection;
import net.minecraft.util.crash.ReportType;
import net.minecraft.world.rule.GameRules;
import org.slf4j.Logger;
import java.lang.management.ManagementFactory;
import java.lang.management.ThreadInfo;
import java.lang.management.ThreadMXBean;
import java.nio.file.Path;
import java.util.Locale;
import java.util.Timer;
import java.util.TimerTask;
import java.util.stream.Collectors;

public class DedicatedServerWatchdog implements Runnable {
	private static Logger LOGGER;
	private static long WATCHDOG_INTERVAL_MS;
	private static int WATCHDOG_THREAD_PRIORITY;
	private MinecraftDedicatedServer server;
	private long maxTickTime;
	public DedicatedServerWatchdog(MinecraftDedicatedServer server) { throw new UnsupportedOperationException(); }
	public void run() { throw new UnsupportedOperationException(); }
	public static CrashReport createCrashReport(String message, long threadId) { throw new UnsupportedOperationException(); }
	private void shutdown() { throw new UnsupportedOperationException(); }
	public DedicatedServerWatchdog() {}
}
