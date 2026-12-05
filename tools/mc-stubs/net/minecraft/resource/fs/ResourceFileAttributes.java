package net.minecraft.resource.fs;

import org.jspecify.annotations.Nullable;
import java.nio.file.attribute.BasicFileAttributes;
import java.nio.file.attribute.FileTime;

abstract class ResourceFileAttributes implements BasicFileAttributes {
	private static FileTime EPOCH;
	public FileTime lastModifiedTime() { throw new UnsupportedOperationException(); }
	public FileTime lastAccessTime() { throw new UnsupportedOperationException(); }
	public FileTime creationTime() { throw new UnsupportedOperationException(); }
	public boolean isSymbolicLink() { throw new UnsupportedOperationException(); }
	public boolean isOther() { throw new UnsupportedOperationException(); }
	public long size() { throw new UnsupportedOperationException(); }
	public Object fileKey() { throw new UnsupportedOperationException(); }
}
