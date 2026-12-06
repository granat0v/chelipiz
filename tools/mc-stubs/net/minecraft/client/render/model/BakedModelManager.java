package net.minecraft.client.render.model;

import com.google.common.collect.HashMultimap;
import com.google.common.collect.Multimap;
import com.google.common.collect.Multimaps;
import com.google.common.collect.Sets;
import org.apache.commons.lang3.tuple.Pair;
import com.mojang.logging.LogUtils;
import it.unimi.dsi.fastutil.objects.Object2IntMap;
import it.unimi.dsi.fastutil.objects.Object2IntMaps;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.fabricmc.fabric.api.client.model.loading.v1.FabricBakedModelManager;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.client.color.block.BlockColors;
import net.minecraft.client.item.ItemAsset;
import net.minecraft.client.item.ItemAssetsLoader;
import net.minecraft.client.render.block.BlockModels;
import net.minecraft.client.render.block.entity.LoadedBlockEntityModels;
import net.minecraft.client.render.entity.model.LoadedEntityModels;
import net.minecraft.client.render.item.model.ItemModel;
import net.minecraft.client.render.item.model.special.SpecialModelRenderer;
import net.minecraft.client.render.model.json.GeneratedItemModel;
import net.minecraft.client.render.model.json.JsonUnbakedModel;
import net.minecraft.client.texture.*;
import net.minecraft.client.util.SpriteIdentifier;
import net.minecraft.fluid.FluidState;
import net.minecraft.registry.Registries;
import net.minecraft.resource.Resource;
import net.minecraft.resource.ResourceFinder;
import net.minecraft.resource.ResourceManager;
import net.minecraft.resource.ResourceReloader;
import net.minecraft.util.Atlases;
import net.minecraft.util.Identifier;
import net.minecraft.util.Util;
import net.minecraft.util.profiler.Profilers;
import net.minecraft.util.profiler.ScopedProfiler;
import org.slf4j.Logger;
import java.io.Reader;
import java.util.*;
import java.util.Map.Entry;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executor;
import java.util.function.Supplier;
import java.util.stream.Collectors;

public class BakedModelManager implements ResourceReloader, FabricBakedModelManager {
	public static Identifier BLOCK_OR_ITEM_ATLAS_ID;
	private static Logger LOGGER;
	private static ResourceFinder MODELS_FINDER;
	private Map<Identifier, ItemModel> bakedItemModels;
	private Map<Identifier, ItemAsset.Properties> itemProperties;
	private AtlasManager atlasManager;
	private PlayerSkinCache playerSkinCache;
	private BlockModels blockModelCache;
	private BlockColors colorMap;
	private LoadedEntityModels entityModels;
	private LoadedBlockEntityModels blockEntityModels;
	private ModelBaker.BlockItemModels missingModels;
	private Object2IntMap<BlockState> modelGroups;
	public BakedModelManager(BlockColors blockColors, AtlasManager atlasManager, PlayerSkinCache playerSkinCache) { throw new UnsupportedOperationException(); }
	public BlockStateModel getMissingModel() { throw new UnsupportedOperationException(); }
	public ItemModel getItemModel(Identifier id) { throw new UnsupportedOperationException(); }
	public ItemAsset.Properties getItemProperties(Identifier id) { throw new UnsupportedOperationException(); }
	public BlockModels getBlockModels() { throw new UnsupportedOperationException(); }
	public final CompletableFuture<Void> reload(ResourceReloader.Store store, Executor executor, ResourceReloader.Synchronizer synchronizer, Executor executor2) { throw new UnsupportedOperationException(); }
	private static CompletableFuture<Map<Identifier, UnbakedModel>> reloadModels(ResourceManager resourceManager, Executor executor) { throw new UnsupportedOperationException(); }
	private static BakedModelManager.Models collect(Map<Identifier, UnbakedModel> modelMap, BlockStatesLoader.LoadedModels stateDefinition, ItemAssetsLoader.Result result) { throw new UnsupportedOperationException(); }
	private static CompletableFuture<BakedModelManager.BakingResult> bake(SpriteLoader.StitchResult blockStitchResult, SpriteLoader.StitchResult itemStitchResult, ModelBaker modelBaker, Object2IntMap<BlockState> modelGroups, LoadedEntityModels loadedEntityModels, LoadedBlockEntityModels loadedBlockEntityModels, Executor executor) { throw new UnsupportedOperationException(); }
	private static Map<BlockState, BlockStateModel> toStateMap(Map<BlockState, BlockStateModel> blockStateModels, BlockStateModel missingModel) { throw new UnsupportedOperationException(); }
	private static Object2IntMap<BlockState> group(BlockColors colors, BlockStatesLoader.LoadedModels definition) { throw new UnsupportedOperationException(); }
	private void upload(BakedModelManager.BakingResult bakingResult) { throw new UnsupportedOperationException(); }
	public boolean shouldRerender(BlockState from, BlockState to) { throw new UnsupportedOperationException(); }
	public LoadedBlockEntityModels getBlockEntityModelsSupplier() { throw new UnsupportedOperationException(); }
	public Supplier<LoadedEntityModels> getEntityModelsSupplier() { throw new UnsupportedOperationException(); }
	record BakingResult(ModelBaker.BakedModels bakedModels, Object2IntMap<BlockState> modelGroups, Map<BlockState, BlockStateModel> modelCache, LoadedEntityModels entityModelSet, LoadedBlockEntityModels specialBlockModelRenderer) {
	}
	record Models(BakedSimpleModel missing, Map<Identifier, BakedSimpleModel> models) {
	}
	public BakedModelManager() {}
}
