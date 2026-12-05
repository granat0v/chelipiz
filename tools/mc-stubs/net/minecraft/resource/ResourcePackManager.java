package net.minecraft.resource;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import net.minecraft.resource.featuretoggle.FeatureSet;
import net.minecraft.util.Util;
import org.jspecify.annotations.Nullable;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class ResourcePackManager {
	private Set<ResourcePackProvider> providers;
	private Map<String, ResourcePackProfile> profiles;
	private List<ResourcePackProfile> enabled;
	public ResourcePackManager(ResourcePackProvider... providers) { throw new UnsupportedOperationException(); }
	public static String listPacks(Collection<ResourcePackProfile> profiles) { throw new UnsupportedOperationException(); }
	public void scanPacks() { throw new UnsupportedOperationException(); }
	private Map<String, ResourcePackProfile> providePackProfiles() { throw new UnsupportedOperationException(); }
	public boolean hasOptionalProfilesEnabled() { throw new UnsupportedOperationException(); }
	public void setEnabledProfiles(Collection<String> enabled) { throw new UnsupportedOperationException(); }
	public boolean enable(String profile) { throw new UnsupportedOperationException(); }
	public boolean disable(String profile) { throw new UnsupportedOperationException(); }
	private List<ResourcePackProfile> buildEnabledProfiles(Collection<String> enabledNames) { throw new UnsupportedOperationException(); }
	private Stream<ResourcePackProfile> streamProfilesById(Collection<String> ids) { throw new UnsupportedOperationException(); }
	public Collection<String> getIds() { throw new UnsupportedOperationException(); }
	public Collection<ResourcePackProfile> getProfiles() { throw new UnsupportedOperationException(); }
	public Collection<String> getEnabledIds() { throw new UnsupportedOperationException(); }
	public FeatureSet getRequestedFeatures() { throw new UnsupportedOperationException(); }
	public Collection<ResourcePackProfile> getEnabledProfiles() { throw new UnsupportedOperationException(); }
	public ResourcePackProfile getProfile(String id) { throw new UnsupportedOperationException(); }
	public boolean hasProfile(String id) { throw new UnsupportedOperationException(); }
	public List<ResourcePack> createResourcePacks() { throw new UnsupportedOperationException(); }
	public ResourcePackManager() {}
}
