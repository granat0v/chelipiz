package net.minecraft.resource;

import com.mojang.logging.LogUtils;
import net.minecraft.resource.fs.ResourceFileSystem;
import net.minecraft.text.Text;
import net.minecraft.util.path.PathUtil;
import net.minecraft.util.path.SymlinkEntry;
import net.minecraft.util.path.SymlinkFinder;
import net.minecraft.util.path.SymlinkValidationException;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import java.io.IOException;
import java.nio.file.DirectoryStream;
import java.nio.file.FileSystem;
import java.nio.file.FileSystems;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.function.BiConsumer;
import java.util.function.Consumer;

public class FileResourcePackProvider implements ResourcePackProvider {
	static Logger LOGGER;
	private static ResourcePackPosition POSITION;
	private Path packsDir;
	private ResourceType type;
	private ResourcePackSource source;
	private SymlinkFinder symlinkFinder;
	public FileResourcePackProvider(Path packsDir, ResourceType type, ResourcePackSource source, SymlinkFinder symlinkFinder) { throw new UnsupportedOperationException(); }
	private static String getFileName(Path path) { throw new UnsupportedOperationException(); }
	public void register(Consumer<ResourcePackProfile> profileAdder) { throw new UnsupportedOperationException(); }
	private ResourcePackInfo createPackInfo(Path path) { throw new UnsupportedOperationException(); }
	public static void forEachProfile(Path path, SymlinkFinder symlinkFinder, BiConsumer<Path, ResourcePackProfile.PackFactory> callback) throws IOException { throw new UnsupportedOperationException(); }
	static class PackOpenerImpl extends ResourcePackOpener<ResourcePackProfile.PackFactory> {
		public PackOpenerImpl(SymlinkFinder symlinkFinder) { throw new UnsupportedOperationException(); }
		protected ResourcePackProfile.PackFactory openZip(Path path) { throw new UnsupportedOperationException(); }
		protected ResourcePackProfile.PackFactory openDirectory(Path path) { throw new UnsupportedOperationException(); }
		public PackOpenerImpl() {}
	}
	public FileResourcePackProvider() {}
}
