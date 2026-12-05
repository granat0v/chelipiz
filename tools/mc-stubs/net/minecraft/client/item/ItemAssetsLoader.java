package net.minecraft.client.item;

import com.google.gson.JsonElement;
import com.mojang.logging.LogUtils;
import com.mojang.serialization.DynamicOps;
import com.mojang.serialization.JsonOps;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.network.ClientDynamicRegistryType;
import net.minecraft.registry.ContextSwappableRegistryLookup;
import net.minecraft.registry.DynamicRegistryManager;
import net.minecraft.resource.Resource;
import net.minecraft.resource.ResourceFinder;
import net.minecraft.resource.ResourceManager;
import net.minecraft.util.Identifier;
import net.minecraft.util.StrictJsonParser;
import net.minecraft.util.Util;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import java.io.Reader;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executor;

public class ItemAssetsLoader {
	private static Logger LOGGER;
	private static ResourceFinder FINDER;
	public static CompletableFuture<ItemAssetsLoader.Result> load(ResourceManager resourceManager, Executor executor) { throw new UnsupportedOperationException(); }
	private static ItemAssetsLoader.Definition parseDefinition(Identifier resourcePath, Resource resource, DynamicRegistryManager.Immutable registryManager) { throw new UnsupportedOperationException(); }
	record Definition(Identifier id, ItemAsset clientItemInfo) {
	}
	public record Result(Map<Identifier, ItemAsset> contents) {
	}
}
