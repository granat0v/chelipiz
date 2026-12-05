package net.minecraft.util.path;

import com.mojang.logging.LogUtils;
import org.slf4j.Logger;
import java.io.BufferedReader;
import java.nio.file.FileSystem;
import java.nio.file.Path;
import java.nio.file.PathMatcher;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

public class AllowedSymlinkPathMatcher implements PathMatcher {
	private static Logger LOGGER;
	private static String COMMENT_LINE_PREFIX;
	private List<AllowedSymlinkPathMatcher.Entry> allowedEntries;
	private Map<String, PathMatcher> matcherCache;
	public AllowedSymlinkPathMatcher(List<AllowedSymlinkPathMatcher.Entry> allowedEntries) { throw new UnsupportedOperationException(); }
	public PathMatcher get(FileSystem fileSystem) { throw new UnsupportedOperationException(); }
	public boolean matches(Path path) { throw new UnsupportedOperationException(); }
	public static AllowedSymlinkPathMatcher fromReader(BufferedReader reader) { throw new UnsupportedOperationException(); }
	public record Entry(AllowedSymlinkPathMatcher.EntryType type, String pattern) {
		public PathMatcher compile(FileSystem fileSystem) { throw new UnsupportedOperationException(); }
		static Optional<AllowedSymlinkPathMatcher.Entry> readLine(String line) { throw new UnsupportedOperationException(); }
		static AllowedSymlinkPathMatcher.Entry glob(String pattern) { throw new UnsupportedOperationException(); }
		static AllowedSymlinkPathMatcher.Entry regex(String pattern) { throw new UnsupportedOperationException(); }
		static AllowedSymlinkPathMatcher.Entry prefix(String prefix) { throw new UnsupportedOperationException(); }
	}
	public interface EntryType {
		public static final AllowedSymlinkPathMatcher.EntryType DEFAULT = null;
		public static final AllowedSymlinkPathMatcher.EntryType PREFIX = null;
		PathMatcher compile(FileSystem fileSystem, String pattern);
	}
	public AllowedSymlinkPathMatcher() {}
}
