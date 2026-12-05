package net.minecraft.client.render.model;

import com.google.common.collect.Lists;
import com.mojang.datafixers.util.Either;
import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.fabricmc.fabric.api.renderer.v1.model.FabricBlockStateModel;
import net.minecraft.block.BlockState;
import net.minecraft.client.render.model.json.ModelVariant;
import net.minecraft.client.texture.Sprite;
import net.minecraft.util.collection.Pool;
import net.minecraft.util.collection.Weighted;
import net.minecraft.util.dynamic.Codecs;
import net.minecraft.util.math.random.Random;
import java.util.ArrayList;
import java.util.List;

public interface BlockStateModel extends FabricBlockStateModel {
	void addParts(Random random, List<BlockModelPart> parts);
	default List<BlockModelPart> getParts(Random random) { throw new UnsupportedOperationException(); }
	Sprite particleSprite();
	class CachedUnbaked implements BlockStateModel.UnbakedGrouped {
		public BlockStateModel.Unbaked delegate;
		private Baker.ResolvableCacheKey<BlockStateModel> cacheKey;
		public CachedUnbaked(BlockStateModel.Unbaked delegate) { throw new UnsupportedOperationException(); }
		public void resolve(ResolvableModel.Resolver resolver) { throw new UnsupportedOperationException(); }
		public BlockStateModel bake(BlockState state, Baker baker) { throw new UnsupportedOperationException(); }
		public Object getEqualityGroup(BlockState state) { throw new UnsupportedOperationException(); }
		public CachedUnbaked() {}
	}
	interface Unbaked extends ResolvableModel {
		public static final Codec<Weighted<ModelVariant>> WEIGHTED_VARIANT_CODEC = null;
		public static final Codec<WeightedBlockStateModel.Unbaked> WEIGHTED_CODEC = null;
		public static final Codec<BlockStateModel.Unbaked> CODEC = null;
		BlockStateModel bake(Baker baker);
		default BlockStateModel.UnbakedGrouped cached() { throw new UnsupportedOperationException(); }
	}
	interface UnbakedGrouped extends ResolvableModel {
		BlockStateModel bake(BlockState state, Baker baker);
		Object getEqualityGroup(BlockState state);
	}
}
