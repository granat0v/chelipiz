package net.minecraft.util.crash;

import net.minecraft.util.Util;
import java.util.List;

public record ReportType(String header, List<String> nuggets) {
	public static ReportType MINECRAFT_CRASH_REPORT;
	public static ReportType MINECRAFT_PROFILER_RESULTS;
	public static ReportType MINECRAFT_TEST_REPORT;
	public static ReportType MINECRAFT_NETWORK_PROTOCOL_ERROR_REPORT;
	public static ReportType MINECRAFT_CHUNK_IO_ERROR_REPORT;
	public String chooseNugget() { throw new UnsupportedOperationException(); }
	public void addHeaderAndNugget(StringBuilder reportBuilder, List<String> extraInfo) { throw new UnsupportedOperationException(); }
}
