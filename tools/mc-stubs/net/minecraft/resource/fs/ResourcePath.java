package net.minecraft.resource.fs;

import com.google.common.base.Joiner;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableList.Builder;
import org.jspecify.annotations.Nullable;
import java.io.File;
import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;
import java.nio.file.*;
import java.nio.file.WatchEvent.Kind;
import java.nio.file.WatchEvent.Modifier;
import java.nio.file.attribute.BasicFileAttributeView;
import java.nio.file.attribute.BasicFileAttributes;
import java.nio.file.attribute.FileTime;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;

class ResourcePath implements Path {
	private static BasicFileAttributes DIRECTORY_ATTRIBUTES;
	private static BasicFileAttributes FILE_ATTRIBUTES;
	private static Comparator<ResourcePath> COMPARATOR;
	private String name;
	private ResourceFileSystem fileSystem;
	private ResourcePath parent;
	private ResourceFile file;
	private List<String> names;
	private String pathString;
	public ResourcePath(ResourceFileSystem fileSystem, String name, ResourcePath parent, ResourceFile file) { throw new UnsupportedOperationException(); }
	private ResourcePath relativize(ResourcePath parent, String segmentName) { throw new UnsupportedOperationException(); }
	public ResourceFileSystem getFileSystem() { throw new UnsupportedOperationException(); }
	public boolean isAbsolute() { throw new UnsupportedOperationException(); }
	public File toFile() { throw new UnsupportedOperationException(); }
	public ResourcePath getRoot() { throw new UnsupportedOperationException(); }
	public ResourcePath getFileName() { throw new UnsupportedOperationException(); }
	public ResourcePath getParent() { throw new UnsupportedOperationException(); }
	public int getNameCount() { throw new UnsupportedOperationException(); }
	private List<String> getNames() { throw new UnsupportedOperationException(); }
	public ResourcePath getName(int index) { throw new UnsupportedOperationException(); }
	public ResourcePath subpath(int from, int to) { throw new UnsupportedOperationException(); }
	public boolean startsWith(Path other) { throw new UnsupportedOperationException(); }
	public boolean endsWith(Path other) { throw new UnsupportedOperationException(); }
	public ResourcePath normalize() { throw new UnsupportedOperationException(); }
	public ResourcePath resolve(Path path) { throw new UnsupportedOperationException(); }
	private ResourcePath get(List<String> segments) { throw new UnsupportedOperationException(); }
	ResourcePath get(String segmentName) { throw new UnsupportedOperationException(); }
	private static boolean isSpecial(ResourceFile file) { throw new UnsupportedOperationException(); }
	public ResourcePath relativize(Path path) { throw new UnsupportedOperationException(); }
	public URI toUri() { throw new UnsupportedOperationException(); }
	public ResourcePath toAbsolutePath() { throw new UnsupportedOperationException(); }
	public ResourcePath toRealPath(LinkOption... linkOptions) { throw new UnsupportedOperationException(); }
	public WatchKey register(WatchService watcher, Kind<?>[] events, Modifier... modifiers) { throw new UnsupportedOperationException(); }
	public int compareTo(Path path) { throw new UnsupportedOperationException(); }
	public boolean equals(Object o) { throw new UnsupportedOperationException(); }
	private boolean isNormal() { throw new UnsupportedOperationException(); }
	public int hashCode() { throw new UnsupportedOperationException(); }
	public String toString() { throw new UnsupportedOperationException(); }
	private String getPathString() { throw new UnsupportedOperationException(); }
	private ResourcePath toResourcePath(Path path) { throw new UnsupportedOperationException(); }
	public boolean isReadable() { throw new UnsupportedOperationException(); }
	public Path toPath() { throw new UnsupportedOperationException(); }
	public ResourceFile.Directory toDirectory() { throw new UnsupportedOperationException(); }
	public BasicFileAttributeView getAttributeView() { throw new UnsupportedOperationException(); }
	public BasicFileAttributes getAttributes() throws IOException { throw new UnsupportedOperationException(); }
	public ResourcePath() {}
}
