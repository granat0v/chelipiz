package net.minecraft.client.render.model;

import com.google.gson.JsonElement;
import com.google.gson.JsonParseException;
import com.mojang.logging.LogUtils;
import com.mojang.serialization.JsonOps;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.client.render.model.json.BlockModelDefinition;
import net.minecraft.resource.Resource;
import net.minecraft.resource.ResourceFinder;
import net.minecraft.resource.ResourceManager;
import net.minecraft.state.StateManager;
import net.minecraft.util.Identifier;
import net.minecraft.util.StrictJsonParser;
import net.minecraft.util.Util;
import org.slf4j.Logger;
import java.io.Reader;
import java.util.ArrayList;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executor;
import java.util.function.Function;

public class BlockStatesLoader {
	private static Logger LOGGER;
	private static ResourceFinder FINDER;
	public static CompletableFuture<BlockStatesLoader.LoadedModels> load(ResourceManager resourceManager, Executor prepareExecutor) { throw new UnsupportedOperationException(); }
	private static BlockStatesLoader.LoadedModels combine(Identifier id, StateManager<Block, BlockState> stateManager, List<BlockStatesLoader.LoadedBlockStateDefinition> definitions) { throw new UnsupportedOperationException(); }
	record LoadedBlockStateDefinition(String source, BlockModelDefinition contents) {
	}
	public record LoadedModels(Map<BlockState, BlockStateModel.UnbakedGrouped> models) {
	}
}
