package net.minecraft.util.path;

import com.mojang.logging.LogUtils;
import it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap;
import org.slf4j.Logger;
import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.DirectoryNotEmptyException;
import java.nio.file.FileVisitResult;
import java.nio.file.Files;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;
import java.nio.file.SimpleFileVisitor;
import java.nio.file.attribute.BasicFileAttributes;
import java.nio.file.attribute.FileTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class CacheFiles {
	private static Logger LOGGER;
	public static void clear(Path directory, int maxRetained) { throw new UnsupportedOperationException(); }
	private static List<CacheFiles.CacheFile> findCacheFiles(Path directory) throws IOException { throw new UnsupportedOperationException(); }
	private static List<CacheFiles.CacheEntry> toCacheEntries(List<CacheFiles.CacheFile> files) { throw new UnsupportedOperationException(); }
	record CacheEntry(Path path, int removalPriority) {
		public static Comparator<CacheFiles.CacheEntry> COMPARATOR;
	}
	record CacheFile(Path path, FileTime modifiedTime) {
		public static Comparator<CacheFiles.CacheFile> COMPARATOR;
	}
}
