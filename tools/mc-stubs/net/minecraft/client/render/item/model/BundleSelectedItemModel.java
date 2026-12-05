package net.minecraft.client.render.item.model;

import com.mojang.serialization.MapCodec;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.item.ItemModelManager;
import net.minecraft.client.render.item.ItemRenderState;
import net.minecraft.client.render.model.ResolvableModel;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.item.BundleItem;
import net.minecraft.item.ItemDisplayContext;
import net.minecraft.item.ItemStack;
import net.minecraft.util.HeldItemContext;
import org.jspecify.annotations.Nullable;

public class BundleSelectedItemModel implements ItemModel {
	static ItemModel INSTANCE;
	public void update(ItemRenderState state, ItemStack stack, ItemModelManager resolver, ItemDisplayContext displayContext, ClientWorld world, HeldItemContext heldItemContext, int seed) { throw new UnsupportedOperationException(); }
	public record Unbaked() implements ItemModel.Unbaked {
		public static MapCodec<BundleSelectedItemModel.Unbaked> CODEC;
		public MapCodec<BundleSelectedItemModel.Unbaked> getCodec() { throw new UnsupportedOperationException(); }
		public ItemModel bake(ItemModel.BakeContext context) { throw new UnsupportedOperationException(); }
		public void resolve(ResolvableModel.Resolver resolver) { throw new UnsupportedOperationException(); }
	}
}
