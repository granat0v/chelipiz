package net.minecraft.client.render.item.model;

import com.google.common.base.Suppliers;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.item.ItemModelManager;
import net.minecraft.client.render.TexturedRenderLayers;
import net.minecraft.client.render.item.ItemRenderState;
import net.minecraft.client.render.model.BakedQuad;
import net.minecraft.client.render.model.ModelSettings;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.item.ItemDisplayContext;
import net.minecraft.item.ItemStack;
import net.minecraft.util.HeldItemContext;
import org.joml.Vector3fc;
import org.jspecify.annotations.Nullable;
import java.util.List;
import java.util.function.Supplier;

public class MissingItemModel implements ItemModel {
	private List<BakedQuad> quads;
	private Supplier<Vector3fc[]> vector;
	private ModelSettings settings;
	public MissingItemModel(List<BakedQuad> quads, ModelSettings settings) { throw new UnsupportedOperationException(); }
	public void update(ItemRenderState state, ItemStack stack, ItemModelManager resolver, ItemDisplayContext displayContext, ClientWorld world, HeldItemContext heldItemContext, int seed) { throw new UnsupportedOperationException(); }
	public MissingItemModel() {}
}
