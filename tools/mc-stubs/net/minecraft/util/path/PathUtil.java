package net.minecraft.util.path;

import com.mojang.serialization.DataResult;
import net.minecraft.SharedConstants;
import org.apache.commons.io.FilenameUtils;
import java.io.File;
import java.io.IOException;
import java.nio.file.FileAlreadyExistsException;
import java.nio.file.Files;
import java.nio.file.InvalidPathException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class PathUtil {
	private static Pattern FILE_NAME_WITH_COUNT;
	private static int MAX_NAME_LENGTH;
	private static Pattern RESERVED_WINDOWS_NAMES;
	private static Pattern VALID_FILE_NAME;
	private static char SLASH;
	public static String replaceInvalidChars(String fileName) { throw new UnsupportedOperationException(); }
	public static String getNextUniqueName(Path path, String name, String extension) throws IOException { throw new UnsupportedOperationException(); }
	public static boolean isNormal(Path path) { throw new UnsupportedOperationException(); }
	public static boolean isAllowedName(Path path) { throw new UnsupportedOperationException(); }
	public static boolean isNotReservedWindowsName(String path) { throw new UnsupportedOperationException(); }
	public static Path getResourcePath(Path path, String resourceName, String extension) { throw new UnsupportedOperationException(); }
	public static String getPosixFullPath(String path) { throw new UnsupportedOperationException(); }
	public static String normalizeToPosix(String path) { throw new UnsupportedOperationException(); }
	public static DataResult<List<String>> split(String path) { throw new UnsupportedOperationException(); }
	public static Path getPath(Path root, List<String> paths) { throw new UnsupportedOperationException(); }
	private static boolean isFileNameValid(String name) { throw new UnsupportedOperationException(); }
	public static boolean isPathSegmentValid(String name) { throw new UnsupportedOperationException(); }
	public static void validatePath(String... paths) { throw new UnsupportedOperationException(); }
	public static void createDirectories(Path path) throws IOException { throw new UnsupportedOperationException(); }
}
