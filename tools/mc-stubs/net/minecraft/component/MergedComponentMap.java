package net.minecraft.component;

import it.unimi.dsi.fastutil.objects.*;
import org.jspecify.annotations.Nullable;
import java.util.*;
import java.util.Map.Entry;
import java.util.stream.Collectors;

public final class MergedComponentMap implements ComponentMap {
	private ComponentMap baseComponents;
	private Reference2ObjectMap<ComponentType<?>, Optional<?>> changedComponents;
	private boolean copyOnWrite;
	public MergedComponentMap(ComponentMap baseComponents) { throw new UnsupportedOperationException(); }
	public MergedComponentMap(ComponentMap baseComponents, Reference2ObjectMap<ComponentType<?>, Optional<?>> changedComponents, boolean copyOnWrite) { throw new UnsupportedOperationException(); }
	public static MergedComponentMap create(ComponentMap baseComponents, ComponentChanges changes) { throw new UnsupportedOperationException(); }
	private static boolean shouldReuseChangesMap(ComponentMap baseComponents, Reference2ObjectMap<ComponentType<?>, Optional<?>> changedComponents) { throw new UnsupportedOperationException(); }
	public <T>T get(ComponentType<? extends T> type) { throw new UnsupportedOperationException(); }
	public boolean hasChanged(ComponentType<?> type) { throw new UnsupportedOperationException(); }
	public <T>T set(ComponentType<T> type, T value) { throw new UnsupportedOperationException(); }
	public <T>T set(Component<T> component) { throw new UnsupportedOperationException(); }
	public <T>T remove(ComponentType<? extends T> type) { throw new UnsupportedOperationException(); }
	public void applyChanges(ComponentChanges changes) { throw new UnsupportedOperationException(); }
	private void applyChange(ComponentType<?> type, Optional<?> change) { throw new UnsupportedOperationException(); }
	public void setChanges(ComponentChanges changes) { throw new UnsupportedOperationException(); }
	public void clearChanges() { throw new UnsupportedOperationException(); }
	public void setAll(ComponentMap components) { throw new UnsupportedOperationException(); }
	private void onWrite() { throw new UnsupportedOperationException(); }
	public Set<ComponentType<?>> getTypes() { throw new UnsupportedOperationException(); }
	public Iterator<Component<?>> iterator() { throw new UnsupportedOperationException(); }
	public int size() { throw new UnsupportedOperationException(); }
	public ComponentChanges getChanges() { throw new UnsupportedOperationException(); }
	public MergedComponentMap copy() { throw new UnsupportedOperationException(); }
	public ComponentMap immutableCopy() { throw new UnsupportedOperationException(); }
	public boolean equals(Object o) { throw new UnsupportedOperationException(); }
	public int hashCode() { throw new UnsupportedOperationException(); }
	public String toString() { throw new UnsupportedOperationException(); }
	public MergedComponentMap() {}
}
