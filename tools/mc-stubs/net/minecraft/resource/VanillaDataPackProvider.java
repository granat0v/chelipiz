package net.minecraft.resource;

import com.google.common.annotations.VisibleForTesting;
import net.minecraft.SharedConstants;
import net.minecraft.registry.VersionedIdentifier;
import net.minecraft.resource.featuretoggle.FeatureFlags;
import net.minecraft.resource.metadata.PackFeatureSetMetadata;
import net.minecraft.resource.metadata.PackResourceMetadata;
import net.minecraft.resource.metadata.ResourceMetadataMap;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import net.minecraft.util.WorldSavePath;
import net.minecraft.util.path.SymlinkFinder;
import net.minecraft.world.level.storage.LevelStorage;
import org.jspecify.annotations.Nullable;
import java.nio.file.Path;
import java.util.Optional;

public class VanillaDataPackProvider extends VanillaResourcePackProvider {
	private static PackResourceMetadata METADATA;
	private static PackFeatureSetMetadata FEATURE_FLAGS;
	private static ResourceMetadataMap METADATA_MAP;
	private static ResourcePackInfo INFO;
	private static ResourcePackPosition BOTTOM_POSITION;
	private static ResourcePackPosition TOP_POSITION;
	private static Identifier ID;
	public VanillaDataPackProvider(SymlinkFinder symlinkFinder) { throw new UnsupportedOperationException(); }
	private static ResourcePackInfo createInfo(String id, Text title) { throw new UnsupportedOperationException(); }
	public static DefaultResourcePack createDefaultPack() { throw new UnsupportedOperationException(); }
	protected Text getDisplayName(String id) { throw new UnsupportedOperationException(); }
	protected ResourcePackProfile createDefault(ResourcePack pack) { throw new UnsupportedOperationException(); }
	protected ResourcePackProfile create(String fileName, ResourcePackProfile.PackFactory packFactory, Text displayName) { throw new UnsupportedOperationException(); }
	public static ResourcePackManager createManager(Path dataPacksPath, SymlinkFinder symlinkFinder) { throw new UnsupportedOperationException(); }
	public static ResourcePackManager createClientManager() { throw new UnsupportedOperationException(); }
	public static ResourcePackManager createManager(LevelStorage.Session session) { throw new UnsupportedOperationException(); }
	public VanillaDataPackProvider() {}
}
