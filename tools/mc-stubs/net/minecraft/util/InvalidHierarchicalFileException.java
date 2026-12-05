package net.minecraft.util;

import com.google.common.collect.Lists;
import org.apache.commons.lang3.StringUtils;
import org.jspecify.annotations.Nullable;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.List;

public class InvalidHierarchicalFileException extends IOException {
	private static String FILE_NOT_FOUND_MESSAGE;
	private List<File> invalidFiles;
	private String errorMessage;
	public InvalidHierarchicalFileException(String message) { throw new UnsupportedOperationException(); }
	public InvalidHierarchicalFileException(String message, Throwable cause) { throw new UnsupportedOperationException(); }
	public void addInvalidKey(String key) { throw new UnsupportedOperationException(); }
	public void addInvalidFile(String fileName) { throw new UnsupportedOperationException(); }
	public String getMessage() { throw new UnsupportedOperationException(); }
	public static InvalidHierarchicalFileException wrap(Exception cause) { throw new UnsupportedOperationException(); }
	public static class File {
		public String name;
		private List<String> keys;
		public File() { throw new UnsupportedOperationException(); }
		void addKey(String key) { throw new UnsupportedOperationException(); }
		public String getName() { throw new UnsupportedOperationException(); }
		public String joinKeys() { throw new UnsupportedOperationException(); }
		public String toString() { throw new UnsupportedOperationException(); }
	}
	public InvalidHierarchicalFileException() {}
}
