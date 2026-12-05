package net.minecraft.resource.metadata;

import com.google.common.annotations.VisibleForTesting;
import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.resource.PackVersion;
import net.minecraft.resource.ResourceType;
import net.minecraft.util.dynamic.Range;
import java.util.List;
import java.util.regex.Pattern;

public record PackOverlaysMetadata(List<Entry> overlays) {
	private static Pattern DIRECTORY_NAME_PATTERN;
	public static ResourceMetadataSerializer<PackOverlaysMetadata> CLIENT_RESOURCES_SERIALIZER;
	public static ResourceMetadataSerializer<PackOverlaysMetadata> SERVER_DATA_SERIALIZER;
	private static DataResult<String> validate(String directoryName) { throw new UnsupportedOperationException(); }
	public static Codec<PackOverlaysMetadata> createCodec(ResourceType type) { throw new UnsupportedOperationException(); }
	public static ResourceMetadataSerializer<PackOverlaysMetadata> getSerializerFor(ResourceType type) { throw new UnsupportedOperationException(); }
	public List<String> getAppliedOverlays(PackVersion version) { throw new UnsupportedOperationException(); }
	public record Entry(Range<PackVersion> format, String overlay) {
		static Codec<List<Entry>> createCodec(ResourceType type) { throw new UnsupportedOperationException(); }
		public boolean isValid(PackVersion version) { throw new UnsupportedOperationException(); }
		record Holder(PackVersion.Format format, String overlay) implements PackVersion.FormatHolder {
			static Codec<Holder> CODEC;
			public String toString() { throw new UnsupportedOperationException(); }
		}
	}
}
