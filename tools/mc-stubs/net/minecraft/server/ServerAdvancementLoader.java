package net.minecraft.server;

import com.google.common.collect.ImmutableMap;
import com.mojang.logging.LogUtils;
import net.minecraft.advancement.*;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.resource.JsonDataLoader;
import net.minecraft.resource.ResourceManager;
import net.minecraft.util.ErrorReporter;
import net.minecraft.util.Identifier;
import net.minecraft.util.profiler.Profiler;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import java.util.Collection;
import java.util.Map;

public class ServerAdvancementLoader extends JsonDataLoader<Advancement> {
	private static Logger LOGGER;
	private Map<Identifier, AdvancementEntry> advancements;
	private AdvancementManager manager;
	private RegistryWrapper.WrapperLookup registries;
	public ServerAdvancementLoader(RegistryWrapper.WrapperLookup registries) { throw new UnsupportedOperationException(); }
	protected void apply(Map<Identifier, Advancement> map, ResourceManager resourceManager, Profiler profiler) { throw new UnsupportedOperationException(); }
	private void validate(Identifier id, Advancement advancement) { throw new UnsupportedOperationException(); }
	public AdvancementEntry get(Identifier id) { throw new UnsupportedOperationException(); }
	public AdvancementManager getManager() { throw new UnsupportedOperationException(); }
	public Collection<AdvancementEntry> getAdvancements() { throw new UnsupportedOperationException(); }
	public ServerAdvancementLoader() {}
}
