package net.minecraft.resource.fs;

import org.jspecify.annotations.Nullable;
import java.io.IOException;
import java.net.URI;
import java.nio.channels.SeekableByteChannel;
import java.nio.file.*;
import java.nio.file.DirectoryStream.Filter;
import java.nio.file.attribute.BasicFileAttributeView;
import java.nio.file.attribute.BasicFileAttributes;
import java.nio.file.attribute.FileAttribute;
import java.nio.file.attribute.FileAttributeView;
import java.nio.file.spi.FileSystemProvider;
import java.util.Map;
import java.util.Set;

class ResourceFileSystemProvider extends FileSystemProvider {
	public static String SCHEME;
	public String getScheme() { throw new UnsupportedOperationException(); }
	public FileSystem newFileSystem(URI uri, Map<String, ?> env) { throw new UnsupportedOperationException(); }
	public FileSystem getFileSystem(URI uri) { throw new UnsupportedOperationException(); }
	public Path getPath(URI uri) { throw new UnsupportedOperationException(); }
	public SeekableByteChannel newByteChannel(Path path, Set<? extends OpenOption> options, FileAttribute<?>... attrs) throws IOException { throw new UnsupportedOperationException(); }
	public DirectoryStream<Path> newDirectoryStream(Path dir, Filter<? super Path> filter) throws IOException { throw new UnsupportedOperationException(); }
	public void createDirectory(Path dir, FileAttribute<?>... attrs) { throw new UnsupportedOperationException(); }
	public void delete(Path path) { throw new UnsupportedOperationException(); }
	public void copy(Path source, Path target, CopyOption... options) { throw new UnsupportedOperationException(); }
	public void move(Path source, Path target, CopyOption... options) { throw new UnsupportedOperationException(); }
	public boolean isSameFile(Path path, Path path2) { throw new UnsupportedOperationException(); }
	public boolean isHidden(Path path) { throw new UnsupportedOperationException(); }
	public FileStore getFileStore(Path path) { throw new UnsupportedOperationException(); }
	public void checkAccess(Path path, AccessMode... modes) throws IOException { throw new UnsupportedOperationException(); }
	public <V extends FileAttributeView>V getFileAttributeView(Path path, Class<V> type, LinkOption... options) { throw new UnsupportedOperationException(); }
	public <A extends BasicFileAttributes>A readAttributes(Path path, Class<A> type, LinkOption... options) throws IOException { throw new UnsupportedOperationException(); }
	public Map<String, Object> readAttributes(Path path, String attributes, LinkOption... options) { throw new UnsupportedOperationException(); }
	public void setAttribute(Path path, String attribute, Object value, LinkOption... options) { throw new UnsupportedOperationException(); }
	private static ResourcePath toResourcePath(Path path) { throw new UnsupportedOperationException(); }
}
