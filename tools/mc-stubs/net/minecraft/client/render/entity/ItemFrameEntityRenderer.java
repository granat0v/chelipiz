package net.minecraft.client.render.entity;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.block.BlockState;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.item.ItemModelManager;
import net.minecraft.client.render.MapRenderer;
import net.minecraft.client.render.OverlayTexture;
import net.minecraft.client.render.RenderLayers;
import net.minecraft.client.render.block.BlockRenderManager;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.render.entity.state.ItemFrameEntityRenderState;
import net.minecraft.client.render.model.BlockStateManagers;
import net.minecraft.client.render.model.BlockStateModel;
import net.minecraft.client.render.state.CameraRenderState;
import net.minecraft.client.texture.SpriteAtlasTexture;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.component.type.MapIdComponent;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.decoration.ItemFrameEntity;
import net.minecraft.item.ItemDisplayContext;
import net.minecraft.item.ItemStack;
import net.minecraft.item.map.MapState;
import net.minecraft.text.Text;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.RotationAxis;
import net.minecraft.util.math.Vec3d;

public class ItemFrameEntityRenderer<T> extends EntityRenderer<T, ItemFrameEntityRenderState> {
	public static int GLOW_FRAME_BLOCK_LIGHT;
	public static int MAP_RENDER_DISTANCE;
	private ItemModelManager itemModelManager;
	private MapRenderer mapRenderer;
	private BlockRenderManager blockRenderManager;
	public ItemFrameEntityRenderer(EntityRendererFactory.Context context) { throw new UnsupportedOperationException(); }
	protected int getBlockLight(T itemFrameEntity, BlockPos blockPos) { throw new UnsupportedOperationException(); }
	public void render(ItemFrameEntityRenderState itemFrameEntityRenderState, MatrixStack matrixStack, OrderedRenderCommandQueue orderedRenderCommandQueue, CameraRenderState cameraRenderState) { throw new UnsupportedOperationException(); }
	private int getLight(boolean glow, int glowLight, int regularLight) { throw new UnsupportedOperationException(); }
	public Vec3d getPositionOffset(ItemFrameEntityRenderState itemFrameEntityRenderState) { throw new UnsupportedOperationException(); }
	protected boolean hasLabel(T itemFrameEntity, double d) { throw new UnsupportedOperationException(); }
	protected Text getDisplayName(T itemFrameEntity) { throw new UnsupportedOperationException(); }
	public ItemFrameEntityRenderState createRenderState() { throw new UnsupportedOperationException(); }
	public void updateRenderState(T itemFrameEntity, ItemFrameEntityRenderState itemFrameEntityRenderState, float f) { throw new UnsupportedOperationException(); }
	public ItemFrameEntityRenderer() {}
}
