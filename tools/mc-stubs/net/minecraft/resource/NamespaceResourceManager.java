package net.minecraft.resource;

import com.google.common.collect.ImmutableSet;
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.mojang.logging.LogUtils;
import it.unimi.dsi.fastutil.objects.Object2ObjectArrayMap;
import net.minecraft.resource.metadata.ResourceMetadata;
import net.minecraft.util.Identifier;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import java.io.IOException;
import java.io.InputStream;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.TreeMap;
import java.io.FilterInputStream;
import java.util.function.Predicate;
import java.util.function.Supplier;
import java.util.stream.Stream;

public class NamespaceResourceManager implements ResourceManager {
	static Logger LOGGER;
	protected List<FilterablePack> packList;
	private ResourceType type;
	private String namespace;
	public NamespaceResourceManager(ResourceType type, String namespace) { throw new UnsupportedOperationException(); }
	public void addPack(ResourcePack pack) { throw new UnsupportedOperationException(); }
	public void addPack(ResourcePack pack, Predicate<Identifier> filter) { throw new UnsupportedOperationException(); }
	public void addPack(String id, Predicate<Identifier> filter) { throw new UnsupportedOperationException(); }
	private void addPack(String id, ResourcePack underlyingPack, Predicate<Identifier> filter) { throw new UnsupportedOperationException(); }
	public Set<String> getAllNamespaces() { throw new UnsupportedOperationException(); }
	public Optional<Resource> getResource(Identifier identifier) { throw new UnsupportedOperationException(); }
	private static Resource createResource(ResourcePack pack, Identifier id, InputSupplier<InputStream> supplier, InputSupplier<ResourceMetadata> metadataSupplier) { throw new UnsupportedOperationException(); }
	private static InputSupplier<InputStream> wrapForDebug(Identifier id, ResourcePack pack, InputSupplier<InputStream> supplier) { throw new UnsupportedOperationException(); }
	public List<Resource> getAllResources(Identifier id) { throw new UnsupportedOperationException(); }
	private static boolean isMcmeta(Identifier id) { throw new UnsupportedOperationException(); }
	private static Identifier getMetadataFileName(Identifier id) { throw new UnsupportedOperationException(); }
	static Identifier getMetadataPath(Identifier id) { throw new UnsupportedOperationException(); }
	public Map<Identifier, Resource> findResources(String startingPath, Predicate<Identifier> allowedPathPredicate) { throw new UnsupportedOperationException(); }
	private InputSupplier<ResourceMetadata> createMetadataSupplier(Identifier id, int index) { throw new UnsupportedOperationException(); }
	private static InputSupplier<ResourceMetadata> getMetadataSupplier(InputSupplier<InputStream> supplier) { throw new UnsupportedOperationException(); }
	private static ResourceMetadata loadMetadata(InputSupplier<InputStream> supplier) throws IOException { throw new UnsupportedOperationException(); }
	private static void applyFilter(FilterablePack pack, Map<Identifier, EntryList> idToEntryList) { throw new UnsupportedOperationException(); }
	private void findAndAdd(FilterablePack pack, String startingPath, Predicate<Identifier> allowedPathPredicate, Map<Identifier, EntryList> idToEntryList) { throw new UnsupportedOperationException(); }
	public Map<Identifier, List<Resource>> findAllResources(String startingPath, Predicate<Identifier> allowedPathPredicate) { throw new UnsupportedOperationException(); }
	public Stream<ResourcePack> streamResourcePacks() { throw new UnsupportedOperationException(); }
	static class DebugInputStream extends FilterInputStream {
		private Supplier<String> leakMessage;
		private boolean closed;
		public DebugInputStream(InputStream parent, Identifier id, String packId) { throw new UnsupportedOperationException(); }
		public void close() throws IOException { throw new UnsupportedOperationException(); }
		protected void finalize() throws Throwable { throw new UnsupportedOperationException(); }
		public DebugInputStream() {}
	}
	record EntryList(Identifier id, Identifier metadataId, List<FileSource> fileSources, Map<ResourcePack, InputSupplier<InputStream>> metaSources) {
	}
	record FileSource(ResourcePack sourcePack, InputSupplier<InputStream> supplier) {
	}
	record FilterablePack(String name, ResourcePack underlying, Predicate<Identifier> filter) {
		public void removeFiltered(Collection<Identifier> ids) { throw new UnsupportedOperationException(); }
		public boolean isFiltered(Identifier id) { throw new UnsupportedOperationException(); }
	}
	public NamespaceResourceManager() {}
}
