package net.minecraft.resource;

import net.minecraft.util.path.SymlinkEntry;
import net.minecraft.util.path.SymlinkFinder;
import org.jspecify.annotations.Nullable;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;
import java.nio.file.attribute.BasicFileAttributes;
import java.util.List;

public abstract class ResourcePackOpener<T> {
	private static String ZIP_EXTENSION;
	private static String PACK_META_FILE;
	private SymlinkFinder symlinkFinder;
	public ResourcePackOpener(SymlinkFinder symlinkFinder) { throw new UnsupportedOperationException(); }
	public T open(Path path, List<SymlinkEntry> foundSymlinks) throws IOException { throw new UnsupportedOperationException(); }
	protected abstract T openZip(Path path) throws IOException;
	protected abstract T openDirectory(Path path) throws IOException;
	public ResourcePackOpener() {}
}
