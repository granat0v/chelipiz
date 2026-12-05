package net.minecraft.util.profiler;

import com.mojang.logging.LogUtils;
import net.minecraft.util.CsvWriter;
import net.minecraft.util.Identifier;
import net.minecraft.util.Util;
import org.apache.commons.io.IOUtils;
import org.slf4j.Logger;
import java.io.IOException;
import java.io.UncheckedIOException;
import java.io.Writer;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class RecordDumper {
	public static Path DEBUG_PROFILING_DIRECTORY;
	public static String METRICS_DIRECTORY;
	public static String DEVIATIONS_DIRECTORY;
	public static String FILE_NAME;
	private static Logger LOGGER;
	private String type;
	public RecordDumper(String type) { throw new UnsupportedOperationException(); }
	public Path createDump(Set<Sampler> samplers, Map<Sampler, List<Deviation>> deviations, ProfileResult result) { throw new UnsupportedOperationException(); }
	private void writeSamplers(Set<Sampler> samplers, Path directory) { throw new UnsupportedOperationException(); }
	private void writeSamplersInType(SampleType sampleType, List<Sampler> samplers, Path directory) { throw new UnsupportedOperationException(); }
	private void writeDeviations(Map<Sampler, List<Deviation>> deviations, Path deviationsDirectory) { throw new UnsupportedOperationException(); }
	private void save(ProfileResult result, Path directory) { throw new UnsupportedOperationException(); }
	public RecordDumper() {}
}
