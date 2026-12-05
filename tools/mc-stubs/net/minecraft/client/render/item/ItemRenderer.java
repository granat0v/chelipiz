package net.minecraft.client.render.item;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.*;
import net.minecraft.client.render.model.BakedQuad;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.item.ItemDisplayContext;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.ColorHelper;
import net.minecraft.util.math.MatrixUtil;
import java.util.List;

public class ItemRenderer {
	public static Identifier ENTITY_ENCHANTMENT_GLINT;
	public static Identifier ITEM_ENCHANTMENT_GLINT;
	public static float ITEM_SCALE_HALF;
	public static float ITEM_SCALE_THREE_QUARTER;
	public static float ITEM_PIXEL_SIZE;
	public static int NO_TINT;
	public static void renderItem(ItemDisplayContext displayContext, MatrixStack matrices, VertexConsumerProvider vertexConsumers, int light, int overlay, int[] tints, List<BakedQuad> quads, RenderLayer layer, ItemRenderState.Glint glint) { throw new UnsupportedOperationException(); }
	private static VertexConsumer getSpecialItemGlintConsumer(VertexConsumerProvider consumers, RenderLayer layer, MatrixStack.Entry matrix) { throw new UnsupportedOperationException(); }
	public static VertexConsumer getItemGlintConsumer(VertexConsumerProvider vertexConsumers, RenderLayer layer, boolean solid, boolean glint) { throw new UnsupportedOperationException(); }
	public static List<RenderLayer> getGlintRenderLayers(RenderLayer renderLayer, boolean solid, boolean glint) { throw new UnsupportedOperationException(); }
	private static boolean useTransparentGlint(RenderLayer renderLayer) { throw new UnsupportedOperationException(); }
	private static int getTint(int[] tints, int index) { throw new UnsupportedOperationException(); }
	private static void renderBakedItemQuads(MatrixStack matrices, VertexConsumer vertexConsumer, List<BakedQuad> quads, int[] tints, int light, int overlay) { throw new UnsupportedOperationException(); }
}
