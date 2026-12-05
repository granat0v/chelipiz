package net.minecraft.util.context;

import com.google.common.collect.Sets;
import org.jetbrains.annotations.Contract;
import org.jspecify.annotations.Nullable;
import java.util.IdentityHashMap;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;

public class ContextParameterMap {
	private Map<ContextParameter<?>, Object> map;
	public ContextParameterMap(Map<ContextParameter<?>, Object> map) { throw new UnsupportedOperationException(); }
	public boolean contains(ContextParameter<?> parameter) { throw new UnsupportedOperationException(); }
	public <T>T getOrThrow(ContextParameter<T> parameter) { throw new UnsupportedOperationException(); }
	public <T>T getNullable(ContextParameter<T> parameter) { throw new UnsupportedOperationException(); }
	public <T>T getOrDefault(ContextParameter<T> parameter, T defaultValue) { throw new UnsupportedOperationException(); }
	public static class Builder {
		private Map<ContextParameter<?>, Object> map;
		public <T>ContextParameterMap.Builder add(ContextParameter<T> parameter, T value) { throw new UnsupportedOperationException(); }
		public <T>ContextParameterMap.Builder addNullable(ContextParameter<T> parameter, T value) { throw new UnsupportedOperationException(); }
		public <T>T getOrThrow(ContextParameter<T> parameter) { throw new UnsupportedOperationException(); }
		public <T>T getNullable(ContextParameter<T> parameter) { throw new UnsupportedOperationException(); }
		public ContextParameterMap build(ContextType type) { throw new UnsupportedOperationException(); }
	}
	public ContextParameterMap() {}
}
