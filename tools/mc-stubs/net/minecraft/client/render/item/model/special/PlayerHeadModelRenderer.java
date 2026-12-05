package net.minecraft.client.render.item.model.special;

import com.mojang.serialization.MapCodec;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.block.SkullBlock;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.block.entity.SkullBlockEntityModel;
import net.minecraft.client.render.block.entity.SkullBlockEntityRenderer;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.texture.PlayerSkinCache;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.ProfileComponent;
import net.minecraft.item.ItemDisplayContext;
import net.minecraft.item.ItemStack;
import org.joml.Vector3fc;
import org.jspecify.annotations.Nullable;
import java.util.function.Consumer;

public class PlayerHeadModelRenderer implements SpecialModelRenderer<PlayerSkinCache.Entry> {
	private PlayerSkinCache playerSkinCache;
	private SkullBlockEntityModel model;
	public PlayerHeadModelRenderer(PlayerSkinCache playerSkinCache, SkullBlockEntityModel model) { throw new UnsupportedOperationException(); }
	public void render(PlayerSkinCache.Entry entry, ItemDisplayContext displayContext, MatrixStack matrices, OrderedRenderCommandQueue queue, int light, int overlay, boolean glint, int seed) { throw new UnsupportedOperationException(); }
	public void collectVertices(Consumer<Vector3fc> consumer) { throw new UnsupportedOperationException(); }
	public PlayerSkinCache.Entry getData(ItemStack itemStack) { throw new UnsupportedOperationException(); }
	public record Unbaked() implements SpecialModelRenderer.Unbaked {
		public static MapCodec<PlayerHeadModelRenderer.Unbaked> CODEC;
		public MapCodec<PlayerHeadModelRenderer.Unbaked> getCodec() { throw new UnsupportedOperationException(); }
		public SpecialModelRenderer<?> bake(SpecialModelRenderer.BakeContext context) { throw new UnsupportedOperationException(); }
	}
	public PlayerHeadModelRenderer() {}
}
