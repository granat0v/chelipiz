package net.minecraft.resource;

import com.google.common.annotations.VisibleForTesting;
import com.google.common.collect.Sets;
import com.mojang.logging.LogUtils;
import net.minecraft.util.Identifier;
import org.apache.commons.io.IOUtils;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

public class ZipResourcePack extends AbstractFileResourcePack {
	static Logger LOGGER;
	private static char ZIP_PATH_SEPARATOR;
	private ZipResourcePack.ZipFileWrapper zipFile;
	private String overlay;
	public ZipResourcePack(ResourcePackInfo info, ZipResourcePack.ZipFileWrapper zipFile, String overlay) { throw new UnsupportedOperationException(); }
	private static String toPath(ResourceType type, Identifier id) { throw new UnsupportedOperationException(); }
	public InputSupplier<InputStream> openRoot(String... segments) { throw new UnsupportedOperationException(); }
	public InputSupplier<InputStream> open(ResourceType type, Identifier id) { throw new UnsupportedOperationException(); }
	private String appendOverlayPrefix(String path) { throw new UnsupportedOperationException(); }
	private InputSupplier<InputStream> openFile(String path) { throw new UnsupportedOperationException(); }
	public Set<String> getNamespaces(ResourceType type) { throw new UnsupportedOperationException(); }
	public static String getNamespace(String prefix, String entryName) { throw new UnsupportedOperationException(); }
	public void close() { throw new UnsupportedOperationException(); }
	public void findResources(ResourceType type, String namespace, String prefix, ResourcePack.ResultConsumer consumer) { throw new UnsupportedOperationException(); }
	public static class ZipBackedFactory implements ResourcePackProfile.PackFactory {
		private File file;
		public ZipBackedFactory(Path path) { throw new UnsupportedOperationException(); }
		public ZipBackedFactory(File file) { throw new UnsupportedOperationException(); }
		public ResourcePack open(ResourcePackInfo info) { throw new UnsupportedOperationException(); }
		public ResourcePack openWithOverlays(ResourcePackInfo info, ResourcePackProfile.Metadata metadata) { throw new UnsupportedOperationException(); }
		public ZipBackedFactory() {}
	}
	static class ZipFileWrapper implements AutoCloseable {
		public File file;
		private ZipFile zip;
		private boolean closed;
		public ZipFileWrapper(File file) { throw new UnsupportedOperationException(); }
		ZipFile open() { throw new UnsupportedOperationException(); }
		public void close() { throw new UnsupportedOperationException(); }
		protected void finalize() throws Throwable { throw new UnsupportedOperationException(); }
		public ZipFileWrapper() {}
	}
	public ZipResourcePack() {}
}
