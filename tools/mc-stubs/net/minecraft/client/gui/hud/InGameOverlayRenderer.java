package net.minecraft.client.gui.hud;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.block.BlockRenderType;
import net.minecraft.block.BlockState;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.*;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.render.item.ItemRenderState;
import net.minecraft.client.render.model.ModelBaker;
import net.minecraft.client.texture.Sprite;
import net.minecraft.client.texture.SpriteHolder;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemDisplayContext;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.tag.FluidTags;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ColorHelper;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.RotationAxis;
import net.minecraft.util.math.random.Random;
import org.joml.Matrix4f;
import org.jspecify.annotations.Nullable;

public class InGameOverlayRenderer {
	private static Identifier UNDERWATER_TEXTURE;
	private static float WALL_OVERLAY_ALPHA;
	private static float UNDERWATER_ALPHA;
	private static float UNDERWATER_TILE_SIZE;
	private static float OVERLAY_Z;
	private static float FIRE_OPACITY;
	private static float FIRE_SIDE_OFFSET;
	private static float FIRE_TILT_DEGREES;
	private static float FIRE_Y_OFFSET;
	private static int CORNER_SAMPLES;
	private static float ITEM_SCALE;
	private static float ITEM_Z_NEAR;
	private static float ITEM_Z_FAR;
	private static float ITEM_OFFSET_FACTOR;
	private static int FULL_BRIGHT;
	public static int FLOATING_ITEM_DISPLAY_TICKS;
	private MinecraftClient client;
	private SpriteHolder spriteHolder;
	private VertexConsumerProvider vertexConsumers;
	private ItemStack floatingItem;
	private int floatingItemTimer;
	private float floatingItemOffsetX;
	private float floatingItemOffsetY;
	public InGameOverlayRenderer(MinecraftClient client, SpriteHolder spriteHolder, VertexConsumerProvider vertexConsumers) { throw new UnsupportedOperationException(); }
	public void tickFloatingItemTimer() { throw new UnsupportedOperationException(); }
	public void renderOverlays(boolean sleeping, float tickProgress, OrderedRenderCommandQueue queue) { throw new UnsupportedOperationException(); }
	private void renderFloatingItem(MatrixStack matrices, float tickProgress, OrderedRenderCommandQueue queue) { throw new UnsupportedOperationException(); }
	public void clearFloatingItem() { throw new UnsupportedOperationException(); }
	public void setFloatingItem(ItemStack stack, Random random) { throw new UnsupportedOperationException(); }
	private static BlockState getInWallBlockState(PlayerEntity player) { throw new UnsupportedOperationException(); }
	private static void renderInWallOverlay(Sprite sprite, MatrixStack matrices, VertexConsumerProvider vertexConsumers) { throw new UnsupportedOperationException(); }
	private static void renderUnderwaterOverlay(MinecraftClient client, MatrixStack matrices, VertexConsumerProvider vertexConsumers) { throw new UnsupportedOperationException(); }
	private static void renderFireOverlay(MatrixStack matrices, VertexConsumerProvider vertexConsumers, Sprite sprite) { throw new UnsupportedOperationException(); }
	public InGameOverlayRenderer() {}
}
