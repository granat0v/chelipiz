package net.minecraft.resource;

import com.google.common.base.Joiner;
import com.google.common.collect.Sets;
import com.mojang.logging.LogUtils;
import net.minecraft.SharedConstants;
import net.minecraft.util.Identifier;
import net.minecraft.util.Util;
import net.minecraft.util.path.PathUtil;
import org.apache.commons.lang3.StringUtils;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.DirectoryStream;
import java.nio.file.FileSystems;
import java.nio.file.Files;
import java.nio.file.NoSuchFileException;
import java.nio.file.NotDirectoryException;
import java.nio.file.Path;
import java.nio.file.attribute.BasicFileAttributes;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.stream.Stream;

public class DirectoryResourcePack extends AbstractFileResourcePack {
	private static Logger LOGGER;
	private static Joiner SEPARATOR_JOINER;
	private static String DS_STORE;
	private Path root;
	public DirectoryResourcePack(ResourcePackInfo info, Path root) { throw new UnsupportedOperationException(); }
	public InputSupplier<InputStream> openRoot(String... segments) { throw new UnsupportedOperationException(); }
	public static boolean isValidPath(Path path) { throw new UnsupportedOperationException(); }
	public InputSupplier<InputStream> open(ResourceType type, Identifier id) { throw new UnsupportedOperationException(); }
	public static InputSupplier<InputStream> open(Identifier id, Path path) { throw new UnsupportedOperationException(); }
	private static InputSupplier<InputStream> openIfValid(Path path) { throw new UnsupportedOperationException(); }
	public void findResources(ResourceType type, String namespace, String prefix, ResourcePack.ResultConsumer consumer) { throw new UnsupportedOperationException(); }
	public static void findResources(String namespace, Path path, List<String> prefixSegments, ResourcePack.ResultConsumer consumer) { throw new UnsupportedOperationException(); }
	private static boolean isRegularFile(Path path, BasicFileAttributes attributes) { throw new UnsupportedOperationException(); }
	public Set<String> getNamespaces(ResourceType type) { throw new UnsupportedOperationException(); }
	public void close() { throw new UnsupportedOperationException(); }
	public static class DirectoryBackedFactory implements ResourcePackProfile.PackFactory {
		private Path path;
		public DirectoryBackedFactory(Path path) { throw new UnsupportedOperationException(); }
		public ResourcePack open(ResourcePackInfo info) { throw new UnsupportedOperationException(); }
		public ResourcePack openWithOverlays(ResourcePackInfo info, ResourcePackProfile.Metadata metadata) { throw new UnsupportedOperationException(); }
		public DirectoryBackedFactory() {}
	}
	public DirectoryResourcePack() {}
}
