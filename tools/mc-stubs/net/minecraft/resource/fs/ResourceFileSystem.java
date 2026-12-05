package net.minecraft.resource.fs;

import com.google.common.base.Splitter;
import it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap;
import org.jspecify.annotations.Nullable;
import java.nio.file.*;
import java.nio.file.attribute.UserPrincipalLookupService;
import java.nio.file.spi.FileSystemProvider;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class ResourceFileSystem extends FileSystem {
	private static Set<String> SUPPORTED_FILE_ATTRIBUTE_VIEWS;
	private static Splitter SEPARATOR_SPLITTER;
	public static String SEPARATOR;
	private FileStore store;
	private FileSystemProvider fileSystemProvider;
	private ResourcePath root;
	public ResourceFileSystem(String name, Directory root) { throw new UnsupportedOperationException(); }
	private static ResourcePath toResourcePath(Directory root, ResourceFileSystem fileSystem, String name, ResourcePath parent) { throw new UnsupportedOperationException(); }
	public FileSystemProvider provider() { throw new UnsupportedOperationException(); }
	public void close() { throw new UnsupportedOperationException(); }
	public boolean isOpen() { throw new UnsupportedOperationException(); }
	public boolean isReadOnly() { throw new UnsupportedOperationException(); }
	public String getSeparator() { throw new UnsupportedOperationException(); }
	public Iterable<Path> getRootDirectories() { throw new UnsupportedOperationException(); }
	public Iterable<FileStore> getFileStores() { throw new UnsupportedOperationException(); }
	public Set<String> supportedFileAttributeViews() { throw new UnsupportedOperationException(); }
	public Path getPath(String first, String... more) { throw new UnsupportedOperationException(); }
	public PathMatcher getPathMatcher(String syntaxAndPattern) { throw new UnsupportedOperationException(); }
	public UserPrincipalLookupService getUserPrincipalLookupService() { throw new UnsupportedOperationException(); }
	public WatchService newWatchService() { throw new UnsupportedOperationException(); }
	public FileStore getStore() { throw new UnsupportedOperationException(); }
	public ResourcePath getRoot() { throw new UnsupportedOperationException(); }
	public static Builder builder() { throw new UnsupportedOperationException(); }
	public static class Builder {
		private Directory root;
		public Builder withFile(List<String> directories, String name, Path path) { throw new UnsupportedOperationException(); }
		public Builder withFile(List<String> directories, Path path) { throw new UnsupportedOperationException(); }
		public FileSystem build(String name) { throw new UnsupportedOperationException(); }
	}
	record Directory(Map<String, Directory> children, Map<String, Path> files) {
	}
	public ResourceFileSystem() {}
}
