package net.minecraft.util;

import com.google.common.collect.Maps;
import com.mojang.logging.LogUtils;
import net.minecraft.SharedConstants;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import oshi.SystemInfo;
import oshi.hardware.CentralProcessor;
import oshi.hardware.CentralProcessor.ProcessorIdentifier;
import oshi.hardware.GlobalMemory;
import oshi.hardware.GraphicsCard;
import oshi.hardware.HardwareAbstractionLayer;
import oshi.hardware.PhysicalMemory;
import oshi.hardware.VirtualMemory;
import java.lang.management.ManagementFactory;
import java.nio.file.FileStore;
import java.nio.file.Files;
import java.nio.file.InvalidPathException;
import java.nio.file.Path;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.function.Predicate;
import java.util.function.Supplier;
import java.util.stream.Collectors;

public class SystemDetails {
	public static long MEBI;
	private static long GIGA;
	private static Logger LOGGER;
	private static String OPERATING_SYSTEM;
	private static String JAVA_VERSION;
	private static String JVM_VERSION;
	private Map<String, String> sections;
	public SystemDetails() { throw new UnsupportedOperationException(); }
	private static String collectJvmArguments(Predicate<String> predicate) { throw new UnsupportedOperationException(); }
	public void addSection(String name, String value) { throw new UnsupportedOperationException(); }
	public void addSection(String name, Supplier<String> valueSupplier) { throw new UnsupportedOperationException(); }
	private void addHardwareGroup(SystemInfo systemInfo) { throw new UnsupportedOperationException(); }
	private void tryAddGroup(String name, Runnable adder) { throw new UnsupportedOperationException(); }
	public static float toMebibytes(long bytes) { throw new UnsupportedOperationException(); }
	private void addPhysicalMemoryGroup(List<PhysicalMemory> memories) { throw new UnsupportedOperationException(); }
	private void addVirtualMemoryGroup(VirtualMemory virtualMemory) { throw new UnsupportedOperationException(); }
	private void addGlobalMemoryGroup(GlobalMemory globalMemory) { throw new UnsupportedOperationException(); }
	private void addGraphicsCardGroup(List<GraphicsCard> graphicsCards) { throw new UnsupportedOperationException(); }
	private void addProcessorGroup(CentralProcessor processor) { throw new UnsupportedOperationException(); }
	private void addStorageGroup() { throw new UnsupportedOperationException(); }
	private void addStorageSection(String property) { throw new UnsupportedOperationException(); }
	private void addStorageSection(String name, Supplier< String> pathSupplier) { throw new UnsupportedOperationException(); }
	public void writeTo(StringBuilder stringBuilder) { throw new UnsupportedOperationException(); }
	public String collect() { throw new UnsupportedOperationException(); }
}
