package net.minecraft.client.render.command;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.render.LightmapTextureManager;
import net.minecraft.client.render.RenderLayers;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.entity.state.EntityRenderState;
import net.minecraft.util.math.MathHelper;
import org.joml.Matrix4f;

public class LeashCommandRenderer {
	private static int LEASH_SEGMENTS;
	private static float LEASH_WIDTH;
	public void render(BatchingRenderCommandQueue queue, VertexConsumerProvider.Immediate vertexConsumers) { throw new UnsupportedOperationException(); }
	private static void render(Matrix4f matrix, VertexConsumerProvider vertexConsumers, EntityRenderState.LeashData data) { throw new UnsupportedOperationException(); }
	private static void render(VertexConsumer vertexConsumer, Matrix4f matrix, float offsetX, float offsetY, float offsetZ, float yOffset, float sideOffset, float perpendicularOffset, int segmentIndex, boolean backside, EntityRenderState.LeashData data) { throw new UnsupportedOperationException(); }
}
