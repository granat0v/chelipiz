package net.minecraft.structure;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.Maps;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.datafixers.DataFixer;
import com.mojang.logging.LogUtils;
import net.minecraft.SharedConstants;
import net.minecraft.block.Block;
import net.minecraft.data.DataWriter;
import net.minecraft.data.dev.NbtProvider;
import net.minecraft.datafixer.DataFixTypes;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.nbt.NbtHelper;
import net.minecraft.nbt.NbtIo;
import net.minecraft.nbt.NbtSizeTracker;
import net.minecraft.registry.RegistryEntryLookup;
import net.minecraft.resource.ResourceFinder;
import net.minecraft.resource.ResourceManager;
import net.minecraft.test.TestInstanceUtil;
import net.minecraft.util.FixedBufferInputStream;
import net.minecraft.util.Identifier;
import net.minecraft.util.InvalidIdentifierException;
import net.minecraft.util.WorldSavePath;
import net.minecraft.util.path.PathUtil;
import net.minecraft.world.level.storage.LevelStorage;
import org.apache.commons.io.IOUtils;
import org.slf4j.Logger;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.file.DirectoryStream;
import java.nio.file.Files;
import java.nio.file.InvalidPathException;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;
import java.nio.file.attribute.BasicFileAttributes;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Supplier;
import java.util.stream.Stream;

public class StructureTemplateManager {
	private static Logger LOGGER;
	public static String STRUCTURE_DIRECTORY;
	private static String STRUCTURES_DIRECTORY;
	private static String NBT_EXTENSION;
	private static String SNBT_EXTENSION;
	private static ResourceFinder STRUCTURE_NBT_FINDER;
	private Map<Identifier, Optional<StructureTemplate>> templates;
	private DataFixer dataFixer;
	private ResourceManager resourceManager;
	private Path generatedPath;
	private List<Provider> providers;
	private RegistryEntryLookup<Block> blockLookup;
	public StructureTemplateManager(ResourceManager resourceManager, LevelStorage.Session session, DataFixer dataFixer, RegistryEntryLookup<Block> blockLookup) { throw new UnsupportedOperationException(); }
	public StructureTemplate getTemplateOrBlank(Identifier id) { throw new UnsupportedOperationException(); }
	public Optional<StructureTemplate> getTemplate(Identifier id) { throw new UnsupportedOperationException(); }
	public Stream<Identifier> streamTemplates() { throw new UnsupportedOperationException(); }
	private Optional<StructureTemplate> loadTemplate(Identifier id) { throw new UnsupportedOperationException(); }
	public void setResourceManager(ResourceManager resourceManager) { throw new UnsupportedOperationException(); }
	private Optional<StructureTemplate> loadTemplateFromResource(Identifier id) { throw new UnsupportedOperationException(); }
	private Stream<Identifier> streamTemplatesFromResource() { throw new UnsupportedOperationException(); }
	private Optional<StructureTemplate> loadTemplateFromGameTestFile(Identifier id) { throw new UnsupportedOperationException(); }
	private Stream<Identifier> streamTemplatesFromGameTestFile() { throw new UnsupportedOperationException(); }
	private Optional<StructureTemplate> loadTemplateFromFile(Identifier id) { throw new UnsupportedOperationException(); }
	private Stream<Identifier> streamTemplatesFromFile() { throw new UnsupportedOperationException(); }
	private void streamTemplates(Path directory, String namespace, String fileExtension, Consumer<Identifier> idConsumer) { throw new UnsupportedOperationException(); }
	private String toRelativePath(Path root, Path path) { throw new UnsupportedOperationException(); }
	private Optional<StructureTemplate> loadTemplateFromSnbt(Identifier id, Path directory) { throw new UnsupportedOperationException(); }
	private Optional<StructureTemplate> loadTemplate(TemplateFileOpener opener, Consumer<Throwable> errorHandler) { throw new UnsupportedOperationException(); }
	private StructureTemplate readTemplate(InputStream stream) throws IOException { throw new UnsupportedOperationException(); }
	public StructureTemplate createTemplate(NbtCompound nbt) { throw new UnsupportedOperationException(); }
	public boolean saveTemplate(Identifier id) { throw new UnsupportedOperationException(); }
	public Path getTemplatePath(Identifier id, String extension) { throw new UnsupportedOperationException(); }
	public void unloadTemplate(Identifier id) { throw new UnsupportedOperationException(); }
	record Provider(Function<Identifier, Optional<StructureTemplate>> loader, Supplier<Stream<Identifier>> lister) {
	}
	interface TemplateFileOpener {
		InputStream open() throws IOException;
	}
	public StructureTemplateManager() {}
}
