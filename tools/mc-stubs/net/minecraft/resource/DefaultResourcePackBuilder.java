package net.minecraft.resource;

import com.google.common.collect.ImmutableMap;
import com.mojang.logging.LogUtils;
import net.minecraft.resource.metadata.ResourceMetadataMap;
import net.minecraft.util.Util;
import net.minecraft.util.path.PathResolving;
import org.slf4j.Logger;
import java.io.IOException;
import java.net.URI;
import java.net.URL;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.EnumMap;
import java.util.Enumeration;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Consumer;

public class DefaultResourcePackBuilder {
	private static Logger LOGGER;
	private static String JAR_SCHEME;
	private static String FILE_SCHEME;
	public static Consumer<DefaultResourcePackBuilder> callback;
	private static Map<ResourceType, Path> RESOURCE_TYPE_TO_PATH;
	private Set<Path> rootPaths;
	private Map<ResourceType, Set<Path>> paths;
	private ResourceMetadataMap metadataMap;
	private Set<String> namespaces;
	private boolean exists(Path path) { throw new UnsupportedOperationException(); }
	private void addRootPath(Path path) { throw new UnsupportedOperationException(); }
	private void addPath(ResourceType type, Path path) { throw new UnsupportedOperationException(); }
	public DefaultResourcePackBuilder withDefaultPaths() { throw new UnsupportedOperationException(); }
	public DefaultResourcePackBuilder withPaths(ResourceType type, Class<?> clazz) { throw new UnsupportedOperationException(); }
	public DefaultResourcePackBuilder runCallback() { throw new UnsupportedOperationException(); }
	public DefaultResourcePackBuilder withRoot(Path root) { throw new UnsupportedOperationException(); }
	public DefaultResourcePackBuilder withPath(ResourceType type, Path path) { throw new UnsupportedOperationException(); }
	public DefaultResourcePackBuilder withMetadataMap(ResourceMetadataMap metadataMap) { throw new UnsupportedOperationException(); }
	public DefaultResourcePackBuilder withNamespaces(String... namespaces) { throw new UnsupportedOperationException(); }
	public DefaultResourcePack build(ResourcePackInfo info) { throw new UnsupportedOperationException(); }
	private static List<Path> reverse(java.util.Collection<Path> collection) { throw new UnsupportedOperationException(); }
}
