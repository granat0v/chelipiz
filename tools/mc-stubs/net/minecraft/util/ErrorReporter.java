package net.minecraft.util;

import com.google.common.collect.HashMultimap;
import com.google.common.collect.Multimap;
import net.minecraft.registry.RegistryKey;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.BiConsumer;
import java.util.stream.Collectors;

public interface ErrorReporter {
	public static final ErrorReporter EMPTY = null;
	ErrorReporter makeChild(Context context);
	void report(Error error);
	interface Context {
		String getName();
	}
	record CriterionContext(String name) implements Context {
		public String getName() { throw new UnsupportedOperationException(); }
	}
	interface Error {
		String getMessage();
	}
	class Impl implements ErrorReporter {
		public static Context CONTEXT;
		private Impl parent;
		private Context context;
		private Set<ErrorEntry> errors;
		public Impl() { throw new UnsupportedOperationException(); }
		public Impl(Context context) { throw new UnsupportedOperationException(); }
		public Impl(Impl parent, Context context) { throw new UnsupportedOperationException(); }
		public ErrorReporter makeChild(Context context) { throw new UnsupportedOperationException(); }
		public void report(Error error) { throw new UnsupportedOperationException(); }
		public boolean isEmpty() { throw new UnsupportedOperationException(); }
		public void apply(BiConsumer<String, Error> consumer) { throw new UnsupportedOperationException(); }
		public String getErrorsAsString() { throw new UnsupportedOperationException(); }
		public String getErrorsAsLongString() { throw new UnsupportedOperationException(); }
		record ErrorEntry(Impl source, Error error) {
		}
		record ErrorList(Context element, List<Error> errors, Map<Context, ErrorList> children) {
			public ErrorList get(Context context) { throw new UnsupportedOperationException(); }
			public List<String> getMessages() { throw new UnsupportedOperationException(); }
		}
	}
	record ListElementContext(int index) implements Context {
		public String getName() { throw new UnsupportedOperationException(); }
	}
	class Logging extends Impl implements AutoCloseable {
		private Logger logger;
		public Logging(Logger logger) { throw new UnsupportedOperationException(); }
		public Logging(Context context, Logger logger) { throw new UnsupportedOperationException(); }
		public void close() { throw new UnsupportedOperationException(); }
		public Logging() {}
	}
	record LootTableContext(RegistryKey<?> id) implements Context {
		public String getName() { throw new UnsupportedOperationException(); }
	}
	record MapElementContext(String key) implements Context {
		public String getName() { throw new UnsupportedOperationException(); }
	}
	record NamedListElementContext(String key, int index) implements Context {
		public String getName() { throw new UnsupportedOperationException(); }
	}
	record ReferenceLootTableContext(RegistryKey<?> id) implements Context {
		public String getName() { throw new UnsupportedOperationException(); }
	}
}
