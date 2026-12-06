package net.minecraft.server.function;

import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableMap.Builder;
import com.google.common.collect.Maps;
import com.mojang.brigadier.CommandDispatcher;
import org.apache.commons.lang3.tuple.Pair;
import com.mojang.logging.LogUtils;
import net.minecraft.command.permission.PermissionPredicate;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.tag.TagGroupLoader;
import net.minecraft.resource.Resource;
import net.minecraft.resource.ResourceFinder;
import net.minecraft.resource.ResourceManager;
import net.minecraft.resource.ResourceReloader;
import net.minecraft.server.command.CommandManager;
import net.minecraft.server.command.ServerCommandSource;
import net.minecraft.util.Identifier;
import org.slf4j.Logger;
import java.io.BufferedReader;
import java.io.IOException;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionException;
import java.util.concurrent.Executor;

public class FunctionLoader implements ResourceReloader {
	private static Logger LOGGER;
	public static RegistryKey<Registry<CommandFunction<ServerCommandSource>>> FUNCTION_REGISTRY_KEY;
	private static ResourceFinder FINDER;
	private Map<Identifier, CommandFunction<ServerCommandSource>> functions;
	private TagGroupLoader<CommandFunction<ServerCommandSource>> tagLoader;
	private Map<Identifier, List<CommandFunction<ServerCommandSource>>> tags;
	private PermissionPredicate permissions;
	private CommandDispatcher<ServerCommandSource> commandDispatcher;
	public FunctionLoader(PermissionPredicate permissions, CommandDispatcher<ServerCommandSource> commandDispatcher) { throw new UnsupportedOperationException(); }
	public Optional<CommandFunction<ServerCommandSource>> get(Identifier id) { throw new UnsupportedOperationException(); }
	public Map<Identifier, CommandFunction<ServerCommandSource>> getFunctions() { throw new UnsupportedOperationException(); }
	public List<CommandFunction<ServerCommandSource>> getTagOrEmpty(Identifier id) { throw new UnsupportedOperationException(); }
	public Iterable<Identifier> getTags() { throw new UnsupportedOperationException(); }
	public CompletableFuture<Void> reload(ResourceReloader.Store store, Executor prepareExecutor, ResourceReloader.Synchronizer synchronizer, Executor applyExecutor) { throw new UnsupportedOperationException(); }
	private static List<String> readLines(Resource resource) { throw new UnsupportedOperationException(); }
	public FunctionLoader() {}
}
