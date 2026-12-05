package net.minecraft.client.render.block.entity;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.block.entity.EndGatewayBlockEntity;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.RenderLayers;
import net.minecraft.client.render.block.entity.state.EndGatewayBlockEntityRenderState;
import net.minecraft.client.render.command.ModelCommandRenderer;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.render.state.CameraRenderState;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.DyeColor;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import org.jspecify.annotations.Nullable;

public class EndGatewayBlockEntityRenderer extends AbstractEndPortalBlockEntityRenderer<EndGatewayBlockEntity, EndGatewayBlockEntityRenderState> {
	private static Identifier BEAM_TEXTURE;
	public EndGatewayBlockEntityRenderState createRenderState() { throw new UnsupportedOperationException(); }
	public void updateRenderState(EndGatewayBlockEntity endGatewayBlockEntity, EndGatewayBlockEntityRenderState endGatewayBlockEntityRenderState, float f, Vec3d vec3d, ModelCommandRenderer.CrumblingOverlayCommand crumblingOverlayCommand) { throw new UnsupportedOperationException(); }
	public void render(EndGatewayBlockEntityRenderState endGatewayBlockEntityRenderState, MatrixStack matrixStack, OrderedRenderCommandQueue orderedRenderCommandQueue, CameraRenderState cameraRenderState) { throw new UnsupportedOperationException(); }
	protected float getTopYOffset() { throw new UnsupportedOperationException(); }
	protected float getBottomYOffset() { throw new UnsupportedOperationException(); }
	protected RenderLayer getLayer() { throw new UnsupportedOperationException(); }
	public int getRenderDistance() { throw new UnsupportedOperationException(); }
}
