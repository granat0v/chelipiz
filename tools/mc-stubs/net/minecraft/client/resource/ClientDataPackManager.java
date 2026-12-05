package net.minecraft.client.resource;

import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableMap.Builder;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.registry.VersionedIdentifier;
import net.minecraft.resource.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class ClientDataPackManager {
	private ResourcePackManager packManager;
	private Map<VersionedIdentifier, String> knownPacks;
	public ClientDataPackManager() { throw new UnsupportedOperationException(); }
	public List<VersionedIdentifier> getCommonKnownPacks(List<VersionedIdentifier> serverKnownPacks) { throw new UnsupportedOperationException(); }
	public LifecycledResourceManager createResourceManager() { throw new UnsupportedOperationException(); }
}
