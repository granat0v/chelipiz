package net.minecraft.client.render.block.entity;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.block.entity.TrialSpawnerBlockEntity;
import net.minecraft.block.spawner.TrialSpawnerData;
import net.minecraft.block.spawner.TrialSpawnerLogic;
import net.minecraft.client.render.block.entity.state.MobSpawnerBlockEntityRenderState;
import net.minecraft.client.render.command.ModelCommandRenderer;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.render.entity.EntityRenderManager;
import net.minecraft.client.render.state.CameraRenderState;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import org.jspecify.annotations.Nullable;

public class TrialSpawnerBlockEntityRenderer implements BlockEntityRenderer<TrialSpawnerBlockEntity, MobSpawnerBlockEntityRenderState> {
	private EntityRenderManager entityRenderDispatcher;
	public TrialSpawnerBlockEntityRenderer(BlockEntityRendererFactory.Context context) { throw new UnsupportedOperationException(); }
	public MobSpawnerBlockEntityRenderState createRenderState() { throw new UnsupportedOperationException(); }
	public void updateRenderState(TrialSpawnerBlockEntity trialSpawnerBlockEntity, MobSpawnerBlockEntityRenderState mobSpawnerBlockEntityRenderState, float f, Vec3d vec3d, ModelCommandRenderer.CrumblingOverlayCommand crumblingOverlayCommand) { throw new UnsupportedOperationException(); }
	static void updateSpawnerRenderState(MobSpawnerBlockEntityRenderState state, float tickProgress, Entity displayEntity, EntityRenderManager entityRenderDispatcher, double lastDisplayEntityRotation, double displayEntityRotation) { throw new UnsupportedOperationException(); }
	public void render(MobSpawnerBlockEntityRenderState mobSpawnerBlockEntityRenderState, MatrixStack matrixStack, OrderedRenderCommandQueue orderedRenderCommandQueue, CameraRenderState cameraRenderState) { throw new UnsupportedOperationException(); }
	public TrialSpawnerBlockEntityRenderer() {}
}
