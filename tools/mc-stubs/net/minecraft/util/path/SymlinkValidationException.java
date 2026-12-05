package net.minecraft.util.path;

import java.nio.file.Path;
import java.util.List;
import java.util.stream.Collectors;

public class SymlinkValidationException extends Exception {
	private Path path;
	private List<SymlinkEntry> symlinks;
	public SymlinkValidationException(Path path, List<SymlinkEntry> symlinks) { throw new UnsupportedOperationException(); }
	public String getMessage() { throw new UnsupportedOperationException(); }
	public static String getMessage(Path path, List<SymlinkEntry> symlinks) { throw new UnsupportedOperationException(); }
	public SymlinkValidationException() {}
}
