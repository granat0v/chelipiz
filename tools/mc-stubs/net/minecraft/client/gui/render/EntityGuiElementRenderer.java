package net.minecraft.client.gui.render;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.render.state.special.EntityGuiElementRenderState;
import net.minecraft.client.render.DiffuseLighting;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.command.RenderDispatcher;
import net.minecraft.client.render.entity.EntityRenderManager;
import net.minecraft.client.render.state.CameraRenderState;
import net.minecraft.client.util.math.MatrixStack;
import org.joml.Quaternionf;
import org.joml.Vector3f;

public class EntityGuiElementRenderer extends SpecialGuiElementRenderer<EntityGuiElementRenderState> {
	private EntityRenderManager entityRenderDispatcher;
	public EntityGuiElementRenderer(VertexConsumerProvider.Immediate vertexConsumers, EntityRenderManager entityRenderDispatcher) { throw new UnsupportedOperationException(); }
	public Class<EntityGuiElementRenderState> getElementClass() { throw new UnsupportedOperationException(); }
	protected void render(EntityGuiElementRenderState state, MatrixStack matrices) { throw new UnsupportedOperationException(); }
	protected float getYOffset(int height, int windowScaleFactor) { throw new UnsupportedOperationException(); }
	protected String getName() { throw new UnsupportedOperationException(); }
	public EntityGuiElementRenderer() {}
}
