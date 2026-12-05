package net.minecraft.client.resource;

import com.google.common.collect.ImmutableList;
import com.mojang.logging.LogUtils;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.resource.ResourcePack;
import net.minecraft.util.crash.CrashReport;
import net.minecraft.util.crash.CrashReportSection;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.List;

public class ResourceReloadLogger {
	private static Logger LOGGER;
	private ResourceReloadLogger.ReloadState reloadState;
	private int reloadCount;
	public void reload(ResourceReloadLogger.ReloadReason reason, List<ResourcePack> packs) { throw new UnsupportedOperationException(); }
	public void recover(Throwable throwable) { throw new UnsupportedOperationException(); }
	public void finish() { throw new UnsupportedOperationException(); }
	public void addReloadSection(CrashReport report) { throw new UnsupportedOperationException(); }
	static class RecoveryEntry {
		private Throwable throwable;
		public RecoveryEntry(Throwable throwable) { throw new UnsupportedOperationException(); }
		public void addRecoverySection(CrashReportSection section) { throw new UnsupportedOperationException(); }
		public RecoveryEntry() {}
	}
	public static enum ReloadReason {
		INITIAL, MANUAL, UNKNOWN;
		ReloadReason() {}
		public String name;
		ReloadReason(String name) { throw new UnsupportedOperationException(); }
	}
	static class ReloadState {
		private ResourceReloadLogger.ReloadReason reason;
		private List<String> packs;
		public ResourceReloadLogger.RecoveryEntry recovery;
		public boolean finished;
		public ReloadState(ResourceReloadLogger.ReloadReason reason, List<String> packs) { throw new UnsupportedOperationException(); }
		public void addReloadSection(CrashReportSection section) { throw new UnsupportedOperationException(); }
		public ReloadState() {}
	}
}
