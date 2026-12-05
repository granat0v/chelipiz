package net.minecraft.client.render.entity;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.render.OverlayTexture;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.RenderLayers;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.render.entity.model.EntityModelLayers;
import net.minecraft.client.render.entity.state.EnderDragonEntityRenderState;
import net.minecraft.client.render.state.CameraRenderState;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.boss.dragon.EnderDragonEntity;
import net.minecraft.entity.boss.dragon.phase.Phase;
import net.minecraft.entity.boss.dragon.phase.PhaseType;
import net.minecraft.entity.decoration.EndCrystalEntity;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.*;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.Heightmap;
import net.minecraft.world.gen.feature.EndPortalFeature;
import org.joml.Quaternionf;
import org.joml.Vector3f;

public class EnderDragonEntityRenderer extends EntityRenderer<EnderDragonEntity, EnderDragonEntityRenderState> {
	public static Identifier CRYSTAL_BEAM_TEXTURE;
	private static Identifier EXPLOSION_TEXTURE;
	private static Identifier TEXTURE;
	private static Identifier EYE_TEXTURE;
	private static RenderLayer DRAGON_CUTOUT;
	private static RenderLayer DRAGON_DECAL;
	private static RenderLayer DRAGON_EYES;
	private static RenderLayer CRYSTAL_BEAM_LAYER;
	private static float HALF_SQRT_3;
	private DragonEntityModel model;
	public EnderDragonEntityRenderer(EntityRendererFactory.Context context) { throw new UnsupportedOperationException(); }
	public void render(EnderDragonEntityRenderState enderDragonEntityRenderState, MatrixStack matrixStack, OrderedRenderCommandQueue orderedRenderCommandQueue, CameraRenderState cameraRenderState) { throw new UnsupportedOperationException(); }
	private static void renderDeathAnimation(MatrixStack matrices, float animationProgress, OrderedRenderCommandQueue orderedRenderCommandQueue, RenderLayer renderLayer) { throw new UnsupportedOperationException(); }
	public static void renderCrystalBeam(float dx, float dy, float dz, float tickProgress, MatrixStack matrices, OrderedRenderCommandQueue orderedRenderCommandQueue, int light) { throw new UnsupportedOperationException(); }
	public EnderDragonEntityRenderState createRenderState() { throw new UnsupportedOperationException(); }
	public void updateRenderState(EnderDragonEntity enderDragonEntity, EnderDragonEntityRenderState enderDragonEntityRenderState, float f) { throw new UnsupportedOperationException(); }
	protected boolean canBeCulled(EnderDragonEntity enderDragonEntity) { throw new UnsupportedOperationException(); }
	public EnderDragonEntityRenderer() {}
}
