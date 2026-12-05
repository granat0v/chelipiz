package net.minecraft.server.dedicated;

import com.google.common.base.MoreObjects;
import com.mojang.logging.LogUtils;
import net.minecraft.registry.DynamicRegistryManager;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import java.io.*;
import java.nio.charset.CharacterCodingException;
import java.nio.charset.CharsetDecoder;
import java.nio.charset.CodingErrorAction;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Objects;
import java.util.Properties;
import java.util.function.Function;
import java.util.function.IntFunction;
import java.util.function.Supplier;
import java.util.function.UnaryOperator;

public abstract class AbstractPropertiesHandler<T> {
	private static Logger LOGGER;
	protected Properties properties;
	public AbstractPropertiesHandler(Properties properties) { throw new UnsupportedOperationException(); }
	public static Properties loadProperties(Path path) { throw new UnsupportedOperationException(); }
	public void saveProperties(Path path) { throw new UnsupportedOperationException(); }
	private static <V extends Number>Function<String, V> wrapNumberParser(Function<String, V> parser) { throw new UnsupportedOperationException(); }
	protected static <V>Function<String, V> combineParser(IntFunction< V> intParser, Function<String, V> fallbackParser) { throw new UnsupportedOperationException(); }
	private String getStringValue(String key) { throw new UnsupportedOperationException(); }
	protected <V>V getDeprecated(String key, Function<String, V> stringifier) { throw new UnsupportedOperationException(); }
	protected <V>V get(String key, Function<String, V> parser, Function<V, String> stringifier, V fallback) { throw new UnsupportedOperationException(); }
	protected <V>AbstractPropertiesHandler<T>.PropertyAccessor<V> accessor(String key, Function<String, V> parser, Function<V, String> stringifier, V fallback) { throw new UnsupportedOperationException(); }
	protected <V>V get(String key, Function<String, V> parser, UnaryOperator<V> parsedTransformer, Function<V, String> stringifier, V fallback) { throw new UnsupportedOperationException(); }
	protected <V>V get(String key, Function<String, V> parser, V fallback) { throw new UnsupportedOperationException(); }
	protected <V>AbstractPropertiesHandler<T>.PropertyAccessor<V> accessor(String key, Function<String, V> parser, V fallback) { throw new UnsupportedOperationException(); }
	protected String getString(String key, String fallback) { throw new UnsupportedOperationException(); }
	protected String getDeprecatedString(String key) { throw new UnsupportedOperationException(); }
	protected int getInt(String key, int fallback) { throw new UnsupportedOperationException(); }
	protected AbstractPropertiesHandler<T>.PropertyAccessor<Integer> intAccessor(String key, int fallback) { throw new UnsupportedOperationException(); }
	protected AbstractPropertiesHandler<T>.PropertyAccessor<String> stringAccessor(String key, String fallback) { throw new UnsupportedOperationException(); }
	protected int transformedParseInt(String key, UnaryOperator<Integer> transformer, int fallback) { throw new UnsupportedOperationException(); }
	protected long parseLong(String key, long fallback) { throw new UnsupportedOperationException(); }
	protected boolean parseBoolean(String key, boolean fallback) { throw new UnsupportedOperationException(); }
	protected AbstractPropertiesHandler<T>.PropertyAccessor<Boolean> booleanAccessor(String key, boolean fallback) { throw new UnsupportedOperationException(); }
	protected Boolean getDeprecatedBoolean(String key) { throw new UnsupportedOperationException(); }
	protected Properties copyProperties() { throw new UnsupportedOperationException(); }
	protected abstract T create(DynamicRegistryManager registryManager, Properties properties);
	public class PropertyAccessor<V> implements Supplier<V> {
		private String key;
		private V value;
		private Function<V, String> stringifier;
		public PropertyAccessor(String key, V value, Function<V, String> stringifier) { throw new UnsupportedOperationException(); }
		public V get() { throw new UnsupportedOperationException(); }
		public T set(DynamicRegistryManager registryManager, V value) { throw new UnsupportedOperationException(); }
		public PropertyAccessor() {}
	}
	public AbstractPropertiesHandler() {}
}
