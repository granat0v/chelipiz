package net.minecraft.resource;

import com.google.common.annotations.VisibleForTesting;
import com.mojang.logging.LogUtils;
import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.DataResult.Error;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.util.dynamic.Codecs;
import net.minecraft.util.dynamic.Range;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Optional;
import java.util.function.BiFunction;

public record PackVersion(int major, int minor) implements Comparable<PackVersion> {
	private static Logger LOGGER;
	private static int MIN_MULTI_VERSION_FORMAT;
	public static Codec<PackVersion> CODEC;
	public static Codec<PackVersion> ANY_CODEC;
	private static Codec<PackVersion> createCodec(int impliedMinorVersion) { throw new UnsupportedOperationException(); }
	public static <ResultType, HolderType extends PackVersion.FormatHolder>DataResult<List<ResultType>> validate(List<HolderType> holders, int lastOldPackVersion, BiFunction<HolderType, Range<PackVersion>, ResultType> toResult) { throw new UnsupportedOperationException(); }
	public static int getLastOldPackVersion(ResourceType type) { throw new UnsupportedOperationException(); }
	public static MapCodec<Range<PackVersion>> createRangeCodec(ResourceType type) { throw new UnsupportedOperationException(); }
	public static PackVersion of(int major, int minor) { throw new UnsupportedOperationException(); }
	public static PackVersion of(int major) { throw new UnsupportedOperationException(); }
	public Range<PackVersion> majorRange() { throw new UnsupportedOperationException(); }
	public int compareTo(PackVersion other) { throw new UnsupportedOperationException(); }
	public String toString() { throw new UnsupportedOperationException(); }
	public record Format(Optional<PackVersion> min, Optional<PackVersion> max, Optional<Integer> format, Optional<Range<Integer>> supported) {
		static MapCodec<PackVersion.Format> PACK_CODEC;
		public static MapCodec<PackVersion.Format> OVERLAY_CODEC;
		public static PackVersion.Format ofRange(Range<PackVersion> range, int lastOldPackVersion) { throw new UnsupportedOperationException(); }
		public int minMajor() { throw new UnsupportedOperationException(); }
		public DataResult<Range<PackVersion>> validate(int lastOldPackVersion, boolean pack, boolean supportsOld, String packDescriptor, String supportedFormatsKey) { throw new UnsupportedOperationException(); }
		private DataResult<Range<PackVersion>> validateVersions(int lastOldPackVersion, boolean pack, boolean supportsOld, String packDescriptor, String supportedFormatsKey) { throw new UnsupportedOperationException(); }
		private DataResult<Range<PackVersion>> validateSupportedFormats(int lastOldPackVersion, boolean pack, String packDescriptor, String supportedFormatsKey) { throw new UnsupportedOperationException(); }
		private String validateMainFormat(int min, int max) { throw new UnsupportedOperationException(); }
	}
	public interface FormatHolder {
		PackVersion.Format format();
	}
}
