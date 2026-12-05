package net.minecraft.resource.fs;

import org.jspecify.annotations.Nullable;
import java.io.IOException;
import java.nio.file.FileStore;
import java.nio.file.attribute.BasicFileAttributeView;
import java.nio.file.attribute.FileAttributeView;
import java.nio.file.attribute.FileStoreAttributeView;

class ResourceFileStore extends FileStore {
	private String name;
	public ResourceFileStore(String name) { throw new UnsupportedOperationException(); }
	public String name() { throw new UnsupportedOperationException(); }
	public String type() { throw new UnsupportedOperationException(); }
	public boolean isReadOnly() { throw new UnsupportedOperationException(); }
	public long getTotalSpace() { throw new UnsupportedOperationException(); }
	public long getUsableSpace() { throw new UnsupportedOperationException(); }
	public long getUnallocatedSpace() { throw new UnsupportedOperationException(); }
	public boolean supportsFileAttributeView(Class<? extends FileAttributeView> type) { throw new UnsupportedOperationException(); }
	public boolean supportsFileAttributeView(String name) { throw new UnsupportedOperationException(); }
	public <V extends FileStoreAttributeView>V getFileStoreAttributeView(Class<V> type) { throw new UnsupportedOperationException(); }
	public Object getAttribute(String attribute) throws IOException { throw new UnsupportedOperationException(); }
	public ResourceFileStore() {}
}
