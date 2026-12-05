package net.minecraft.client.render.item.model;

import com.google.common.base.Suppliers;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.item.ItemModelManager;
import net.minecraft.client.render.BlockRenderLayer;
import net.minecraft.client.render.BlockRenderLayers;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.TexturedRenderLayers;
import net.minecraft.client.render.item.ItemRenderState;
import net.minecraft.client.render.item.tint.TintSource;
import net.minecraft.client.render.item.tint.TintSourceTypes;
import net.minecraft.client.render.model.*;
import net.minecraft.client.texture.SpriteAtlasTexture;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.item.BlockItem;
import net.minecraft.item.ItemDisplayContext;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.registry.tag.ItemTags;
import net.minecraft.util.HeldItemContext;
import net.minecraft.util.Identifier;
import org.joml.Vector3fc;
import org.jspecify.annotations.Nullable;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.function.Function;
import java.util.function.Supplier;

public class BasicItemModel implements ItemModel {
	private static Function<ItemStack, RenderLayer> ITEMS_RENDER_LAYER_FUNCTION;
	private static Function<ItemStack, RenderLayer> BLOCK_RENDER_LAYER_FUNCTION;
	private List<TintSource> tints;
	private List<BakedQuad> quads;
	private Supplier<Vector3fc[]> vector;
	private ModelSettings settings;
	private boolean animated;
	private Function<ItemStack, RenderLayer> renderLayerFunction;
	public BasicItemModel(List<TintSource> tints, List<BakedQuad> quads, ModelSettings settings, Function<ItemStack, RenderLayer> renderLayerFunction) { throw new UnsupportedOperationException(); }
	public static Vector3fc[] bakeQuads(List<BakedQuad> quads) { throw new UnsupportedOperationException(); }
	public void update(ItemRenderState state, ItemStack stack, ItemModelManager resolver, ItemDisplayContext displayContext, ClientWorld world, HeldItemContext heldItemContext, int seed) { throw new UnsupportedOperationException(); }
	static Function<ItemStack, RenderLayer> resolveRenderLayerFunction(List<BakedQuad> quads) { throw new UnsupportedOperationException(); }
	private static boolean shouldUseSpecialGlint(ItemStack stack) { throw new UnsupportedOperationException(); }
	public record Unbaked(Identifier model, List<TintSource> tints) implements ItemModel.Unbaked {
		public static MapCodec<BasicItemModel.Unbaked> CODEC;
		public void resolve(ResolvableModel.Resolver resolver) { throw new UnsupportedOperationException(); }
		public ItemModel bake(ItemModel.BakeContext context) { throw new UnsupportedOperationException(); }
		public MapCodec<BasicItemModel.Unbaked> getCodec() { throw new UnsupportedOperationException(); }
	}
	public BasicItemModel() {}
}
