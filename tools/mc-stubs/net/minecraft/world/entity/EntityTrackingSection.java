package net.minecraft.world.entity;

import com.mojang.logging.LogUtils;
import net.minecraft.util.TypeFilter;
import net.minecraft.util.annotation.Debug;
import net.minecraft.util.collection.TypeFilterableList;
import net.minecraft.util.function.LazyIterationConsumer;
import net.minecraft.util.math.Box;
import org.slf4j.Logger;
import java.util.Collection;
import java.util.stream.Stream;

public class EntityTrackingSection<T> {
	private static Logger LOGGER;
	private TypeFilterableList<T> collection;
	private EntityTrackingStatus status;
	public EntityTrackingSection(Class<T> entityClass, EntityTrackingStatus status) { throw new UnsupportedOperationException(); }
	public void add(T entity) { throw new UnsupportedOperationException(); }
	public boolean remove(T entity) { throw new UnsupportedOperationException(); }
	public LazyIterationConsumer.NextIteration forEach(Box box, LazyIterationConsumer<T> consumer) { throw new UnsupportedOperationException(); }
	public <U extends T>LazyIterationConsumer.NextIteration forEach(TypeFilter<T, U> type, Box box, LazyIterationConsumer<? super U> consumer) { throw new UnsupportedOperationException(); }
	public boolean isEmpty() { throw new UnsupportedOperationException(); }
	public Stream<T> stream() { throw new UnsupportedOperationException(); }
	public EntityTrackingStatus getStatus() { throw new UnsupportedOperationException(); }
	public EntityTrackingStatus swapStatus(EntityTrackingStatus newStatus) { throw new UnsupportedOperationException(); }
	public int size() { throw new UnsupportedOperationException(); }
	public EntityTrackingSection() {}
}
