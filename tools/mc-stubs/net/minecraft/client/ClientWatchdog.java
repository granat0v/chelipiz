package net.minecraft.client;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.server.dedicated.DedicatedServerWatchdog;
import net.minecraft.util.crash.CrashReport;
import java.io.File;
import java.time.Duration;

public class ClientWatchdog {
	private static Duration SHUTDOWN_TIMEOUT;
	public static void shutdownClient(File runDir, long threadId) { throw new UnsupportedOperationException(); }
}
