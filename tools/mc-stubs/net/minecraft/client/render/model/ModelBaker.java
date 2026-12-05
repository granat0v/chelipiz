package net.minecraft.client.render.model;

import com.google.common.collect.Interner;
import com.google.common.collect.Interners;
import com.mojang.logging.LogUtils;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.block.BlockState;
import net.minecraft.client.item.ItemAsset;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.RenderLayers;
import net.minecraft.client.render.TexturedRenderLayers;
import net.minecraft.client.render.entity.model.LoadedEntityModels;
import net.minecraft.client.render.item.model.ItemModel;
import net.minecraft.client.render.item.model.MissingItemModel;
import net.minecraft.client.render.model.json.ModelTransformation;
import net.minecraft.client.texture.PlayerSkinCache;
import net.minecraft.client.texture.Sprite;
import net.minecraft.client.texture.SpriteHolder;
import net.minecraft.client.util.SpriteIdentifier;
import net.minecraft.util.Identifier;
import net.minecraft.util.thread.AsyncHelper;
import org.joml.Vector3fc;
import org.slf4j.Logger;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class ModelBaker {
	public static SpriteIdentifier FIRE_0;
	public static SpriteIdentifier FIRE_1;
	public static SpriteIdentifier LAVA_STILL;
	public static SpriteIdentifier LAVA_FLOW;
	public static SpriteIdentifier WATER_STILL;
	public static SpriteIdentifier WATER_FLOW;
	public static SpriteIdentifier WATER_OVERLAY;
	public static SpriteIdentifier BANNER_BASE;
	public static SpriteIdentifier SHIELD_BASE;
	public static SpriteIdentifier SHIELD_BASE_NO_PATTERN;
	public static int MAX_BLOCK_DESTRUCTION_STAGE;
	public static List<Identifier> BLOCK_DESTRUCTION_STAGES;
	public static List<Identifier> BLOCK_DESTRUCTION_STAGE_TEXTURES;
	public static List<RenderLayer> BLOCK_DESTRUCTION_RENDER_LAYERS;
	static Logger LOGGER;
	private LoadedEntityModels entityModels;
	private SpriteHolder spriteHolder;
	private PlayerSkinCache playerSkinCache;
	private Map<BlockState, BlockStateModel.UnbakedGrouped> blockModels;
	private Map<Identifier, ItemAsset> itemAssets;
	public Map<Identifier, BakedSimpleModel> simpleModels;
	public BakedSimpleModel missingModel;
	public ModelBaker(LoadedEntityModels entityModels, SpriteHolder spriteHolder, PlayerSkinCache playerSkinCache, Map<BlockState, BlockStateModel.UnbakedGrouped> map, Map<Identifier, ItemAsset> map2, Map<Identifier, BakedSimpleModel> map3, BakedSimpleModel bakedSimpleModel) { throw new UnsupportedOperationException(); }
	public CompletableFuture<ModelBaker.BakedModels> bake(ErrorCollectingSpriteGetter spriteGetter, Executor executor) { throw new UnsupportedOperationException(); }
	public record BakedModels(ModelBaker.BlockItemModels missingModels, Map<BlockState, BlockStateModel> blockStateModels, Map<Identifier, ItemModel> itemStackModels, Map<Identifier, ItemAsset.Properties> itemProperties) {
	}
	class BakerImpl implements Baker {
		private ErrorCollectingSpriteGetter spriteGetter;
		private Baker.VertexInterner vertexInterner;
		private ModelBaker.BlockItemModels blockItemModels;
		private Map<Baker.ResolvableCacheKey<Object>, Object> cache;
		private Function<Baker.ResolvableCacheKey<Object>, Object> cacheValueFunction;
		public BakerImpl(ErrorCollectingSpriteGetter spriteGetter, Baker.VertexInterner vertexInterner, ModelBaker.BlockItemModels blockItemModels) { throw new UnsupportedOperationException(); }
		public BlockModelPart getMissingBlockPart() { throw new UnsupportedOperationException(); }
		public ErrorCollectingSpriteGetter getSpriteGetter() { throw new UnsupportedOperationException(); }
		public Baker.VertexInterner getVertexInterner() { throw new UnsupportedOperationException(); }
		public BakedSimpleModel getModel(Identifier id) { throw new UnsupportedOperationException(); }
		public <T>T compute(Baker.ResolvableCacheKey<T> key) { throw new UnsupportedOperationException(); }
		public BakerImpl() {}
	}
	public record BlockItemModels(BlockModelPart blockPart, BlockStateModel block, ItemModel item) {
		public static ModelBaker.BlockItemModels bake(BakedSimpleModel model, ErrorCollectingSpriteGetter errorCollectingSpriteGetter, Baker.VertexInterner arg) { throw new UnsupportedOperationException(); }
	}
	static class VectorInternerImpl implements Baker.VertexInterner {
		private Interner<Vector3fc> vectorInterner;
		public Vector3fc internVector(Vector3fc vector) { throw new UnsupportedOperationException(); }
	}
	public ModelBaker() {}
}
