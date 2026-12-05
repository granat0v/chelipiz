package net.minecraft.util.collection;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableList.Builder;
import com.mojang.logging.LogUtils;
import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.util.StringIdentifiable;
import net.minecraft.util.dynamic.Codecs;
import org.slf4j.Logger;
import java.util.List;
import java.util.Optional;
import java.util.stream.Stream;

public interface ListOperation {
	public static final MapCodec<ListOperation> UNLIMITED_SIZE_CODEC = null;
	static MapCodec<ListOperation> createCodec(int maxSize) { throw new UnsupportedOperationException(); }
	Mode getMode();
	default <T>List<T> apply(List<T> current, List<T> values) { throw new UnsupportedOperationException(); }
	<T>List<T> apply(List<T> current, List<T> values, int maxSize);
	class Append implements ListOperation {
		private static Logger LOGGER;
		public static Append INSTANCE;
		public static MapCodec<Append> CODEC;
		public Append() { throw new UnsupportedOperationException(); }
		public Mode getMode() { throw new UnsupportedOperationException(); }
		public <T>List<T> apply(List<T> current, List<T> values, int maxSize) { throw new UnsupportedOperationException(); }
	}
	record Insert(int offset) implements ListOperation {
		private static Logger LOGGER;
		public static MapCodec<Insert> CODEC;
		public Mode getMode() { throw new UnsupportedOperationException(); }
		public <T>List<T> apply(List<T> current, List<T> values, int maxSize) { throw new UnsupportedOperationException(); }
	}
	enum Mode implements StringIdentifiable {
		REPLACE_ALL, REPLACE_SECTION, INSERT, APPEND;
		Mode() {}
		public static Codec<Mode> CODEC;
		private String id;
		public MapCodec<? extends ListOperation> codec;
		Mode(String id, MapCodec<? extends ListOperation> codec) { throw new UnsupportedOperationException(); }
		public MapCodec<? extends ListOperation> getCodec() { throw new UnsupportedOperationException(); }
		public String asString() { throw new UnsupportedOperationException(); }
	}
	class ReplaceAll implements ListOperation {
		public static ReplaceAll INSTANCE;
		public static MapCodec<ReplaceAll> CODEC;
		public ReplaceAll() { throw new UnsupportedOperationException(); }
		public Mode getMode() { throw new UnsupportedOperationException(); }
		public <T>List<T> apply(List<T> current, List<T> values, int maxSize) { throw new UnsupportedOperationException(); }
	}
	record ReplaceSection(int offset, Optional<Integer> size) implements ListOperation {
		private static Logger LOGGER;
		public static MapCodec<ReplaceSection> CODEC;
		public Mode getMode() { throw new UnsupportedOperationException(); }
		public <T>List<T> apply(List<T> current, List<T> values, int maxSize) { throw new UnsupportedOperationException(); }
	}
	record Values<T>(List<T> value, ListOperation operation) {
		public static <T>Codec<Values<T>> createCodec(Codec<T> codec, int maxSize) { throw new UnsupportedOperationException(); }
		public List<T> apply(List<T> current) { throw new UnsupportedOperationException(); }
	}
}
