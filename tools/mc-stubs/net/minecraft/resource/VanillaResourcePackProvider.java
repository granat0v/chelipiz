package net.minecraft.resource;

import com.mojang.logging.LogUtils;
import net.minecraft.registry.VersionedIdentifier;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import net.minecraft.util.path.SymlinkFinder;
import org.apache.commons.lang3.StringUtils;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.Map;
import java.util.function.BiConsumer;
import java.util.function.Consumer;
import java.util.function.Function;

public abstract class VanillaResourcePackProvider implements ResourcePackProvider {
	private static Logger LOGGER;
	public static String VANILLA_KEY;
	public static String TESTS_KEY;
	public static VersionedIdentifier VANILLA_ID;
	private ResourceType type;
	private DefaultResourcePack resourcePack;
	private Identifier id;
	private SymlinkFinder symlinkFinder;
	public VanillaResourcePackProvider(ResourceType type, DefaultResourcePack resourcePack, Identifier id, SymlinkFinder symlinkFinder) { throw new UnsupportedOperationException(); }
	public void register(Consumer<ResourcePackProfile> profileAdder) { throw new UnsupportedOperationException(); }
	protected abstract ResourcePackProfile createDefault(ResourcePack pack);
	protected abstract Text getDisplayName(String id);
	public DefaultResourcePack getResourcePack() { throw new UnsupportedOperationException(); }
	private void forEachProfile(Consumer<ResourcePackProfile> consumer) { throw new UnsupportedOperationException(); }
	protected void forEachProfile(BiConsumer<String, Function<String, ResourcePackProfile>> consumer) { throw new UnsupportedOperationException(); }
	protected void forEachProfile(Path namespacedPath, BiConsumer<String, Function<String, ResourcePackProfile>> consumer) { throw new UnsupportedOperationException(); }
	private static String getFileName(Path path) { throw new UnsupportedOperationException(); }
	protected abstract ResourcePackProfile create(String fileName, ResourcePackProfile.PackFactory packFactory, Text displayName);
	protected static ResourcePackProfile.PackFactory createPackFactory(ResourcePack pack) { throw new UnsupportedOperationException(); }
	public VanillaResourcePackProvider() {}
}
