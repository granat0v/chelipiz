package net.minecraft.world.level.storage;

import net.minecraft.util.path.PathUtil;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.nio.charset.StandardCharsets;
import java.nio.file.AccessDeniedException;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;

public class SessionLock implements AutoCloseable {
	public static String SESSION_LOCK_FILE;
	private static ByteBuffer SNOWMAN;
	private FileChannel channel;
	private FileLock lock;
	public SessionLock(FileChannel channel, FileLock lock) { throw new UnsupportedOperationException(); }
	public static SessionLock create(Path path) throws IOException { throw new UnsupportedOperationException(); }
	public static boolean isLocked(Path path) throws IOException { throw new UnsupportedOperationException(); }
	public void close() throws IOException { throw new UnsupportedOperationException(); }
	public boolean isValid() { throw new UnsupportedOperationException(); }
	public static class AlreadyLockedException extends IOException {
		public AlreadyLockedException(Path path, String message) { throw new UnsupportedOperationException(); }
		public static AlreadyLockedException create(Path path) { throw new UnsupportedOperationException(); }
		public AlreadyLockedException() {}
	}
	public SessionLock() {}
}
