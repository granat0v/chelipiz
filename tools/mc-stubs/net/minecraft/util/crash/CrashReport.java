package net.minecraft.util.crash;

import com.google.common.collect.Lists;
import com.mojang.logging.LogUtils;
import net.minecraft.util.SystemDetails;
import net.minecraft.util.path.PathUtil;
import org.apache.commons.io.IOUtils;
import org.apache.commons.lang3.ArrayUtils;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.io.Writer;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.CompletionException;

public class CrashReport {
	private static Logger LOGGER;
	private static DateTimeFormatter DATE_TIME_FORMATTER;
	private static int SEPARATOR_LENGTH;
	private String message;
	private Throwable cause;
	private List<CrashReportSection> otherSections;
	private Path file;
	private boolean hasStackTrace;
	private StackTraceElement[] stackTrace;
	private SystemDetails systemDetailsSection;
	public CrashReport(String message, Throwable cause) { throw new UnsupportedOperationException(); }
	public String getMessage() { throw new UnsupportedOperationException(); }
	public Throwable getCause() { throw new UnsupportedOperationException(); }
	public String getStackTrace() { throw new UnsupportedOperationException(); }
	public void addDetails(StringBuilder builder) { throw new UnsupportedOperationException(); }
	public String getCauseAsString() { throw new UnsupportedOperationException(); }
	public String asString(ReportType type, List<String> extraInfo) { throw new UnsupportedOperationException(); }
	public String asString(ReportType type) { throw new UnsupportedOperationException(); }
	public Path getFile() { throw new UnsupportedOperationException(); }
	public boolean writeToFile(Path path, ReportType type, List<String> extraInfo) { throw new UnsupportedOperationException(); }
	public boolean writeToFile(Path path, ReportType type) { throw new UnsupportedOperationException(); }
	public SystemDetails getSystemDetailsSection() { throw new UnsupportedOperationException(); }
	public CrashReportSection addElement(String name) { throw new UnsupportedOperationException(); }
	public CrashReportSection addElement(String name, int ignoredStackTraceCallCount) { throw new UnsupportedOperationException(); }
	public static CrashReport create(Throwable cause, String title) { throw new UnsupportedOperationException(); }
	public static void initCrashReport() { throw new UnsupportedOperationException(); }
	public CrashReport() {}
}
