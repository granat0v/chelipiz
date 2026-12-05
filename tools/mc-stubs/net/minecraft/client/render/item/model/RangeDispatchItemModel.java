package net.minecraft.client.render.item.model;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.item.ItemModelManager;
import net.minecraft.client.render.item.ItemRenderState;
import net.minecraft.client.render.item.property.numeric.NumericProperties;
import net.minecraft.client.render.item.property.numeric.NumericProperty;
import net.minecraft.client.render.model.ResolvableModel;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.item.ItemDisplayContext;
import net.minecraft.item.ItemStack;
import net.minecraft.util.HeldItemContext;
import org.jspecify.annotations.Nullable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

public class RangeDispatchItemModel implements ItemModel {
	private static int BINARY_SEARCH_THRESHOLD;
	private NumericProperty property;
	private float scale;
	private float[] thresholds;
	private ItemModel[] models;
	private ItemModel fallback;
	public RangeDispatchItemModel(NumericProperty property, float scale, float[] thresholds, ItemModel[] models, ItemModel fallback) { throw new UnsupportedOperationException(); }
	private static int getIndex(float[] thresholds, float value) { throw new UnsupportedOperationException(); }
	public void update(ItemRenderState state, ItemStack stack, ItemModelManager resolver, ItemDisplayContext displayContext, ClientWorld world, HeldItemContext heldItemContext, int seed) { throw new UnsupportedOperationException(); }
	public record Entry(float threshold, ItemModel.Unbaked model) {
		public static Codec<RangeDispatchItemModel.Entry> CODEC;
		public static Comparator<RangeDispatchItemModel.Entry> COMPARATOR;
	}
	public record Unbaked(NumericProperty property, float scale, List<RangeDispatchItemModel.Entry> entries, Optional<ItemModel.Unbaked> fallback) implements ItemModel.Unbaked {
		public static MapCodec<RangeDispatchItemModel.Unbaked> CODEC;
		public MapCodec<RangeDispatchItemModel.Unbaked> getCodec() { throw new UnsupportedOperationException(); }
		public ItemModel bake(ItemModel.BakeContext context) { throw new UnsupportedOperationException(); }
		public void resolve(ResolvableModel.Resolver resolver) { throw new UnsupportedOperationException(); }
	}
	public RangeDispatchItemModel() {}
}
