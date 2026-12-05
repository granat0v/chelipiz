package net.minecraft.client.render.item.model;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import it.unimi.dsi.fastutil.objects.Object2ObjectMap;
import it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.item.ItemModelManager;
import net.minecraft.client.render.item.ItemRenderState;
import net.minecraft.client.render.item.property.select.SelectProperties;
import net.minecraft.client.render.item.property.select.SelectProperty;
import net.minecraft.client.render.model.ResolvableModel;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.client.world.DataCache;
import net.minecraft.item.ItemDisplayContext;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.ContextSwapper;
import net.minecraft.util.HeldItemContext;
import net.minecraft.util.dynamic.Codecs;
import org.jspecify.annotations.Nullable;
import java.util.List;
import java.util.Optional;

public class SelectItemModel<T> implements ItemModel {
	private SelectProperty<T> property;
	private SelectItemModel.ModelSelector<T> selector;
	public SelectItemModel(SelectProperty<T> property, SelectItemModel.ModelSelector<T> selector) { throw new UnsupportedOperationException(); }
	public void update(ItemRenderState state, ItemStack stack, ItemModelManager resolver, ItemDisplayContext displayContext, ClientWorld world, HeldItemContext heldItemContext, int seed) { throw new UnsupportedOperationException(); }
	public interface ModelSelector<T> {
		ItemModel get(T propertyValue, ClientWorld world);
	}
	public record SwitchCase<T>(List<T> values, ItemModel.Unbaked model) {
		public static <T>Codec<SelectItemModel.SwitchCase<T>> createCodec(Codec<T> conditionCodec) { throw new UnsupportedOperationException(); }
	}
	public record Unbaked(SelectItemModel.UnbakedSwitch<?, ?> unbakedSwitch, Optional<ItemModel.Unbaked> fallback) implements ItemModel.Unbaked {
		public static MapCodec<SelectItemModel.Unbaked> CODEC;
		public MapCodec<SelectItemModel.Unbaked> getCodec() { throw new UnsupportedOperationException(); }
		public ItemModel bake(ItemModel.BakeContext context) { throw new UnsupportedOperationException(); }
		public void resolve(ResolvableModel.Resolver resolver) { throw new UnsupportedOperationException(); }
	}
	public record UnbakedSwitch<P, T>(P property, List<SelectItemModel.SwitchCase<T>> cases) {
		public static MapCodec<SelectItemModel.UnbakedSwitch<?, ?>> CODEC;
		public ItemModel bake(ItemModel.BakeContext context, ItemModel fallback) { throw new UnsupportedOperationException(); }
		private SelectItemModel.ModelSelector<T> buildModelSelector(Object2ObjectMap<T, ItemModel> models, ContextSwapper contextSwapper) { throw new UnsupportedOperationException(); }
		public void resolveCases(ResolvableModel.Resolver resolver) { throw new UnsupportedOperationException(); }
	}
	public SelectItemModel() {}
}
