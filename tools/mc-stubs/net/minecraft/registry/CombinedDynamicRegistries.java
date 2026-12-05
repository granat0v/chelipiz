package net.minecraft.registry;

import net.minecraft.util.Util;
import java.util.*;
import java.util.stream.Stream;

public class CombinedDynamicRegistries<T> {
	private List<T> types;
	private List<DynamicRegistryManager.Immutable> registryManagers;
	private DynamicRegistryManager.Immutable combinedRegistryManager;
	public CombinedDynamicRegistries(List<T> types) { throw new UnsupportedOperationException(); }
	public CombinedDynamicRegistries(List<T> types, List<DynamicRegistryManager.Immutable> registryManagers) { throw new UnsupportedOperationException(); }
	private int getIndex(T type) { throw new UnsupportedOperationException(); }
	public DynamicRegistryManager.Immutable get(T type) { throw new UnsupportedOperationException(); }
	public DynamicRegistryManager.Immutable getPrecedingRegistryManagers(T type) { throw new UnsupportedOperationException(); }
	public DynamicRegistryManager.Immutable getSucceedingRegistryManagers(T type) { throw new UnsupportedOperationException(); }
	private DynamicRegistryManager.Immutable subset(int startIndex, int endIndex) { throw new UnsupportedOperationException(); }
	public CombinedDynamicRegistries<T> with(T type, DynamicRegistryManager.Immutable... registryManagers) { throw new UnsupportedOperationException(); }
	public CombinedDynamicRegistries<T> with(T type, List<DynamicRegistryManager.Immutable> newManagers) { throw new UnsupportedOperationException(); }
	public DynamicRegistryManager.Immutable getCombinedRegistryManager() { throw new UnsupportedOperationException(); }
	private static Map<RegistryKey<? extends Registry<?>>, Registry<?>> toRegistryMap(Stream<? extends DynamicRegistryManager> managers) { throw new UnsupportedOperationException(); }
	public CombinedDynamicRegistries() {}
}
