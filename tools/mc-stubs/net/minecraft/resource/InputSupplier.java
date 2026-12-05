package net.minecraft.resource;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

public interface InputSupplier<T> {
	static InputSupplier<InputStream> create(Path path) { throw new UnsupportedOperationException(); }
	static InputSupplier<InputStream> create(ZipFile zipFile, ZipEntry zipEntry) { throw new UnsupportedOperationException(); }
	T get() throws IOException;
}
