package net.minecraft.client.render.entity;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.item.ItemModelManager;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.render.entity.state.ItemStackEntityRenderState;
import net.minecraft.client.render.state.CameraRenderState;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.OminousItemSpawnerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.RotationAxis;
import net.minecraft.util.math.random.Random;

public class OminousItemSpawnerEntityRenderer extends EntityRenderer<OminousItemSpawnerEntity, ItemStackEntityRenderState> {
	private static float ROTATION_SPEED;
	private static int SPAWN_TICKS;
	private ItemModelManager itemModelManager;
	private Random random;
	public OminousItemSpawnerEntityRenderer(EntityRendererFactory.Context context) { throw new UnsupportedOperationException(); }
	public ItemStackEntityRenderState createRenderState() { throw new UnsupportedOperationException(); }
	public void updateRenderState(OminousItemSpawnerEntity ominousItemSpawnerEntity, ItemStackEntityRenderState itemStackEntityRenderState, float f) { throw new UnsupportedOperationException(); }
	public void render(ItemStackEntityRenderState itemStackEntityRenderState, MatrixStack matrixStack, OrderedRenderCommandQueue orderedRenderCommandQueue, CameraRenderState cameraRenderState) { throw new UnsupportedOperationException(); }
	public OminousItemSpawnerEntityRenderer() {}
}
