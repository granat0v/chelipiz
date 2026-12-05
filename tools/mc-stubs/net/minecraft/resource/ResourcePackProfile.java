package net.minecraft.resource;

import com.mojang.logging.LogUtils;
import net.minecraft.SharedConstants;
import net.minecraft.resource.featuretoggle.FeatureSet;
import net.minecraft.resource.metadata.PackFeatureSetMetadata;
import net.minecraft.resource.metadata.PackOverlaysMetadata;
import net.minecraft.resource.metadata.PackResourceMetadata;
import net.minecraft.text.Text;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import java.util.List;
import java.util.function.Function;

public class ResourcePackProfile {
	private static Logger LOGGER;
	private ResourcePackInfo info;
	private ResourcePackProfile.PackFactory packFactory;
	private ResourcePackProfile.Metadata metaData;
	private ResourcePackPosition position;
	public static ResourcePackProfile create(ResourcePackInfo info, ResourcePackProfile.PackFactory packFactory, ResourceType type, ResourcePackPosition position) { throw new UnsupportedOperationException(); }
	public ResourcePackProfile(ResourcePackInfo info, ResourcePackProfile.PackFactory packFactory, ResourcePackProfile.Metadata metaData, ResourcePackPosition position) { throw new UnsupportedOperationException(); }
	public static ResourcePackProfile.Metadata loadMetadata(ResourcePackInfo info, ResourcePackProfile.PackFactory packFactory, PackVersion version, ResourceType type) { throw new UnsupportedOperationException(); }
	public ResourcePackInfo getInfo() { throw new UnsupportedOperationException(); }
	public Text getDisplayName() { throw new UnsupportedOperationException(); }
	public Text getDescription() { throw new UnsupportedOperationException(); }
	public Text getInformationText(boolean enabled) { throw new UnsupportedOperationException(); }
	public ResourcePackCompatibility getCompatibility() { throw new UnsupportedOperationException(); }
	public FeatureSet getRequestedFeatures() { throw new UnsupportedOperationException(); }
	public ResourcePack createResourcePack() { throw new UnsupportedOperationException(); }
	public String getId() { throw new UnsupportedOperationException(); }
	public ResourcePackPosition getPosition() { throw new UnsupportedOperationException(); }
	public boolean isRequired() { throw new UnsupportedOperationException(); }
	public boolean isPinned() { throw new UnsupportedOperationException(); }
	public ResourcePackProfile.InsertionPosition getInitialPosition() { throw new UnsupportedOperationException(); }
	public ResourcePackSource getSource() { throw new UnsupportedOperationException(); }
	public boolean equals(Object o) { throw new UnsupportedOperationException(); }
	public int hashCode() { throw new UnsupportedOperationException(); }
	public enum InsertionPosition {
		TOP, BOTTOM;
		public <T>int insert(List<T> items, T item, Function<T, ResourcePackPosition> profileGetter, boolean listInverted) { throw new UnsupportedOperationException(); }
		public InsertionPosition inverse() { throw new UnsupportedOperationException(); }
	}
	public record Metadata(Text description, ResourcePackCompatibility compatibility, FeatureSet requestedFeatures, List<String> overlays) {
	}
	public interface PackFactory {
		ResourcePack open(ResourcePackInfo info);
		ResourcePack openWithOverlays(ResourcePackInfo info, ResourcePackProfile.Metadata metadata);
	}
	public ResourcePackProfile() {}
}
