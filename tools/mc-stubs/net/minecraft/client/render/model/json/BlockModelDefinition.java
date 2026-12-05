package net.minecraft.client.render.model.json;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableList.Builder;
import com.mojang.logging.LogUtils;
import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.client.render.model.BlockStateModel;
import net.minecraft.client.render.model.MultipartBlockStateModel;
import net.minecraft.state.State;
import net.minecraft.state.StateManager;
import net.minecraft.util.dynamic.Codecs;
import org.slf4j.Logger;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.BiConsumer;
import java.util.function.Predicate;
import java.util.function.Supplier;

public record BlockModelDefinition(Optional<BlockModelDefinition.Variants> simpleModels, Optional<BlockModelDefinition.Multipart> multipartModel) {
	static Logger LOGGER;
	public static Codec<BlockModelDefinition> CODEC;
	public Map<BlockState, BlockStateModel.UnbakedGrouped> load(StateManager<Block, BlockState> stateManager, Supplier<String> idSupplier) { throw new UnsupportedOperationException(); }
	public record Multipart(List<MultipartModelComponent> selectors) {
		public static Codec<BlockModelDefinition.Multipart> CODEC;
		public MultipartBlockStateModel.MultipartUnbaked toModel(StateManager<Block, BlockState> stateManager) { throw new UnsupportedOperationException(); }
	}
	public record Variants(Map<String, BlockStateModel.Unbaked> models) {
		public static Codec<BlockModelDefinition.Variants> CODEC;
		public void load(StateManager<Block, BlockState> stateManager, Supplier<String> idSupplier, BiConsumer<BlockState, BlockStateModel.UnbakedGrouped> callback) { throw new UnsupportedOperationException(); }
	}
}
