package net.minecraft.client.render.entity;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.*;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.render.entity.model.EntityModelLayer;
import net.minecraft.client.render.entity.model.EntityModelLayers;
import net.minecraft.client.render.entity.model.GuardianEntityModel;
import net.minecraft.client.render.entity.state.GuardianEntityRenderState;
import net.minecraft.client.render.state.CameraRenderState;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.mob.GuardianEntity;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.RotationAxis;
import net.minecraft.util.math.Vec3d;
import org.jspecify.annotations.Nullable;

public class GuardianEntityRenderer extends MobEntityRenderer<GuardianEntity, GuardianEntityRenderState, GuardianEntityModel> {
	private static Identifier TEXTURE;
	private static Identifier EXPLOSION_BEAM_TEXTURE;
	private static RenderLayer LAYER;
	public GuardianEntityRenderer(EntityRendererFactory.Context context) { throw new UnsupportedOperationException(); }
	public GuardianEntityRenderer(EntityRendererFactory.Context ctx, float shadowRadius, EntityModelLayer layer) { throw new UnsupportedOperationException(); }
	public boolean shouldRender(GuardianEntity guardianEntity, Frustum frustum, double d, double e, double f) { throw new UnsupportedOperationException(); }
	private Vec3d fromLerpedPosition(LivingEntity entity, double yOffset, float delta) { throw new UnsupportedOperationException(); }
	public void render(GuardianEntityRenderState guardianEntityRenderState, MatrixStack matrixStack, OrderedRenderCommandQueue orderedRenderCommandQueue, CameraRenderState cameraRenderState) { throw new UnsupportedOperationException(); }
	private static void renderBeam(MatrixStack matrixStack, OrderedRenderCommandQueue orderedRenderCommandQueue, Vec3d vec3d, float beamTicks, float f, float g) { throw new UnsupportedOperationException(); }
	private static void vertex(VertexConsumer vertexConsumer, MatrixStack.Entry matrix, float x, float y, float z, int red, int green, int blue, float u, float v) { throw new UnsupportedOperationException(); }
	public Identifier getTexture(GuardianEntityRenderState guardianEntityRenderState) { throw new UnsupportedOperationException(); }
	public GuardianEntityRenderState createRenderState() { throw new UnsupportedOperationException(); }
	public void updateRenderState(GuardianEntity guardianEntity, GuardianEntityRenderState guardianEntityRenderState, float f) { throw new UnsupportedOperationException(); }
	private static Entity getBeamTarget(GuardianEntity guardian) { throw new UnsupportedOperationException(); }
	public GuardianEntityRenderer() {}
}
