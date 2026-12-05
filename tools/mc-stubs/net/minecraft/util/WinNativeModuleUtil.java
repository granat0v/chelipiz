package net.minecraft.util;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableList.Builder;
import com.mojang.logging.LogUtils;
import com.sun.jna.Memory;
import com.sun.jna.Native;
import com.sun.jna.Platform;
import com.sun.jna.Pointer;
import com.sun.jna.platform.win32.Kernel32;
import com.sun.jna.platform.win32.Kernel32Util;
import com.sun.jna.platform.win32.Tlhelp32.MODULEENTRY32W;
import com.sun.jna.platform.win32.Version;
import com.sun.jna.platform.win32.Win32Exception;
import com.sun.jna.ptr.IntByReference;
import com.sun.jna.ptr.PointerByReference;
import net.minecraft.util.crash.CrashReportSection;
import org.slf4j.Logger;
import java.nio.charset.StandardCharsets;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.Optional;
import java.util.OptionalInt;
import java.util.stream.Collectors;

public class WinNativeModuleUtil {
	private static Logger LOGGER;
	private static int ERROR_RESOURCE_DATA_NOT_FOUND;
	private static int ERROR_RESOURCE_TYPE_NOT_FOUND;
	private static int CODE_PAGE_MASK;
	private static int LANGUAGE_ID_SHIFT;
	private static int EN_US_CODE_PAGE;
	private static int LANGUAGE_ID;
	public static List<NativeModule> collectNativeModules() { throw new UnsupportedOperationException(); }
	private static Optional<NativeModuleInfo> createNativeModuleInfo(String path) { throw new UnsupportedOperationException(); }
	private static String getStringFileInfoPath(String key, int languageId, int codePage) { throw new UnsupportedOperationException(); }
	private static OptionalInt getEnglishTranslationIndex(int[] indices) { throw new UnsupportedOperationException(); }
	private static Pointer query(Pointer pointer, String path, IntByReference lengthPointer) { throw new UnsupportedOperationException(); }
	private static String queryString(Pointer pointer, String path, IntByReference lengthPointer) { throw new UnsupportedOperationException(); }
	public static void addDetailTo(CrashReportSection section) { throw new UnsupportedOperationException(); }
	public static class NativeModule {
		public String path;
		public Optional<NativeModuleInfo> info;
		public NativeModule(String path, Optional<NativeModuleInfo> info) { throw new UnsupportedOperationException(); }
		public String toString() { throw new UnsupportedOperationException(); }
		public NativeModule() {}
	}
	public static class NativeModuleInfo {
		public String fileDescription;
		public String fileVersion;
		public String companyName;
		public NativeModuleInfo(String fileDescription, String fileVersion, String companyName) { throw new UnsupportedOperationException(); }
		public String toString() { throw new UnsupportedOperationException(); }
		public NativeModuleInfo() {}
	}
}
