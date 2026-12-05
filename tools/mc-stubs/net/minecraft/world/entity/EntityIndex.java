package net.minecraft.world.entity;

import com.google.common.collect.Iterables;
import com.google.common.collect.Maps;
import com.mojang.logging.LogUtils;
import it.unimi.dsi.fastutil.ints.Int2ObjectLinkedOpenHashMap;
import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import net.minecraft.util.TypeFilter;
import net.minecraft.util.function.LazyIterationConsumer;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import java.util.Map;
import java.util.UUID;

public class EntityIndex<T> {
	private static Logger LOGGER;
	private Int2ObjectMap<T> idToEntity;
	private Map<UUID, T> uuidToEntity;
	public <U extends T>void forEach(TypeFilter<T, U> filter, LazyIterationConsumer<U> consumer) { throw new UnsupportedOperationException(); }
	public Iterable<T> iterate() { throw new UnsupportedOperationException(); }
	public void add(T entity) { throw new UnsupportedOperationException(); }
	public void remove(T entity) { throw new UnsupportedOperationException(); }
	public T get(int id) { throw new UnsupportedOperationException(); }
	public T get(UUID uuid) { throw new UnsupportedOperationException(); }
	public int size() { throw new UnsupportedOperationException(); }
}
