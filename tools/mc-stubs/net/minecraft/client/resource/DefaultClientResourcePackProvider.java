package net.minecraft.client.resource;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.SharedConstants;
import net.minecraft.registry.VersionedIdentifier;
import net.minecraft.resource.*;
import net.minecraft.resource.metadata.PackResourceMetadata;
import net.minecraft.resource.metadata.ResourceMetadataMap;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import net.minecraft.util.path.SymlinkFinder;
import org.jspecify.annotations.Nullable;
import java.nio.file.FileSystems;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Map;
import java.util.Optional;
import java.util.function.BiConsumer;
import java.util.function.Function;

public class DefaultClientResourcePackProvider extends VanillaResourcePackProvider {
	private static PackResourceMetadata METADATA;
	private static ResourceMetadataMap METADATA_MAP;
	public static String HIGH_CONTRAST_ID;
	private static Map<String, Text> PROFILE_NAME_TEXTS;
	private static ResourcePackInfo INFO;
	private static ResourcePackPosition REQUIRED_POSITION;
	private static ResourcePackPosition OPTIONAL_POSITION;
	private static Identifier ID;
	private Path resourcePacksPath;
	public DefaultClientResourcePackProvider(Path assetsPath, SymlinkFinder symlinkFinder) { throw new UnsupportedOperationException(); }
	private static ResourcePackInfo createInfo(String id, Text title) { throw new UnsupportedOperationException(); }
	private Path getResourcePacksPath(Path path) { throw new UnsupportedOperationException(); }
	private static DefaultResourcePack createDefaultPack(Path assetsPath) { throw new UnsupportedOperationException(); }
	protected Text getDisplayName(String id) { throw new UnsupportedOperationException(); }
	protected ResourcePackProfile createDefault(ResourcePack pack) { throw new UnsupportedOperationException(); }
	protected ResourcePackProfile create(String fileName, ResourcePackProfile.PackFactory packFactory, Text displayName) { throw new UnsupportedOperationException(); }
	protected void forEachProfile(BiConsumer<String, Function<String, ResourcePackProfile>> consumer) { throw new UnsupportedOperationException(); }
	public DefaultClientResourcePackProvider() {}
}
