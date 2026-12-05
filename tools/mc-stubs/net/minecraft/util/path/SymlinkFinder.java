package net.minecraft.util.path;

import java.io.IOException;
import java.nio.file.FileVisitResult;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;
import java.nio.file.PathMatcher;
import java.nio.file.SimpleFileVisitor;
import java.nio.file.attribute.BasicFileAttributes;
import java.util.ArrayList;
import java.util.List;

public class SymlinkFinder {
	private PathMatcher matcher;
	public SymlinkFinder(PathMatcher matcher) { throw new UnsupportedOperationException(); }
	public void validate(Path path, List<SymlinkEntry> results) throws IOException { throw new UnsupportedOperationException(); }
	public List<SymlinkEntry> validate(Path path) throws IOException { throw new UnsupportedOperationException(); }
	public List<SymlinkEntry> collect(Path path, boolean resolveSymlink) throws IOException { throw new UnsupportedOperationException(); }
	public void validateRecursively(Path path, List<SymlinkEntry> results) throws IOException { throw new UnsupportedOperationException(); }
	public SymlinkFinder() {}
}
