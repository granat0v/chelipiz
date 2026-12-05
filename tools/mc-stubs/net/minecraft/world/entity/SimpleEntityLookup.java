package net.minecraft.world.entity;

import net.minecraft.util.TypeFilter;
import net.minecraft.util.function.LazyIterationConsumer;
import net.minecraft.util.math.Box;
import org.jspecify.annotations.Nullable;
import java.util.UUID;
import java.util.function.Consumer;

public class SimpleEntityLookup<T> implements EntityLookup<T> {
	private EntityIndex<T> index;
	private SectionedEntityCache<T> cache;
	public SimpleEntityLookup(EntityIndex<T> index, SectionedEntityCache<T> cache) { throw new UnsupportedOperationException(); }
	public T get(int id) { throw new UnsupportedOperationException(); }
	public T get(UUID uuid) { throw new UnsupportedOperationException(); }
	public Iterable<T> iterate() { throw new UnsupportedOperationException(); }
	public <U extends T>void forEach(TypeFilter<T, U> filter, LazyIterationConsumer<U> consumer) { throw new UnsupportedOperationException(); }
	public void forEachIntersects(Box box, Consumer<T> action) { throw new UnsupportedOperationException(); }
	public <U extends T>void forEachIntersects(TypeFilter<T, U> filter, Box box, LazyIterationConsumer<U> consumer) { throw new UnsupportedOperationException(); }
	public SimpleEntityLookup() {}
}
